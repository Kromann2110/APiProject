package com.example.apiproject.repository;

import java.net.URI;
import java.net.http.*;
import java.nio.charset.StandardCharsets;

public class ApiFoxRepository implements FoxRepository {

    private static final String BASE_URL = "http://10.5.10.10:8080";

    @Override
    public void sendCommand(int groupNumber, String command, String value) {
        try {
            // Create a fresh client per request to avoid connection reset
            HttpClient client = HttpClient.newBuilder()
                    .version(HttpClient.Version.HTTP_1_1)
                    .build();

            String url = BASE_URL + "/fox/commands/send/" + groupNumber;

            String json = "{\"command\":\"" + command + "\",\"value\":\"" + value + "\"}";

            System.out.println("Sending to: " + url);
            System.out.println("Body: " + json);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Content-Type", "application/json")
                    .header("Accept", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json, StandardCharsets.UTF_8))
                    .build();

            HttpResponse<String> response = client.send(
                    request, HttpResponse.BodyHandlers.ofString()
            );
            System.out.println("Response [" + command + " " + value + "]: " + response.body());

        } catch (Exception e) {
            System.err.println("Failed to send: " + command + " " + value);
            e.printStackTrace();
        }
    }
}