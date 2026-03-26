package webservices;

import model.Pizza;
import util.JsonUtil;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class WebServiceClient {

    public static void main(String[] args) throws Exception {
        URL url = new URL("http://localhost:8080/pizza");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();

        conn.setRequestMethod("GET");

        BufferedReader reader = new BufferedReader(
                new InputStreamReader(conn.getInputStream())
        );

        String inputLine;
        StringBuilder response = new StringBuilder();

        while ((inputLine = reader.readLine()) != null) {
            response.append(inputLine);
        }
        reader.close();

        Pizza pizza = JsonUtil.fromJson(response.toString(), Pizza.class);

        System.out.println("Received from Web Service: " + pizza);
    }
}