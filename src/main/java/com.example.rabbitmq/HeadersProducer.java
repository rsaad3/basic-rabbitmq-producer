package com.example.rabbitmq;

import com.rabbitmq.client.AMQP;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class HeadersProducer {
    private static final String EXCHANGE_NAME = "app_headers_ex";

    public static void main(String[] args) {
        try (Connection connection = RabbitMQConfig.getConnectionFactory().newConnection();
             Channel channel = connection.createChannel()) {

            channel.exchangeDeclare(EXCHANGE_NAME, "headers", true);
            // Define Message Headers
            Map<String, Object> headersMap = new HashMap<>();
            headersMap.put("format", "pdf");
            headersMap.put("type", "report");

            AMQP.BasicProperties props = new AMQP.BasicProperties.Builder()
                    .headers(headersMap)
                    .build();

            Scanner scanner = new Scanner(System.in);
            while (true) {
                System.out.print("to exit enter 0 > ");
                String message = scanner.nextLine();

                if (message.equals("0")) {
                    break;
                }

                channel.basicPublish(EXCHANGE_NAME, "", props, message.getBytes(StandardCharsets.UTF_8));
                System.out.println(" [Producer] Sent message with headers {format=pdf, type=report}");


                System.out.println("You entered: " + message);
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
