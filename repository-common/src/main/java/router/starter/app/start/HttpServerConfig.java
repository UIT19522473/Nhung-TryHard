package router.starter.app.start;

public class HttpServerConfig {

  private String host;
  private Integer port;


  public String getHost() {
    return host;
  }

  public HttpServerConfig setHost(String host) {
    this.host = host;
    return this;
  }

  public Integer getPort() {
    return port;
  }

  public HttpServerConfig setPort(Integer port) {
    this.port = port;
    return this;
  }
}
