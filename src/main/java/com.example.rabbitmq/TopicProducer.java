package com.example.rabbitmq;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class TopicProducer {
    private static final String EXCHANGE_NAME = "app_topic_ex";

    public static void main(String[] args) {
        try (Connection connection = RabbitMQConfig.getConnectionFactory().newConnection();
             Channel channel = connection.createChannel()) {

            channel.exchangeDeclare(EXCHANGE_NAME, "topic", true);

            Scanner scanner = new Scanner(System.in);
            while (true) {
                System.out.print("to exit enter 0 > ");
                String message = scanner.nextLine();

                if (message.equals("0")) {
                    break;
                }

                channel.basicPublish(EXCHANGE_NAME, "eu.topic.*.sports", null, message.getBytes(StandardCharsets.UTF_8));
                System.out.println(" [Producer] Sent [eu.topic.*.sports]: " + message);
                channel.basicPublish(EXCHANGE_NAME, "us.topic.*.sports", null, message.getBytes(StandardCharsets.UTF_8));
                System.out.println(" [Producer] Sent [us.topic.*.sports]: " + message);


                System.out.println("You entered: " + message);
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
