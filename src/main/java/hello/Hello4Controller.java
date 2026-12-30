package hello;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello4Controller {

  @GetMapping("/hello4")
  public String myHandler() {
    return "Hello4 from Copilot Agent";
  }

}
