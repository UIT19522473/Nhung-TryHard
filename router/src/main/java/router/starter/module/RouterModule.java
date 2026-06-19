package router.starter.module;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.inject.*;
import io.vertx.core.Context;
import io.vertx.core.Vertx;
import router.starter.app.adapter.HeaderAdapter;
import router.starter.app.dto.HeadersRequest;
import router.starter.common.config.ModuleConfig;
import router.starter.common.start.Properties;
import router.starter.consumer.ConsumerImpl;
import router.starter.consumer.IConsumer;
import router.starter.consumer.ILoginConsumer;
import router.starter.consumer.LoginConsumer;

import java.util.logging.Logger;

public class RouterModule extends AbstractModule {
  private final Logger LOGGER = Logger.getLogger(RouterModule.class.getName());
  private Vertx vertx;
  private Context context;

  @Inject
  public RouterModule(Vertx vertx,
                      Context context) {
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
    return new GsonBuilder().registerTypeAdapter(HeadersRequest.class, new HeaderAdapter()).setPrettyPrinting().create();
  }

  @Override
  protected void configure() {
    try {
      LOGGER.info("configure2 start");
      bind(IConsumer.class).to(ConsumerImpl.class).in(Scopes.SINGLETON);
      bind(ILoginConsumer.class).to(LoginConsumer.class).in(Scopes.SINGLETON);
    } catch (Exception e) {
      LOGGER.severe("Failed to configure RouterModule: " + e.getMessage());
    }
  }
}
