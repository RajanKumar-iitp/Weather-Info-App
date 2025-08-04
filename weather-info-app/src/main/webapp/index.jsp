<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Weather Info App</title>
    <style>
        body { font-family: Arial; text-align: center; margin-top: 50px; }
        .box { border: 1px solid #ccc; padding: 30px; display: inline-block; border-radius: 10px; }
        .error { color: red; }
    </style>
</head>
<body>
    <div class="box">
        <h2>Check Weather</h2>
        <form action="weather" method="post">
            <input type="text" name="city" placeholder="Enter City" required>
            <button type="submit">Get Weather</button>
        </form>

        <%
            String error = (String) request.getAttribute("error");
            if (error != null) {
        %>
            <p class="error"><%= error %></p>
        <%
            }
            com.yourname.weatherapp.model.Weather weather = 
                (com.yourname.weatherapp.model.Weather) request.getAttribute("weather");
            if (weather != null) {
        %>
            <h3>Weather in <%= weather.getCity() %></h3>
            <p><strong>Temperature:</strong> <%= String.format("%.2f", weather.getTemperature()) %>°C</p>
            <p><strong>Description:</strong> <%= weather.getDescription() %></p>
        <%
            }
        %>
    </div>
</body>
</html>
