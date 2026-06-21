package router.starter.controller;

import com.google.gson.Gson;
import com.google.inject.Inject;
import io.vertx.core.buffer.Buffer;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.RoutingContext;
import io.vertx.rabbitmq.RabbitMQClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import router.starter.app.common.constants.Constants;
import router.starter.app.common.response.ApiResponse;
import router.starter.app.common.response.ErrorCode;
import router.starter.app.common.utils.Id;
import router.starter.common.dto.CreateAccountRequest;
import router.starter.consumer.Event;

public class AccountController implements IAccountController {

  private final Logger LOGGER = LoggerFactory.getLogger(AccountController.class);

  private final Gson gson;
  private final RabbitMQClient rabbitClient;

  @Inject
  public AccountController(Gson gson, RabbitMQClient rabbitClient) {
    this.gson = gson;
    this.rabbitClient = rabbitClient;
  }

  @Override
  public void handlerRouter(Router router) {
    router.post("/v1/account").handler(this::handleCreateAccount);
  }

  public void handleCreateAccount(RoutingContext ctx) {

    final String traceId = Id.generate();
    try {

      ctx.request().bodyHandler(buffer -> {

        try {
          if (buffer == null || buffer.length() == 0) {
            ctx.response()
              .setStatusCode(ErrorCode.BAD_REQUEST.code())
              .putHeader("content-type", "application/json")
              .end(gson.toJson(
                ApiResponse.error(
                  ErrorCode.BAD_REQUEST,
                  "Request body is empty",
                  traceId
                )
              ));
            return;
          }

          CreateAccountRequest request =
            gson.fromJson(
              buffer.toString(),
              CreateAccountRequest.class
            );

          if (request == null) {
            ctx.response()
              .setStatusCode(ErrorCode.BAD_REQUEST.code())
              .putHeader("content-type", "application/json")
              .end(gson.toJson(
                ApiResponse.error(
                  ErrorCode.BAD_REQUEST,
                  "Invalid request body",
                  traceId
                )
              ));
            return;
          }

          if (request.getName() == null ||
            request.getName().trim().isEmpty()) {

            ctx.response()
              .setStatusCode(ErrorCode.BAD_REQUEST.code())
              .putHeader("content-type", "application/json")
              .end(
                gson.toJson(
                  ApiResponse.error(
                    ErrorCode.BAD_REQUEST,
                    "Name is required",
                    traceId
                  )
                )
              );
            return;
          }

          if (request.getEmail() == null ||
            request.getEmail().trim().isEmpty()) {

            ctx.response()
              .setStatusCode(ErrorCode.BAD_REQUEST.code())
              .putHeader("content-type", "application/json")
              .end(
                gson.toJson(
                  ApiResponse.error(
                    ErrorCode.BAD_REQUEST,
                    "Email is required",
                    traceId
                  )
                )
              );
            return;
          }

          Event<CreateAccountRequest> event =
            new Event<>(
              "CREATE_ACCOUNT",
              ErrorCode.SUCCESS.message(),
              traceId,
              request
            );

          String message = gson.toJson(event);

          rabbitClient.basicPublish(
            "",
            Constants.MANAGE_ACCOUNT_QUEUE,
            Buffer.buffer(message),
            pub -> {

              if (pub.succeeded()) {

                ctx.response()
                  .setStatusCode(ErrorCode.SUCCESS.code())
                  .putHeader("content-type", "application/json")
                  .end(
                    gson.toJson(
                      ApiResponse.ok(
                        "Account request sent",
                        traceId
                      )
                    )
                  );

              } else {

                LOGGER.error(
                  "RabbitMQ publish failed. traceId={}",
                  traceId,
                  pub.cause()
                );

                ctx.response()
                  .setStatusCode(ErrorCode.INTERNAL_ERROR.code())
                  .putHeader("content-type", "application/json")
                  .end(
                    gson.toJson(
                      ApiResponse.error(
                        ErrorCode.RABBITMQ_ERROR,
                        pub.cause().getMessage(),
                        traceId
                      )
                    )
                  );
              }
            }
          );

        } catch (com.google.gson.JsonSyntaxException ex) {

          LOGGER.error(
            "Invalid JSON request. traceId={}",
            traceId,
            ex
          );

          ctx.response()
            .setStatusCode(ErrorCode.BAD_REQUEST.code())
            .putHeader("content-type", "application/json")
            .end(
              gson.toJson(
                ApiResponse.error(
                  ErrorCode.BAD_REQUEST,
                  "Invalid JSON format",
                  traceId
                )
              )
            );

        } catch (Exception ex) {

          LOGGER.error("Unexpected error while processing request. traceId={}",
            traceId,
            ex
          );

          ctx.response()
            .setStatusCode(ErrorCode.INTERNAL_ERROR.code())
            .putHeader("content-type", "application/json")
            .end(
              gson.toJson(
                ApiResponse.error(
                  ErrorCode.INTERNAL_ERROR,
                  ex.getMessage(),
                  traceId
                )
              )
            );
        }
      });

    } catch (Exception ex) {

      LOGGER.error(
        "Fatal error in handleCreateAccount. traceId={}",
        traceId,
        ex
      );

      ctx.response()
        .setStatusCode(ErrorCode.INTERNAL_ERROR.code())
        .putHeader("content-type", "application/json")
        .end(
          gson.toJson(
            ApiResponse.error(
              ErrorCode.INTERNAL_ERROR,
              ex.getMessage(),
              traceId
            )
          )
        );
    }
  }
}
