package router.starter.common.config;

public class MqConfig {

  private String host;
  private int port;
  private String user;
  private String pass;
  private String virtualHost;
  private boolean automaticRecovery;
  private int connectionTimeout;
  private int handshakeTimeout;

  public MqConfig() {
    this.host = getEnv("RABBITMQ_HOST", "localhost");
    this.port = Integer.parseInt(getEnv("RABBITMQ_PORT", "5672"));
    this.user = getEnv("RABBITMQ_USER", "admin");
    this.pass = getEnv("RABBITMQ_PASS", "admin123");

    this.virtualHost = getEnv("RABBITMQ_VHOST", "/");

    this.automaticRecovery = true;
    this.connectionTimeout = 30000;
    this.handshakeTimeout = 10000;
  }

  private String getEnv(String key, String def) {
    String val = System.getenv(key);
    return (val == null || val.trim().isEmpty()) ? def : val;
  }

  public String getHost() {
    return host;
  }

  public MqConfig setHost(String host) {
    if (host != null) this.host = host;
    return this;
  }

  public int getPort() {
    return port;
  }

  public MqConfig setPort(int port) {
    if (port > 0) this.port = port;
    return this;
  }

  public String getUser() {
    return user;
  }

  public MqConfig setUser(String user) {
    if (user != null) this.user = user;
    return this;
  }

  public String getPass() {
    return pass;
  }

  public MqConfig setPass(String pass) {
    if (pass != null) this.pass = pass;
    return this;
  }

  public String getVirtualHost() {
    return virtualHost;
  }

  public MqConfig setVirtualHost(String virtualHost) {
    if (virtualHost != null) this.virtualHost = virtualHost;
    return this;
  }

  public boolean isAutomaticRecovery() {
    return automaticRecovery;
  }

  public MqConfig setAutomaticRecovery(boolean automaticRecovery) {
    this.automaticRecovery = automaticRecovery;
    return this;
  }

  public int getConnectionTimeout() {
    return connectionTimeout;
  }

  public MqConfig setConnectionTimeout(int connectionTimeout) {
    if (connectionTimeout > 0) this.connectionTimeout = connectionTimeout;
    return this;
  }

  public int getHandshakeTimeout() {
    return handshakeTimeout;
  }

  public MqConfig setHandshakeTimeout(int handshakeTimeout) {
    if (handshakeTimeout > 0) this.handshakeTimeout = handshakeTimeout;
    return this;
  }
}
