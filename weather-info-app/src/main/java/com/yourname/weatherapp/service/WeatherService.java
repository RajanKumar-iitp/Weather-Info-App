package com.yourname.weatherapp.service;

import com.yourname.weatherapp.model.Weather;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.*;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Date;

public class WeatherService {
    private static final String API_KEY = "d268dde823d5721a495e5d94f76765e6";

    public Weather getWeather(String city) throws Exception {
        String url = "https://api.openweathermap.org/data/2.5/weather?q=" + 
                      city + "&appid=" + API_KEY;
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpClient client = HttpClient.newHttpClient();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(response.body());

        if (root.has("main")) {
            double temp = root.get("main").get("temp").asDouble() - 273.15;
            String desc = root.get("weather").get(0).get("description").asText();
            String icon = root.get("weather").get(0).get("icon").asText();
            logSearch(city);
            return new Weather(city, temp, desc, icon);
        } else {
            throw new Exception("City not found");
        }
    }

    private void logSearch(String city) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("search_log.txt", true))) {
            writer.write("Searched: " + city + " at " + new Date() + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
