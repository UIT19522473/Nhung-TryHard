package router.starter.module;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.inject.*;
import io.vertx.core.Context;
import io.vertx.core.Vertx;
import io.vertx.rabbitmq.RabbitMQClient;
import io.vertx.rabbitmq.RabbitMQOptions;
import router.starter.app.adapter.HeaderAdapter;
import router.starter.app.dto.HeadersRequest;
import router.starter.common.config.ModuleConfig;
import router.starter.common.config.MqConfig;
import router.starter.common.start.Properties;
import router.starter.consumer.ConsumerImpl;
import router.starter.consumer.IConsumer;
import router.starter.controller.AccountController;
import router.starter.controller.IAccountController;
import router.starter.controller.ILoginController;
import router.starter.controller.LoginController;

import java.util.logging.Logger;

public class RouterModule extends AbstractModule {
  private final Logger LOGGER = Logger.getLogger(RouterModule.class.getName());

  private Vertx vertx;
  private Context context;

  @Inject
  public RouterModule(Vertx vertx, Context context) {
    this.vertx = vertx;
    this.context = context;
  }

  @Provides
  @Singleton
  public Vertx getVertx() {
    return vertx;
  }

  @Provides
  @Singleton
  public Context getContext() {
    return context;
  }

  @Provides
  @Singleton
  public ModuleConfig getModuleConfig() {
    return (ModuleConfig) Properties.loadProperties(context.config().encode(), new ModuleConfig());
  }

  @Provides
  @Singleton
  public Gson getGson() {
    return new GsonBuilder().registerTypeAdapter(
      HeadersRequest.class,
      new HeaderAdapter()
    ).setPrettyPrinting().create();
  }

  @Provides
  @Singleton
  public RabbitMQClient provideRabbitMQClient(ModuleConfig moduleConfig, Vertx vertx) {

    MqConfig mq = moduleConfig.getMqConfig();

    RabbitMQOptions options = new RabbitMQOptions()
      .setHost(mq.getHost())
      .setPort(mq.getPort())
      .setUser(mq.getUser())
      .setPassword(mq.getPass())
      .setVirtualHost(mq.getVirtualHost());

    RabbitMQClient client = RabbitMQClient.create(vertx, options);

    client.start(res -> {
      if (res.succeeded()) {
        LOGGER.info("RabbitMQ connected");
      } else {
        LOGGER.severe("RabbitMQ connection failed: " + res.cause().getMessage());
      }
    });

    return client;
  }

  @Override
  protected void configure() {
    try {
      LOGGER.info("configure2 start");
      bind(IConsumer.class).to(ConsumerImpl.class).in(Scopes.SINGLETON);
      bind(ILoginController.class).to(LoginController.class).in(Scopes.SINGLETON);
      bind(IAccountController.class).to(AccountController.class).in(Scopes.SINGLETON);

    } catch (Exception e) {
      LOGGER.severe("Failed to configure RouterModule: " + e.getMessage());
    }
  }
}
