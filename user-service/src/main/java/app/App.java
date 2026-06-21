package app;

import com.google.inject.Guice;
import com.google.inject.Injector;
import consumer.IConsumer;
import module.UserModule;

import java.util.logging.Logger;

public class App {

    private static final Logger logger = Logger.getLogger(App.class.getName());

    public static void main(String[] args) {

        try {
            logger.info("User-service starting...");

            Injector injector = Guice.createInjector(new UserModule());
            IConsumer consumer = injector.getInstance(IConsumer.class);
            consumer.start();

            logger.info("User-service started successfully");
        } catch (Exception e) {
            logger.severe("Failed to start user-service: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
}