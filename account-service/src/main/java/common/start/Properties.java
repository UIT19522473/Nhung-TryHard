package common.start;

import common.config.ModuleConfig;

import java.util.logging.Logger;

public class Properties {

  private static final Logger logger = Logger.getLogger(Properties.class.getName());

  public static ModuleConfig loadProperties(ModuleConfig config) {

    try {
      String host = System.getenv("RABBITMQ_HOST");
      String port = System.getenv("RABBITMQ_PORT");
      String user = System.getenv("RABBITMQ_USER");
      String pass = System.getenv("RABBITMQ_PASS");

      if (host != null) config.setHost(host);
      if (port != null) config.setPort(Integer.parseInt(port));
      if (user != null) config.setUser(user);
      if (pass != null) config.setPass(pass);

      return config;

    } catch (Exception e) {
      logger.severe("Failed to load config: " + e.getMessage());
      throw new RuntimeException(e);
    }
  }
}