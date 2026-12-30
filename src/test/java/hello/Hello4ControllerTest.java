package hello;

import org.junit.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.hamcrest.Matchers.equalTo;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

public class Hello4ControllerTest {

  private final MockMvc mockMvc = MockMvcBuilders.standaloneSetup(new Hello4Controller()).build();

  @Test
  public void getHello4() throws Exception {
    mockMvc.perform(get("/hello4"))
      .andExpect(status().isOk())
      .andExpect(content().string(equalTo("Hello4 from Copilot Agent")));
  }
}
