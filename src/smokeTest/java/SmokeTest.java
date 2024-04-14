import autum.com.users.UsersApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(classes = UsersApplication.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class SmokeTest extends Base {

    @Autowired
    private TestRestTemplate rest;
    @LocalServerPort
    private int port;

    @Test
    public void checkAvailabilityServiceAndPostgres() {
        var uuid = "VFTURE1234VCD453IUUR675USFF439FG";
        var url = "https://localhost:" + port + "/api/v1/users/" + uuid;
        var response = rest.getForEntity(url, String.class);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }
}