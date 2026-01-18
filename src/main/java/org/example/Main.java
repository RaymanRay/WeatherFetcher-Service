package org.example;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception {

        WeatherFetcher w = WeatherFetcher.getInstance();

        WeatherInfo[] weatherInfos = w.getWeatherFromCity();

        for (WeatherInfo weatherInfo : weatherInfos) {

            System.out.println(weatherInfo.getTime() + " : " + weatherInfo.getTemp() + " Grad");

        }

    }
}