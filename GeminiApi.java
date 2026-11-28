import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

public class GeminiApi {
    public static void main(String[] args) {
        String prompt = " Text formate rather than .md)";
        Client client = new Client();

        GenerateContentResponse response =
                client.models.generateContent("gemini-3.5-flash-lite", prompt, null);

        System.out.println(response.text());
    }
}
