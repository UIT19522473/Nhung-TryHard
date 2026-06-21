package router.starter.common.dto;


public class CreateAccountRequest {

  private String name;
  private String email;

  public CreateAccountRequest() {
  }

  public String getName() {
    return name;
  }

  public String getEmail() {
    return email;
  }

  public void setName(String name) {
    this.name = name;
  }

  public void setEmail(String email) {
    this.email = email;
  }
}
