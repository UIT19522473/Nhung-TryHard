package router.starter.common.start;

import com.google.gson.JsonObject;
import router.starter.app.start.HttpServerConfig;
import router.starter.common.config.ModuleConfig;

import java.util.logging.Logger;

public class Properties {
  private static final Logger logger = Logger.getLogger(Properties.class.getName());

  public static Object loadProperties(String filePath, ModuleConfig moduleConfig) {
    try {
      //TODO will load moduleConfig here
      HttpServerConfig httpServerConfig = new HttpServerConfig();
      httpServerConfig.setHost("localhost");
      httpServerConfig.setPort(8081);

      moduleConfig
        .setHttpServer(httpServerConfig)
        .setIdleTimeOut(30)
        .setWorkerPoolSize(10)
        .setWorkerMaxExecuteTime(20000L);

      return moduleConfig;
    } catch (Exception e) {
      logger.severe("Failed to load properties from " + filePath + ": " + e.getMessage());
      return null;
    }
  }
}
