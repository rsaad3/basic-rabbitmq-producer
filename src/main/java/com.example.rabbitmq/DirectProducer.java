package com.example.rabbitmq;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class DirectProducer {
    private static final String EXCHANGE_NAME = "app_direct_ex";

    public static void main(String[] args) {
        try (Connection connection = RabbitMQConfig.getConnectionFactory().newConnection();
             Channel channel = connection.createChannel()) {

            channel.exchangeDeclare(EXCHANGE_NAME, "direct", true);

            Scanner scanner = new Scanner(System.in);
            while (true) {
                System.out.print("to exit enter 0 > ");
                String orderDesc = scanner.nextLine();

                if (orderDesc.equals("0")) {
                    break;
                }

                channel.basicPublish(EXCHANGE_NAME, "order.created", null, orderDesc.getBytes(StandardCharsets.UTF_8));
                System.out.println(" [Producer] Sent [message]: " + orderDesc);


                System.out.println("You entered: " + orderDesc);
            }
            

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
