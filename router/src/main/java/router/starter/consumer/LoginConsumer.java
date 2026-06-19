package router.starter.consumer;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.inject.Inject;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.RoutingContext;
import org.slf4j.Logger;
import router.starter.app.dto.HeadersRequest;
import router.starter.common.config.ModuleConfig;

public class LoginConsumer implements ILoginConsumer {
  private final Logger LOGGER = org.slf4j.LoggerFactory.getLogger(LoginConsumer.class);

  private JsonParser parser;
  //  private IMqAdapter mqAdapter;
//  private IConverter converter;
//  private IValidationTool validationTool;
  private Gson gson;
  //  private IValidationLayer validationLayer;
  private ModuleConfig moduleConfig;

  @Inject
  LoginConsumer(Gson gson,
                JsonParser parser,
//                IMqAdapter mqAdapter,
//                IValidationTool validationTool,
//                IConverter converter,
                ModuleConfig moduleConfig
//                IValidationLayer validationLayer
  ) {
    this.gson = gson;
    this.parser = parser;
//    this.mqAdapter = mqAdapter;
//    this.validationTool = validationTool;
//    this.converter = converter;
//    this.validationLayer = validationLayer;
    this.moduleConfig = moduleConfig;
  }

  @Override
  public void handlerRouter(Router router) {
    //User
//    router.post(ConfigsAPI.getAuthLoginApi()).handler(this::handlerLogin);
    router.post("/v1/hello-world").handler(this::handlerLogin);
  }


  public void handlerLogin(RoutingContext event) {
    event.request().bodyHandler(buffer -> {
      try {
        //Response to client
        event.response()
          .putHeader("Content-Type", "application/json").setStatusCode(200)
          .setStatusMessage("hello world")
          .end("oke");
      } catch (Exception e) {
        LOGGER.error("Unknown error {}", e.getMessage());
        event.response()
          .putHeader("Content-Type", "application/json").setStatusCode(500)
          .setStatusMessage("Internal Server Error")
          .end();
      }
    });
  }
}
