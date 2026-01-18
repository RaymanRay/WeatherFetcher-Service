package org.example;

public class WeatherInfo {

    private final String time;
    private final String temperature;

    WeatherInfo(String time, String temperature) {
        this.time = time;
        this.temperature = temperature;
    }

    public String getTime() {
        return time;
    }

    public String getTemp() {
        return temperature;
    }
}
