package router.starter.app.common.response;

public enum ErrorCode {

  SUCCESS(200, "SUCCESS"),

  BAD_REQUEST(400, "BAD_REQUEST"),
  UNAUTHORIZED(401, "UNAUTHORIZED"),
  FORBIDDEN(403, "FORBIDDEN"),
  NOT_FOUND(404, "NOT_FOUND"),

  INTERNAL_ERROR(500, "INTERNAL_ERROR"),

  RABBITMQ_ERROR(6001, "RABBITMQ_ERROR"),
  VALIDATION_ERROR(6002, "VALIDATION_ERROR");

  private final int code;
  private final String message;

  ErrorCode(int code, String message) {
    this.code = code;
    this.message = message;
  }

  public int code() {
    return code;
  }

  public String message() {
    return message;
  }
}
