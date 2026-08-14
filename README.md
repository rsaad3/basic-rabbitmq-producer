# Basic RabbitMQ Producer Application

A standalone Java application demonstrating how to produce messages to **RabbitMQ** using four fundamental Exchange patterns: **Direct**, **Fanout**, **Headers**, and **Topic**.

## Architecture & Exchange Patterns

This repository contains interactive CLI producers that publish messages to specific durable exchanges:

1. **Direct Producer (`DirectProducer.java`)**
   * **Exchange:** `app_direct_ex` (`direct`)
   * **Routing Key:** `order.created`
   * **Use Case:** Unicast routing based on exact key matching.

2. **Fanout Producer (`FanoutProducer.java`)**
   * **Exchange:** `app_fanout_ex` (`fanout`)
   * **Routing Key:** Ignored/Empty
   * **Use Case:** Broadcast messaging to all queues bound to the exchange.

3. **Headers Producer (`HeadersProducer.java`)**
   * **Exchange:** `app_headers_ex` (`headers`)
   * **Routing Key:** Ignored/Empty
   * **Message Properties:** Headers `format=pdf`, `type=report`
   * **Use Case:** Routing based on message header attributes rather than routing keys.

4. **Topic Producer (`TopicProducer.java`)**
   * **Exchange:** `app_topic_ex` (`topic`)
   * **Routing Keys:** `eu.topic.*.sports`, `us.topic.*.sports`
   * **Use Case:** Multicast routing where queues bind using wildcard patterns (`*` for one word, `#` for zero or more).

---

## Prerequisites

* **Java Development Kit (JDK):** Version 17 or higher
* **Apache Maven:** 3.8+
* **RabbitMQ Server:** Running locally on port `5672` (default credentials: `guest`/`guest`)

### Starting RabbitMQ via Docker (Optional)

If you do not have RabbitMQ installed locally, you can spin up a container with the management UI:

```bash
docker run -d --name rabbitmq -p 5672:5672 -p 15672:15672 rabbitmq:3-management