package webservices;

import com.sun.net.httpserver.HttpServer;
import model.Pizza;
import util.JsonUtil;

import java.io.OutputStream;
import java.net.InetSocketAddress;

public class WebServiceServer {

    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/pizza", exchange -> {
            Pizza pizza = new Pizza("Medium", "Stuffed", "Cheese");

            String response = JsonUtil.toJson(pizza);

            exchange.sendResponseHeaders(200, response.length());
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        });

        server.start();
        System.out.println("Server running on http://localhost:8080/pizza");
    }
}