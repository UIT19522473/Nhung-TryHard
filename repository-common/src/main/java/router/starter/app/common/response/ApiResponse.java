package router.starter.app.common.response;
import java.time.Instant;

public class ApiResponse<T> {

  private boolean success;
  private int code;
  private String message;
  private T data;
  private String traceId;
  private long timestamp;

  public ApiResponse() {
    this.timestamp = Instant.now().toEpochMilli();
  }

  public ApiResponse(boolean success, int code, String message, T data, String traceId) {
    this.success = success;
    this.code = code;
    this.message = message;
    this.data = data;
    this.traceId = traceId;
    this.timestamp = Instant.now().toEpochMilli();
  }

  public static <T> ApiResponse<T> ok(T data, String traceId) {
    return new ApiResponse<>(
      true,
      ErrorCode.SUCCESS.code(),
      ErrorCode.SUCCESS.message(),
      data,
      traceId
    );
  }

  public static <T> ApiResponse<T> ok(String message, T data, String traceId) {
    return new ApiResponse<>(
      true,
      ErrorCode.SUCCESS.code(),
      message,
      data,
      traceId
    );
  }

  public static <T> ApiResponse<T> error(ErrorCode errorCode, String traceId) {
    return new ApiResponse<>(
      false,
      errorCode.code(),
      errorCode.message(),
      null,
      traceId
    );
  }

  public static <T> ApiResponse<T> error(ErrorCode errorCode, String message, String traceId) {
    return new ApiResponse<>(
      false,
      errorCode.code(),
      message,
      null,
      traceId
    );
  }

  public boolean isSuccess() {
    return success;
  }

  public int getCode() {
    return code;
  }

  public String getMessage() {
    return message;
  }

  public T getData() {
    return data;
  }

  public String getTraceId() {
    return traceId;
  }

  public long getTimestamp() {
    return timestamp;
  }
}
