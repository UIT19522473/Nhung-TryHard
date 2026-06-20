package module;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.inject.*;

import common.config.ModuleConfig;
import common.start.Properties;
import consumer.ConsumerImpl;
import consumer.IConsumer;

public class AccountModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(IConsumer.class).to(ConsumerImpl.class).in(Scopes.SINGLETON);
    }

    @Provides
    @Singleton
    public ModuleConfig moduleConfig() {
        return Properties.loadProperties(new ModuleConfig());
    }

    @Provides
    @Singleton
    public Gson gson() {
        return new GsonBuilder().setPrettyPrinting().create();
    }

    @Provides
    @Singleton
    public io.vertx.core.Vertx vertx() {
        return io.vertx.core.Vertx.vertx();
    }
}