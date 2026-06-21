package router.starter.consumer;

import com.google.inject.Inject;
import io.vertx.core.Vertx;
import io.vertx.core.http.HttpServer;
import io.vertx.core.http.HttpServerOptions;
import io.vertx.ext.web.Router;
import router.starter.common.config.ModuleConfig;
import router.starter.controller.IAccountController;
import router.starter.controller.ILoginController;

import java.util.logging.Logger;

public class ConsumerImpl implements IConsumer {

  private final Logger LOGGER = Logger.getLogger(ConsumerImpl.class.getName());

  private final Vertx vertx;
  private final ModuleConfig moduleConfig;
  private final ILoginController loginController;
  private final IAccountController accountController;


  private HttpServer server;

  @Inject
  public ConsumerImpl(Vertx vertx,
                      ModuleConfig moduleConfig,
                      ILoginController loginController,
                      IAccountController accountController) {
    this.vertx = vertx;
    this.moduleConfig = moduleConfig;

    this.loginController = loginController;
    this.accountController = accountController;

  }


  @Override
  public void start() {
    if (server == null) {
      throw new IllegalStateException("HTTP server not initialized. Call usingRestful() first.");
    }

    server.listen(res -> {
      if (res.succeeded()) {
        LOGGER.info("HTTP started on port " + moduleConfig.getHttpServer().getPort());
      } else {
        LOGGER.severe("HTTP start failed: " + res.cause().getMessage());
      }
    });
  }

  @Override
  public IConsumer usingRestful() {

    server = vertx.createHttpServer(
      new HttpServerOptions()
        .setHost(moduleConfig.getHttpServer().getHost())
        .setPort(moduleConfig.getHttpServer().getPort())
        .setIdleTimeout(moduleConfig.getIdleTimeOut())
    );

    Router router = Router.router(vertx);
    server.requestHandler(router);

    loginController.handlerRouter(router);
    accountController.handlerRouter(router);

    return this;
  }

  @Override
  public IConsumer usingRabbitMq() {
    return this;
  }
}
