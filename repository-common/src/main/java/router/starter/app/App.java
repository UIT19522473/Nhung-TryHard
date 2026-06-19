package router.starter.app;

import io.vertx.core.AbstractVerticle;
import org.apache.logging.log4j.Logger;

public class App extends AbstractVerticle {
  private static final Logger logger = org.apache.logging.log4j.LogManager.getLogger(App.class);

  @Override
  public void start() {
    logger.info("App started");
  }
}
