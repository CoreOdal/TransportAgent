import Integrations.NtaApi;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentConfig;
import com.google.genai.types.GenerateContentResponse;
import com.google.genai.types.Tool;
import java.lang.reflect.Method;

public class GeminiApi {
    public static void main(String[] args) throws NoSuchMethodException {
        String prompt = "Check the latest NTA public transport alerts from the NtaAlert.java code in the other file and summarize any active "
                + "disruptions in plain text.";
        Client client = new Client();

        Method fetchAlerts = NtaApi.class.getMethod("fetchAlerts");
        GenerateContentConfig config =
                GenerateContentConfig.builder()
                        .tools(Tool.builder().functions(fetchAlerts))
                        .build();

        GenerateContentResponse response =
                client.models.generateContent("gemini-3.5-flash-lite", prompt, config);

        System.out.println(response.text());
    }
}
