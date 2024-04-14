import autum.com.users.UsersApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = UsersApplication.class)
@AutoConfigureMockMvc
public class IntegrationTest extends Base {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void findCity() throws Exception {
        var result = mockMvc.perform(get("/api/v1/city/London"))
                .andExpect(status().isOk())
                .andReturn();
        var content = result.getResponse().getContentAsString();
        assertEquals("[]", content);
    }
}