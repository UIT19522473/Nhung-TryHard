package common.config;

public class ModuleConfig {

    private String host;
    private int port;
    private String user;
    private String pass;
    private String virtualHost;
    private boolean automaticRecovery;
    private int connectionTimeout;
    private int handshakeTimeout;

    private Integer workerPoolSize;
    private Long workerMaxExecuteTime;
    private Integer idleTimeOut;

    public ModuleConfig() {
        this.host = "localhost";
        this.port = 5672;
        this.user = "admin";
        this.pass = "admin123";
        this.virtualHost = "/";

        this.automaticRecovery = true;
        this.connectionTimeout = 30000;
        this.handshakeTimeout = 10000;

        this.workerPoolSize = 10;
        this.workerMaxExecuteTime = 20000L;
        this.idleTimeOut = 30;
    }

    private String getEnv(String key, String def) {
        String val = System.getenv(key);
        return (val == null || val.trim().isEmpty()) ? def : val.trim();
    }

    public String getHost() { return host; }
    public int getPort() { return port; }
    public String getUser() { return user; }
    public String getPass() { return pass; }
    public String getVirtualHost() { return virtualHost; }
    public boolean isAutomaticRecovery() { return automaticRecovery; }
    public int getConnectionTimeout() { return connectionTimeout; }
    public int getHandshakeTimeout() { return handshakeTimeout; }

    public Integer getWorkerPoolSize() { return workerPoolSize; }
    public Long getWorkerMaxExecuteTime() { return workerMaxExecuteTime; }
    public Integer getIdleTimeOut() { return idleTimeOut; }

    public ModuleConfig setHost(String host) { if (host != null) this.host = host; return this; }
    public ModuleConfig setPort(int port) { if (port > 0) this.port = port; return this; }
    public ModuleConfig setUser(String user) { if (user != null) this.user = user; return this; }
    public ModuleConfig setPass(String pass) { if (pass != null) this.pass = pass; return this; }
}