package consumer;

import com.google.gson.Gson;
import common.config.ModuleConfig;
import io.vertx.core.Vertx;
import io.vertx.rabbitmq.RabbitMQClient;
import router.starter.app.common.constants.Constants;

import javax.inject.Inject;

public class ConsumerImpl implements IConsumer {

    private final Vertx vertx;
    private final RabbitMQClient client;
    private final ModuleConfig config;
    private final Gson gson;

    @Inject
    public ConsumerImpl(
            Vertx vertx,
            RabbitMQClient client,
            ModuleConfig config,
            Gson gson
    ) {
        this.vertx = vertx;
        this.client = client;
        this.config = config;
        this.gson = gson;
    }

    @Override
    public void start() {
        System.out.println("Starting RabbitMQ consumer...");

        client.start(ar -> {
            if (ar.succeeded()) {
                System.out.println("RabbitMQ connected");
                setupFanout();
            } else {
                System.err.println("RabbitMQ connection failed: " + ar.cause().getMessage());
            }
        });
    }

    private void setupFanout() {

        client.exchangeDeclare(
                Constants.EXAMPLE_EXCHANGE,
                "fanout",
                true,
                false,
                ex -> {

                    if (ex.failed()) {
                        System.err.println("Exchange declare failed: " + ex.cause().getMessage());
                        return;
                    }

                    System.out.println("Exchange ready: " + Constants.EXAMPLE_EXCHANGE);

                    client.queueDeclare(
                            Constants.USER_QUEUE,
                            true,
                            false,
                            false,
                            q -> {

                                if (q.failed()) {
                                    System.err.println("Queue declare failed: " + q.cause().getMessage());
                                    return;
                                }

                                System.out.println("Queue ready: " + Constants.USER_QUEUE);
                                client.queueBind(
                                        Constants.USER_QUEUE,
                                        Constants.EXAMPLE_EXCHANGE,
                                        "",
                                        bind -> {

                                            if (bind.succeeded()) {
                                                System.out.println("Queue bound to fanout exchange");
                                                consume();
                                            } else {
                                                System.err.println("Bind error: " + bind.cause().getMessage());
                                            }
                                        }
                                );
                            }
                    );
                }
        );
    }

    private void consume() {
        client.basicConsumer(Constants.USER_QUEUE, res -> {
            if (res.succeeded()) {
                res.result().handler(msg -> {
                    try {
                        String body = msg.body().toString();
                        System.out.println("Body: " + body);

                    } catch (Exception e) {
                        System.err.println("Error: " + e.getMessage());
                    }
                });
            }
        });
    }
}