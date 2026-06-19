package router.starter.consumer;

public interface IConsumer {
  void start();
  IConsumer usingRestful();
  IConsumer usingRabbitMq();
}
