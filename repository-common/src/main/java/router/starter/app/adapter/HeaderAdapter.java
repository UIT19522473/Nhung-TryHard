package router.starter.app.adapter;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import router.starter.app.dto.HeadersRequest;

import java.lang.reflect.Type;

public class HeaderAdapter implements JsonSerializer<HeadersRequest> {

  @Override
  public JsonElement serialize(HeadersRequest src, Type type, JsonSerializationContext jsonSerializationContext) {
    JsonObject obj = new JsonObject();
    obj.addProperty("deviceID", src.getDeviceID());
    obj.addProperty("deviceInfo", src.getDeviceInfo());
    obj.addProperty("session", src.getSession());
    obj.addProperty("token",src.getToken());
    obj.addProperty("appVersion", src.getAppVersion());
    obj.addProperty("newSession", src.getNewSession());
    obj.addProperty("refToken", src.getRefToken());
    obj.addProperty("collationId", src.getCollationId());
    obj.addProperty("deviceIPAddress", src.getDeviceIPAddress());
    obj.addProperty("browserId", src.getBrowserId());
    return obj;
  }
}
