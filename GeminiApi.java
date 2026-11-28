import Integrations.NtaApi;
import com.google.genai.Client;
import com.google.genai.types.Content;
import com.google.genai.types.FunctionCall;
import com.google.genai.types.FunctionDeclaration;
import com.google.genai.types.GenerateContentConfig;
import com.google.genai.types.GenerateContentResponse;
import com.google.genai.types.Part;
import com.google.genai.types.Tool;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class GeminiApi {
    // Maximum number of times this run may execute a tool.
    private static final int MAX_TOOL_CALLS = 5;

    public static void main(String[] args) throws NoSuchMethodException, IOException {
        String prompt =
                "Check the latest NTA public transport alerts using the available alerts tool and "
                        + "summarize any active disruptions in plain text.";
        Client client = new Client();

        // Describe NtaApi.fetchAlerts to Gemini. The method is executed locally below,
        // rather than being run automatically by the SDK.
        Method fetchAlerts = NtaApi.class.getMethod("fetchAlerts");
        GenerateContentConfig config =
                GenerateContentConfig.builder()
                        .tools(
                                Tool.builder()
                                        .functionDeclarations(
                                                FunctionDeclaration.fromMethod(fetchAlerts)))
                        .build();

        // Keep the full exchange so Gemini can see previous tool requests and results.
        List<Content> conversation = new ArrayList<>();
        conversation.add(
                Content.builder()
                        .role("user")
                        .parts(Part.fromText(prompt))
                        .build());

        int toolCallCount = 0;
        while (true) {
            // Stop offering tools once the limit is reached, but allow Gemini to respond
            // using the results already collected.
            GenerateContentConfig requestConfig = toolCallCount < MAX_TOOL_CALLS ? config : null;
            GenerateContentResponse response =
                    client.models.generateContent(
                            "gemini-3.5-flash-lite", conversation, requestConfig);
            List<FunctionCall> functionCalls = response.functionCalls();

            // No tool request means Gemini has produced its final answer.
            if (functionCalls.isEmpty()) {
                System.out.println(response.text());
                return;
            }

            if (toolCallCount == MAX_TOOL_CALLS) {
                System.out.printf(
                        "Tool-call limit (%d) reached; stopping without executing more tools.%n",
                        MAX_TOOL_CALLS);
                return;
            }

            // Add Gemini's tool request before sending the corresponding tool results.
            Content modelResponse =
                    response.candidates().orElseThrow().get(0).content().orElseThrow();
            conversation.add(modelResponse);

            List<Part> functionResponses = new ArrayList<>();
            for (FunctionCall functionCall : functionCalls) {
                String functionName = functionCall.name().orElseThrow();

                // Only execute the NTA alerts tool registered above.
                if (!"fetchAlerts".equals(functionName)) {
                    throw new IllegalStateException("Unsupported tool call: " + functionName);
                }

                // A response can contain several requests; block any that exceed the cap.
                if (toolCallCount == MAX_TOOL_CALLS) {
                    System.out.printf(
                            "Blocked tool call '%s': limit of %d reached.%n",
                            functionName, MAX_TOOL_CALLS);
                    functionResponses.add(
                            Part.fromFunctionResponse(
                                    functionName,
                                    Map.of("error", "Tool-call limit reached.")));
                    continue;
                }

                // Log each real execution, then return its result to Gemini.
                toolCallCount++;
                System.out.printf(
                        "Agent calling tool '%s' (%d/%d).%n",
                        functionName, toolCallCount, MAX_TOOL_CALLS);
                functionResponses.add(
                        Part.fromFunctionResponse(
                                functionName, Map.of("result", NtaApi.fetchAlerts())));
            }

            // Feed the tool results back as the next conversation turn.
            conversation.add(
                    Content.builder()
                            .role("user")
                            .parts(functionResponses)
                            .build());
        }
    }
}
