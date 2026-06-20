package router.starter.common.start;

import router.starter.app.start.HttpServerConfig;
import router.starter.common.config.ModuleConfig;

import java.util.logging.Logger;

public class Properties {

  private static final Logger logger = Logger.getLogger(Properties.class.getName());

  public static ModuleConfig loadProperties(String filePath, ModuleConfig moduleConfig) {

    try {
      HttpServerConfig http = new HttpServerConfig();
      http.setHost(System.getenv().getOrDefault("HTTP_HOST", "localhost"));
      http.setPort(Integer.parseInt(System.getenv().getOrDefault("HTTP_PORT", "8081")));

      moduleConfig
        .setHttpServer(http)
        .setIdleTimeOut(30)
        .setWorkerPoolSize(10)
        .setWorkerMaxExecuteTime(20000L);

      return moduleConfig;

    } catch (Exception e) {
      logger.severe("Failed to load properties from " + filePath + ": " + e.getMessage());
      throw new RuntimeException(e);
    }
  }
}
