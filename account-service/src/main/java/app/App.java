package app;

import com.google.inject.Guice;
import com.google.inject.Injector;
import consumer.IConsumer;
import module.AccountModule;

import java.util.logging.Logger;

public class App {

    private static final Logger logger = Logger.getLogger(App.class.getName());

    public static void main(String[] args) {

        try {
            logger.info("Account-service starting...");

            Injector injector = Guice.createInjector(new AccountModule());
            injector.getInstance(io.vertx.sqlclient.Pool.class);
            IConsumer consumer = injector.getInstance(IConsumer.class);
            consumer.start();

            logger.info("Account-service started successfully");
        } catch (Exception e) {
            logger.severe("Failed to start account-service: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
}