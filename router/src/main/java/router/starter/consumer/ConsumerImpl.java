package router.starter.consumer;

import com.google.inject.Inject;
import io.vertx.core.Vertx;
import io.vertx.core.http.HttpServer;
import io.vertx.core.http.HttpServerOptions;
import io.vertx.ext.web.Router;
import router.starter.common.config.ModuleConfig;

import java.util.logging.Logger;

public class ConsumerImpl implements IConsumer {

  private final Logger LOGGER = Logger.getLogger(ConsumerImpl.class.getName());
  private Vertx vertx;
  private ModuleConfig moduleConfig;
  private HttpServer server;
  private ILoginConsumer loginConsumer;

  @Inject
  ConsumerImpl(Vertx vertx,
               ILoginConsumer loginConsumer,
               ModuleConfig moduleConfig
  ) {
    this.vertx = vertx;
    this.moduleConfig = moduleConfig;
    this.loginConsumer = loginConsumer;
  }

  @Override
  public void start() {
//    if (mqAdapter != null) {
//      LOGGER.info("Start rabbit mq module");
//    }
    if (server != null) {
      LOGGER.info("Start restful gateway router");
      server.listen(event -> {
        if (event.succeeded()) {
          LOGGER.info("Listen on port: " + moduleConfig.getHttpServer().getPort());
        } else {
          LOGGER.info("Listen failed on port: " + moduleConfig.getHttpServer().getPort());
        }
      });
    }
  }

  @Override
  public IConsumer usingRestful() {
    server = vertx.createHttpServer(new HttpServerOptions().setHost(moduleConfig.getHttpServer().getHost()).setPort(moduleConfig.getHttpServer().getPort()).setIdleTimeout(moduleConfig.getIdleTimeOut()));
    Router router = Router.router(vertx);
    server.requestHandler(router);
    loginConsumer.handlerRouter(router);
    return this;
  }

  @Override
  public IConsumer usingRabbitMq() {
    try {
//      mqAdapter.installMQ(moduleConfig.getRabbitmq());
//
//      mqAdapter.useBroadcastQueue(BroadCastQueueKey.ExchangeName.TRANSFER_MONEY_BROADCAST_EXCHANGE_NAME.getValue(),
//        BroadCastActionType.TRANSFER, BroadCastQueueKey.ListQueueBroadCast.transferListQueue);
//      mqAdapter.useBroadcastQueue(BroadCastQueueKey.ExchangeName.REGISTER_EXCHANGE.getValue(),
//        BroadCastActionType.REGISTER, BroadCastQueueKey.ListQueueBroadCast.registerListQueue);
//      mqAdapter.useBroadcastQueue(BroadCastQueueKey.ExchangeName.TRANSFER_MONEY_BROADCAST_EXCHANGE_NAME.getValue(),
//        BroadCastActionType.TERM_DEPOSIT, BroadCastQueueKey.ListQueueBroadCast.transferListQueue);
//      mqAdapter.useBroadcastQueue(BroadCastQueueKey.ExchangeName.TRANSFER_MONEY_BROADCAST_EXCHANGE_NAME.getValue(),
//        BroadCastActionType.WITH_DRAW_FD, BroadCastQueueKey.ListQueueBroadCast.withDrawFdListQueue);
//      mqAdapter.useBroadcastQueue(BroadCastQueueKey.ExchangeName.TRANSFER_MONEY_BROADCAST_EXCHANGE_NAME.getValue(),
//        BroadCastActionType.TRANSFER_GROUP, BroadCastQueueKey.ListQueueBroadCast.transferListQueue);
//      mqAdapter.useBroadcastQueue(BroadCastQueueKey.ExchangeName.TRANSFER_MONEY_BROADCAST_EXCHANGE_NAME.getValue(),
//        BroadCastActionType.PERIODIC_TRANSACTION, BroadCastQueueKey.ListQueueBroadCast.transferListQueue);
//      mqAdapter.useBroadcastQueue(BroadCastQueueKey.ExchangeName.REGISTER_EXCHANGE.getValue(),
//        BroadCastActionType.UPDATE_CUSTOMER_FROM_BANK, BroadCastQueueKey.ListQueueBroadCast.registerListQueue);
//      mqAdapter.useBroadcastQueue(BroadCastQueueKey.ExchangeName.SME_TRANSFER_MONEY_GROUP.getValue(),
//        BroadCastActionType.SME_BULK_TRANSFER, BroadCastQueueKey.ListQueueBroadCast.smeTransferBulkListQueue);
//      mqAdapter.declareTemporaryExchange(BroadCastQueueKey.TemporaryExchange.EXCHANGE_UPDATE_TRANSFER, QueueKeys.Transaction_Queue.UPDATE_INTERNAL_TRANSFER_QUEUE.getValue());
//      mqAdapter.declareTemporaryExchange(BroadCastQueueKey.TemporaryExchange.EXCHANGE_UPDATE_REGISTER, QueueKeys.UserService_Queue.REGISTER_PROMISE_USER.getValue());
//      mqAdapter.declareTemporaryExchange(BroadCastQueueKey.TemporaryExchange.EXCHANGE_UPDATE_TRANSFER_GROUP, QueueKeys.Transaction_Queue.UPDATE_TRANSFER_MONEY_GROUP.getValue());
//      mqAdapter.declareTemporaryExchange(BroadCastQueueKey.TemporaryExchange.EXCHANGE_UPDATE_TRANSFER_SME_BULK, QueueKeys.Transaction_Queue.UPDATE_SME_BULK_TRANSFER.getValue());
//
//      List<IQueue> queueList = new ArrayList<>();
//      queueList.addAll(Arrays.asList(QueueKeys.Authentication_Queue.values()));
//      queueList.addAll(Arrays.asList(QueueKeys.Notification_Queue.values()));
//      queueList.addAll(Arrays.asList(QueueKeys.Socket_Queue.values()));
//      queueList.addAll(Arrays.asList(QueueKeys.UserService_Queue.values()));
//      queueList.addAll(Arrays.asList(QueueKeys.Account_Queue.values()));
//      queueList.addAll(Arrays.asList(QueueKeys.Transaction_Queue.values()));
//      queueList.addAll(Arrays.asList(QueueKeys.Gateway_SimulationBank_Queue.values()));
//      queueList.addAll(Arrays.asList(QueueKeys.CenterService_Queue.values()));
//      queueList.addAll(Arrays.asList(QueueKeys.AdminQueue.values()));
//
//      mqAdapter.declareQueue(queueList);
      return this;
    } catch (Exception e) {
      LOGGER.info("Can't connect to rabbit mq: " + e.getMessage());
      throw new RuntimeException(e);
    }
  }
}
