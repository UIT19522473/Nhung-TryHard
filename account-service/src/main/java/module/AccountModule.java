package module;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.inject.*;
import common.config.DbConfig;
import common.config.ModuleConfig;
import common.start.DbProperties;
import common.start.Properties;
import consumer.ConsumerImpl;
import consumer.IConsumer;
import db.DbClient;
import io.vertx.core.Vertx;
import io.vertx.rabbitmq.RabbitMQClient;
import io.vertx.rabbitmq.RabbitMQOptions;
import io.vertx.sqlclient.Pool;
import service.AccountServiceImpl;
import service.IAccountService;

public class AccountModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(IConsumer.class).to(ConsumerImpl.class).in(Scopes.SINGLETON);
        bind(IAccountService.class).to(AccountServiceImpl.class).in(Scopes.SINGLETON);
    }

    @Provides
    @Singleton
    public ModuleConfig moduleConfig() {
        return Properties.loadProperties(new ModuleConfig());
    }

    @Provides
    @Singleton
    public DbConfig dbConfig() {
        return DbProperties.load(new DbConfig());
    }

    @Provides
    @Singleton
    public Gson gson() {
        return new GsonBuilder().setPrettyPrinting().create();
    }

    @Provides
    @Singleton
    public Vertx vertx() {
        return Vertx.vertx();
    }

    @Provides
    @Singleton
    public RabbitMQClient rabbitMQClient(Vertx vertx, ModuleConfig config) {
        RabbitMQOptions options = new RabbitMQOptions()
                .setHost(config.getHost())
                .setPort(config.getPort())
                .setUser(config.getUser())
                .setPassword(config.getPass())
                .setVirtualHost(config.getVirtualHost());

        RabbitMQClient client = RabbitMQClient.create(vertx, options);

        client.start(res -> {
            if (!res.succeeded()) {
                throw new RuntimeException("RabbitMQ connect failed: " + res.cause().getMessage());
            }
        });

        return client;
    }

    @Provides
    @Singleton
    public Pool dbPool(
            Vertx vertx,
            DbConfig dbConfig
    ) {
        return DbClient.create(vertx, dbConfig);
    }
}