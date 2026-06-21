package router.starter.controller;

import com.google.gson.Gson;
import com.google.inject.Inject;
import io.vertx.core.buffer.Buffer;
import io.vertx.rabbitmq.RabbitMQClient;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.RoutingContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import router.starter.app.common.constants.Constants;
import router.starter.app.common.response.ApiResponse;
import router.starter.app.common.response.ErrorCode;
import router.starter.app.common.utils.Id;
import router.starter.consumer.Event;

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
    router.get("/v1/ping").handler(this::handlerDirect);
    router.get("/v1/fanout").handler(this::handlerFanout);
  }

  public void handlerDirect(RoutingContext ctx) {

    String traceId = Id.generate();

    Event<Void> event = new Event<>(
      "pong",
      ErrorCode.SUCCESS.message(),
      traceId,
      null
    );


    String message = gson.toJson(event);

    rabbitClient.basicPublish(
      "",
      Constants.ACCOUNT_QUEUE,
      Buffer.buffer(message),
      pub -> {

        if (pub.succeeded()) {

          ctx.response()
            .setStatusCode(ErrorCode.SUCCESS.code())
            .putHeader("content-type", "application/json")
            .end(gson.toJson(
              ApiResponse.ok("Pong!", traceId)
            ));

        } else {

          LOGGER.error("RabbitMQ publish failed", pub.cause());

          ctx.response()
            .setStatusCode(ErrorCode.INTERNAL_ERROR.code())
            .end(gson.toJson(
              ApiResponse.error(
                ErrorCode.RABBITMQ_ERROR,
                pub.cause().getMessage(),
                traceId
              )
            ));
        }
      }
    );
  }


  public void handlerFanout(RoutingContext ctx) {

    String traceId = Id.generate();

    Event<Void> event = new Event<>(
      "fanout",
      ErrorCode.SUCCESS.message(),
      traceId,
      null
    );


    String message = gson.toJson(event);

    rabbitClient.basicPublish(
      Constants.EXAMPLE_EXCHANGE,
      "",
      Buffer.buffer(message),
      pub -> {

        if (pub.succeeded()) {

          ctx.response()
            .setStatusCode(ErrorCode.SUCCESS.code())
            .putHeader("content-type", "application/json")
            .end(gson.toJson(
              ApiResponse.ok("Publish fanout successfully!", traceId)
            ));

        } else {

          LOGGER.error("RabbitMQ publish fanout failed", pub.cause());

          ctx.response()
            .setStatusCode(ErrorCode.INTERNAL_ERROR.code())
            .end(gson.toJson(
              ApiResponse.error(
                ErrorCode.RABBITMQ_ERROR,
                pub.cause().getMessage(),
                traceId
              )
            ));
        }
      }
    );
  }
}
