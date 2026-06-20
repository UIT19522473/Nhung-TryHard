package router.starter.controller;

import com.google.gson.Gson;
import com.google.inject.Inject;
import io.vertx.core.buffer.Buffer;
import io.vertx.rabbitmq.RabbitMQClient;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.RoutingContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoginController implements ILoginController {

  private final Logger LOGGER = LoggerFactory.getLogger(LoginController.class);

  private final Gson gson;
  private final RabbitMQClient rabbitClient;

  @Inject
  public LoginController(Gson gson, RabbitMQClient rabbitClient) {
    this.gson = gson;
    this.rabbitClient = rabbitClient;
  }

  @Override
  public void handlerRouter(Router router) {
    router.get("/v1/hello-world").handler(this::handlerLogin);
  }

  public void handlerLogin(RoutingContext ctx) {

    String message = gson.toJson(new Event("hello-world", "ok"));

    rabbitClient.basicPublish(
      "",
      "account.queue",
      Buffer.buffer(message),
      pub -> {

        if (pub.succeeded()) {
          ctx.response()
            .setStatusCode(200)
            .end("message sent to rabbitmq");
        } else {
          LOGGER.error("Publish failed: {}", pub.cause().getMessage());
          ctx.response()
            .setStatusCode(500)
            .end("failed to publish");
        }
      }
    );
  }

  static class Event {
    String event;
    String status;

    Event(String event, String status) {
      this.event = event;
      this.status = status;
    }
  }
}
