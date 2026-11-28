import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

public class GeminiApi {
    public static void main(String[] args) {
        String prompt = "tell me all of the capital cities in europe (Respond in a normal Text formate rather than .md)";

        Client client = new Client();

        GenerateContentResponse response =
                client.models.generateContent("gemini-3.5-flash-lite", prompt, null);

        System.out.println(response.text());
    }
}
