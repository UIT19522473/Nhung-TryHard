package router.starter.app.common.utils;


import java.util.UUID;

public class Id {

  public static String generate() {
    return UUID.randomUUID().toString();
  }
}
