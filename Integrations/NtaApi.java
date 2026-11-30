package Integrations;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;

public class NtaApi {
    public static String fetchAlerts() throws IOException {
        String apiKey = System.getenv("NTA_API_KEY");
        //checking to see if API is set in enviornment variables on computer.
        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException("NTA_API_KEY environment variable is not set");
        }

        java.net.URL url = URI.create("https://api.nationaltransport.ie/gtfsr/v2/alerts").toURL();
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.setRequestProperty("Cache-Control", "no-cache");
        connection.setRequestProperty("x-api-key", apiKey);

        int status = connection.getResponseCode();
        if (status < 200 || status >= 300) {
            connection.disconnect();
            throw new IOException("NTA API returned HTTP " + status);
        }

        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(connection.getInputStream()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line);
            }
        } finally {
            connection.disconnect();
        }

        return content.toString();
    }
}
