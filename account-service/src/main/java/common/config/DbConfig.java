package common.config;

public class DbConfig {

    private String host;
    private int port;
    private String database;
    private String user;
    private String password;
    private int maxPoolSize;

    public DbConfig() {
        this.host = "localhost";
        this.port = 5436;
        this.database = "account_db";
        this.user = "admin";
        this.password = "admin123";
        this.maxPoolSize = 10;
    }

    public String getHost() {
        return host;
    }

    public int getPort() {
        return port;
    }

    public String getDatabase() {
        return database;
    }

    public String getUser() {
        return user;
    }

    public String getPassword() {
        return password;
    }

    public int getMaxPoolSize() {
        return maxPoolSize;
    }

    // Optional setters (useful for env override later)
    public DbConfig setHost(String host) {
        if (host != null) this.host = host;
        return this;
    }

    public DbConfig setPort(int port) {
        if (port > 0) this.port = port;
        return this;
    }

    public DbConfig setDatabase(String database) {
        if (database != null) this.database = database;
        return this;
    }

    public DbConfig setUser(String user) {
        if (user != null) this.user = user;
        return this;
    }

    public DbConfig setPassword(String password) {
        if (password != null) this.password = password;
        return this;
    }

    public DbConfig setMaxPoolSize(int maxPoolSize) {
        if (maxPoolSize > 0) this.maxPoolSize = maxPoolSize;
        return this;
    }
}