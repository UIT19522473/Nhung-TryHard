package common.start;

import common.config.DbConfig;

public class DbProperties {

    public static DbConfig load(DbConfig config) {

        String host = System.getenv("DB_HOST");
        String port = System.getenv("DB_PORT");
        String database = System.getenv("DB_NAME");
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        if (host != null) {
            config.setHost(host);
        }

        if (port != null) {
            config.setPort(Integer.parseInt(port));
        }

        if (database != null) {
            config.setDatabase(database);
        }

        if (user != null) {
            config.setUser(user);
        }

        if (password != null) {
            config.setPassword(password);
        }

        return config;
    }
}