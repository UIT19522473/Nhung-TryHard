package router.starter.common.config;

import router.starter.app.start.HttpServerConfig;

public class ModuleConfig {

  private HttpServerConfig httpServer;
  private MqConfig mqConfig = new MqConfig();

  private Integer workerPoolSize;
  private Long workerMaxExecuteTime;
  private Integer idleTimeOut;

  private Long sessionExpire;
  private String verLogin;
  private String verOtp;
  private String verTransfer;


  public HttpServerConfig getHttpServer() {
    return httpServer;
  }

  public ModuleConfig setHttpServer(HttpServerConfig httpServer) {
    this.httpServer = httpServer;
    return this;
  }

  public MqConfig getMqConfig() {
    return mqConfig;
  }

  public ModuleConfig setMqConfig(MqConfig mqConfig) {
    this.mqConfig = mqConfig;
    return this;
  }

  public Integer getWorkerPoolSize() {
    return workerPoolSize;
  }

  public ModuleConfig setWorkerPoolSize(Integer workerPoolSize) {
    this.workerPoolSize = workerPoolSize;
    return this;
  }

  public Long getWorkerMaxExecuteTime() {
    return workerMaxExecuteTime;
  }

  public ModuleConfig setWorkerMaxExecuteTime(Long workerMaxExecuteTime) {
    this.workerMaxExecuteTime = workerMaxExecuteTime;
    return this;
  }

  public Integer getIdleTimeOut() {
    return idleTimeOut;
  }

  public ModuleConfig setIdleTimeOut(Integer idleTimeOut) {
    this.idleTimeOut = idleTimeOut;
    return this;
  }

  public Long getSessionExpire() {
    return sessionExpire;
  }

  public ModuleConfig setSessionExpire(Long sessionExpire) {
    this.sessionExpire = sessionExpire;
    return this;
  }

  public String getVerLogin() {
    return verLogin;
  }

  public ModuleConfig setVerLogin(String verLogin) {
    this.verLogin = verLogin;
    return this;
  }

  public String getVerOtp() {
    return verOtp;
  }

  public ModuleConfig setVerOtp(String verOtp) {
    this.verOtp = verOtp;
    return this;
  }

  public String getVerTransfer() {
    return verTransfer;
  }

  public ModuleConfig setVerTransfer(String verTransfer) {
    this.verTransfer = verTransfer;
    return this;
  }
}
