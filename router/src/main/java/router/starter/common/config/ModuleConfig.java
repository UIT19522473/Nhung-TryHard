package router.starter.common.config;

import router.starter.app.start.HttpServerConfig;

public class ModuleConfig {
//  private StaticResourcesConfig staticResources;
  private HttpServerConfig httpServer;
//  private MqConfig rabbitmq;
  private Integer workerPoolSize;
  private Long workerMaxExecuteTime;
  private Integer idleTimeOut;
//  private SecretKeyList secretKeyList;
  private Long sessionExpire;
  private String verLogin;
  private String verOtp;
  private String verTransfer;

  public Integer getIdleTimeOut() {
    return idleTimeOut;
  }

  public ModuleConfig setIdleTimeOut(Integer idleTimeOut) {
    this.idleTimeOut = idleTimeOut;
    return this;
  }

//  public StaticResourcesConfig getStaticResources() {
//    return staticResources;
//  }
//
//  public ModuleConfig setStaticResources(StaticResourcesConfig staticResources) {
//    this.staticResources = staticResources;
//    return this;
//  }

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

  public HttpServerConfig getHttpServer() {
    return httpServer;
  }

  public ModuleConfig setHttpServer(HttpServerConfig httpServer) {
    this.httpServer = httpServer;
    return this;
  }

//  public MqConfig getRabbitmq() {
//    return rabbitmq;
//  }
//
//  public ModuleConfig setRabbitmq(MqConfig rabbitmq) {
//    this.rabbitmq = rabbitmq;
//    return this;
//  }
//
//  public SecretKeyList getSecretKeyList() {
//    return secretKeyList;
//  }
//
//  public ModuleConfig setSecretKeyList(SecretKeyList secretKeyList) {
//    this.secretKeyList = secretKeyList;
//    return this;
//  }

  public Long getSessionExpire() { return sessionExpire; }

  public String getVerLogin() {
    return verLogin;
  }

  public void setVerLogin(String verLogin) {
    this.verLogin = verLogin;
  }

  public String getVerOtp() {
    return verOtp;
  }

  public void setVerOtp(String verOtp) {
    this.verOtp = verOtp;
  }

  public String getVerTransfer() {
    return verTransfer;
  }

  public void setVerTransfer(String verTransfer) {
    this.verTransfer = verTransfer;
  }
}
