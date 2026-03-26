package rabbitmq;

import com.rabbitmq.client.*;
import model.Pizza;
import util.JsonUtil;

public class RabbitReceiver {

    private final static String QUEUE_NAME = "pizzaQueue";

    public static void main(String[] argv) throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        channel.queueDeclare(QUEUE_NAME, false, false, false, null);

        System.out.println("Waiting for messages...");

        DeliverCallback deliverCallback = (consumerTag, delivery) -> {
            String message = new String(delivery.getBody(), "UTF-8");

            Pizza pizza = JsonUtil.fromJson(message, Pizza.class);

            System.out.println("Received: " + pizza);
        };

        channel.basicConsume(QUEUE_NAME, true, deliverCallback, consumerTag -> { });
    }
}