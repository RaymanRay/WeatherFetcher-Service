package org.example;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import java.util.Scanner;

public class WeatherFetcher {

    private static WeatherFetcher instance;

    private WeatherFetcher() {
    }

    public static WeatherFetcher getInstance() {
        if (instance == null) {
            instance = new WeatherFetcher();
        }

        return instance;
    }

    public WeatherInfo[] getWeatherFromCity() throws Exception {

        // Auf https://openweathermap.org einen API Schlüssel besorgen
        // und unter den Environment Variablen eintragen
        String apiKey = System.getenv("WEATHER_API_KEY");
        if(apiKey == null) {
            throw new Exception("API Key wurde nicht gefunden! Bitte WEATHER_API_KEY als Umgebungsvariable setzen");
        }

        System.out.println("Wähle eine Stadt in der die Temperatur angezeigt werden soll");

        Scanner myScan = new Scanner(System.in);
        String city = myScan.next();

        String uri = "https://api.openweathermap.org/data/2.5/forecast?q="
                + city
                + "&mode=xml&appid=" + apiKey
                + "&units=metric";

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder docBuilder = factory.newDocumentBuilder();

        Document document = docBuilder.parse(uri);

        NodeList times = document.getElementsByTagName("time");
        NodeList temp = document.getElementsByTagName("temperature");

        WeatherInfo[] weatherInfos = new WeatherInfo[times.getLength()];

        System.out.println("In der Stadt " + city + " ist folgende Temperatur:");

        for (int x = 0; x < times.getLength(); x++) {
            Node time = times.item(x);
            Node tem = temp.item(x);

            String timeAttributes = time.getAttributes().getNamedItem("from").getNodeValue();
            String tempAttributes = tem.getAttributes().getNamedItem("value").getNodeValue();

            weatherInfos[x] = new WeatherInfo(timeAttributes, tempAttributes);
        }
        return weatherInfos;
    }
}
