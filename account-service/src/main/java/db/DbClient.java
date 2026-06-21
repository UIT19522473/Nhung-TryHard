package db;

import common.config.DbConfig;
import io.vertx.core.Vertx;
import io.vertx.pgclient.PgConnectOptions;
import io.vertx.sqlclient.*;

public class DbClient {

    public static Pool create(Vertx vertx, DbConfig config) {

        PgConnectOptions connectOptions = new PgConnectOptions()
                .setHost(config.getHost())
                .setPort(config.getPort())
                .setDatabase(config.getDatabase())
                .setUser(config.getUser())
                .setPassword(config.getPassword());

        PoolOptions poolOptions = new PoolOptions()
                .setMaxSize(config.getMaxPoolSize());

        Pool pool = Pool.pool(
                vertx,
                connectOptions,
                poolOptions
        );

        pool.query("SELECT 1")
                .execute(ar -> {
                    if (ar.succeeded()) {
                        System.out.println("PostgreSQL connected");
                    } else {
                        System.err.println(
                                "PostgreSQL connection failed: "
                                        + ar.cause().getMessage()
                        );
                    }
                });

        return pool;
    }
}