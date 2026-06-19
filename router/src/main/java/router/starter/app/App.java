package router.starter.app;

import com.google.inject.Guice;
import com.google.inject.Injector;
import io.vertx.core.AbstractVerticle;
import io.vertx.core.Vertx;
import io.vertx.core.VertxOptions;
import router.starter.consumer.IConsumer;
import router.starter.module.RouterModule;

import java.util.logging.Logger;


public class App extends AbstractVerticle {
  private static final Logger logger = Logger.getLogger(App.class.getName());

  @Override
  public void start() {
    logger.info("App started");
    Vertx vertx = Vertx.vertx(new VertxOptions()
      .setWorkerPoolSize(10)
      .setMaxWorkerExecuteTime(20000)
    );
    try {
      Injector injector = Guice.createInjector(new RouterModule(vertx, context));

      IConsumer consumer = injector.getInstance(IConsumer.class);
      consumer
//              .usingRabbitMQ()
              .usingRestful()
              .start();
    } catch (Exception e) {
      logger.severe("Failed to deploy MainVerticle: " + e.getMessage());
    }
  }
}
