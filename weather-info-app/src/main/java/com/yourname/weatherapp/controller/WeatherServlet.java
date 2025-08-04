package com.yourname.weatherapp.controller;

import com.yourname.weatherapp.model.Weather;
import com.yourname.weatherapp.service.WeatherService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/weather")
public class WeatherServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String city = request.getParameter("city");
        if (city == null || city.trim().isEmpty()) {
            request.setAttribute("error", "City name cannot be empty");
            request.getRequestDispatcher("index.jsp").forward(request, response);
            return;
        }

        try {
            WeatherService service = new WeatherService();
            Weather weather = service.getWeather(city.trim());
            request.setAttribute("weather", weather);
        } catch (Exception e) {
            request.setAttribute("error", "Could not fetch weather: " + e.getMessage());
        }
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
}
