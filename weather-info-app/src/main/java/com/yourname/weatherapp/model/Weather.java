package com.yourname.weatherapp.model;

public class Weather {
    private String city;
    private double temperature;
    private String description;
    private String icon;

    public Weather(String city, double temperature, String description, String icon) {
        this.city = city;
        this.temperature = temperature;
        this.description = description;
        this.icon = icon;
    }

    public String getCity() { return city; }
    public double getTemperature() { return temperature; }
    public String getDescription() { return description; }
    public String getIcon() { return icon; }
}
