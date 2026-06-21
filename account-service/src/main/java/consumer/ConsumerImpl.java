package consumer;

import com.google.gson.Gson;
import common.config.ModuleConfig;
import io.vertx.core.Vertx;
import io.vertx.rabbitmq.RabbitMQClient;
import model.Account;
import router.starter.app.common.constants.Constants;
import service.IAccountService;

import javax.inject.Inject;

public class ConsumerImpl implements IConsumer {

    private final Vertx vertx;
    private final RabbitMQClient client;
    private final ModuleConfig config;
    private final Gson gson;
    private final IAccountService accountService;

    @Inject
    public ConsumerImpl(
            Vertx vertx,
            RabbitMQClient client,
            ModuleConfig config,
            Gson gson,
            IAccountService accountService
    ) {
        this.vertx = vertx;
        this.client = client;
        this.config = config;
        this.gson = gson;
        this.accountService = accountService;
    }

    @Override
    public void start() {
        System.out.println("Starting RabbitMQ consumer...");
        client.start(ar -> {
            if (ar.succeeded()) {
                System.out.println("RabbitMQ connected");
                ensureQueue();
                setupFanout();
            } else {
                System.err.println("RabbitMQ failed: " + ar.cause().getMessage());
            }
        });
    }

    private void ensureQueue() {
        client.queueDeclare(Constants.ACCOUNT_QUEUE, true, false, false, q -> {
            if (q.succeeded()) {
                consumeAccount();
            } else {
                System.err.println("Queue error: " + q.cause().getMessage());
            }
        });

        client.queueDeclare(Constants.MANAGE_ACCOUNT_QUEUE, true, false, false, q -> {
            if (q.succeeded()) {
                consumeManageAccount();
            } else {
                System.err.println("Queue error: " + q.cause().getMessage());
            }
        });
    }

    private void consumeAccount() {
        client.basicConsumer(Constants.ACCOUNT_QUEUE, res -> {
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

    private void consumeManageAccount() {
        client.basicConsumer(Constants.MANAGE_ACCOUNT_QUEUE, res -> {
            if (res.succeeded()) {
                res.result().handler(msg -> {
                    try {
                        String body = msg.body().toString();
                        System.out.println("Body MANAGE_ACCOUNT_QUEUE: " + body);

                        Account account = gson.fromJson(body, Account.class );
                        accountService.create(account)
                                .onSuccess(saved -> {
                                    System.out.println("Account created: " + saved.getId() );
                                })
                                .onFailure(err -> {
                                    System.err.println(
                                            "Create account failed: "+ err.getMessage()
                                    );
                                });

                    } catch (Exception e) {
                        System.err.println("Error: " + e.getMessage());
                    }
                });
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
                        System.err.println("Exchange error: " + ex.cause().getMessage());
                        return;
                    }

                    client.queueDeclare(
                            Constants.ACCOUNT_QUEUE,
                            true,
                            false,
                            false,
                            q -> {

                                if (q.failed()) {
                                    System.err.println("Queue error: " + q.cause().getMessage());
                                    return;
                                }

                                client.queueBind(
                                        Constants.ACCOUNT_QUEUE,
                                        Constants.EXAMPLE_EXCHANGE,
                                        "",
                                        bind -> {

                                            if (bind.succeeded()) {
                                                System.out.println("Queue bound to fanout exchange");
                                                consumeAccount();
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
}