package router.starter.consumer;

public class Event<T> {

  private String event;
  private String status;
  private String traceId;
  private T data;

  public Event() {
  }

  public Event(String event, String status, String traceId, T data) {
    this.event = event;
    this.status = status;
    this.traceId = traceId;
    this.data = data;
  }

  public String getEvent() {
    return event;
  }

  public String getStatus() {
    return status;
  }

  public String getTraceId() {
    return traceId;
  }

  public T getData() {
    return data;
  }

  public void setEvent(String event) {
    this.event = event;
  }

  public void setStatus(String status) {
    this.status = status;
  }

  public void setTraceId(String traceId) {
    this.traceId = traceId;
  }

  public void setData(T data) {
    this.data = data;
  }
}
