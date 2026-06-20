package consumer;

import com.google.gson.Gson;
import common.config.ModuleConfig;
import io.vertx.core.Vertx;
import io.vertx.rabbitmq.RabbitMQClient;
import io.vertx.rabbitmq.RabbitMQOptions;

import javax.inject.Inject;

public class ConsumerImpl implements IConsumer {

    private final Vertx vertx;
    private final RabbitMQClient client;
    private final ModuleConfig config;
    private final Gson gson;

    @Inject
    public ConsumerImpl(Vertx vertx, ModuleConfig config, Gson gson) {
        this.vertx = vertx;
        this.config = config;
        this.gson = gson;

        RabbitMQOptions options = new RabbitMQOptions()
                .setHost(config.getHost())
                .setPort(config.getPort())
                .setUser(config.getUser())
                .setPassword(config.getPass())
                .setVirtualHost(config.getVirtualHost())
                .setConnectionTimeout(config.getConnectionTimeout())
                .setHandshakeTimeout(config.getHandshakeTimeout());

        this.client = RabbitMQClient.create(vertx, options);
    }

    @Override
    public void start() {

        System.out.println("Starting RabbitMQ consumer...");
        client.start(ar -> {
            if (ar.succeeded()) {
                System.out.println("RabbitMQ connected");
                ensureQueue();
            } else {
                System.err.println("RabbitMQ failed: " + ar.cause().getMessage());
            }
        });
    }

    private void ensureQueue() {
        client.queueDeclare("account.queue", true, false, false, q -> {
            if (q.succeeded()) {
                consume();
            } else {
                System.err.println("Queue error: " + q.cause().getMessage());
            }
        });
    }

    private void consume() {
        client.basicConsumer("account.queue", res -> {
            if (res.succeeded()) {
                res.result().handler(msg ->
                        System.out.println("Received: " + msg.body().toString())
                );
            }
        });
    }
}