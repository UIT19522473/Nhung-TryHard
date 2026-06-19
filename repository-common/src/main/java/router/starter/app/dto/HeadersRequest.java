package router.starter.app.dto;

import com.google.gson.annotations.SerializedName;
import router.starter.app.annotation.NotNullAndEmpty;

public class HeadersRequest {
  @SerializedName("session-token")
  private String session;
  @SerializedName("device-info")
  private String deviceInfo;
  @SerializedName("device-id")
  private String deviceID;
  @NotNullAndEmpty
  @SerializedName("token")
  private String token;
  @SerializedName("app-version")
  private String appVersion;
  @SerializedName("new-session-token")
  private String newSession;
  @SerializedName("ref-token")
  private String refToken;
  @SerializedName("checking")
  private String collationId;
  @SerializedName("X-Real-IP")
  private String deviceIPAddress;
  @SerializedName("browserId")
  private String browserId;


  public String getSession() {
    return session;
  }

  public HeadersRequest setSession(String session) {
    this.session = session;
    return this;
  }

  public String getDeviceInfo() {
    return deviceInfo;
  }

  public HeadersRequest setDeviceInfo(String deviceInfo) {
    this.deviceInfo = deviceInfo;
    return this;
  }

  public String getDeviceID() {
    return deviceID;
  }

  public HeadersRequest setDeviceID(String deviceID) {
    this.deviceID = deviceID;
    return this;
  }

  public String getToken() {
    return token;
  }

  public HeadersRequest setToken(String token) {
    this.token = token;
    return this;
  }

  public String getAppVersion() {
    return appVersion;
  }

  public HeadersRequest setAppVersion(String appVersion) {
    this.appVersion = appVersion;
    return this;
  }

  public String getNewSession() {
    return newSession;
  }

  public void setNewSession(String newSession) {
    this.newSession = newSession;
  }

  public String getRefToken() {
    return refToken;
  }

  public void setRefToken(String refToken) {
    this.refToken = refToken;
  }

  public String getCollationId() {
    return collationId;
  }

  public void setCollationId(String collationId) {
    this.collationId = collationId;
  }


  public String getDeviceIPAddress() {
    return deviceIPAddress;
  }

  public HeadersRequest setDeviceIPAddress(String deviceIPAddress) {
    this.deviceIPAddress = deviceIPAddress;
    return this;
  }

  public String getBrowserId() {
    return browserId;
  }

  public HeadersRequest setBrowserId(String browserId) {
    this.browserId = browserId;
    return this;
  }
}
