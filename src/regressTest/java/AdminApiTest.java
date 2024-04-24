import autum.com.users.UsersApplication;
import autum.com.users.api.model.request.CreateUserByAdminRequest;
import autum.com.users.api.model.response.UserResponse;
import autum.com.users.properties.FileStorageProperties;
import com.amazonaws.services.s3.AmazonS3;
import config.AdminPostgresConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;
import org.springframework.test.context.ContextConfiguration;


import javax.annotation.PostConstruct;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;


@SpringBootTest(classes = UsersApplication.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ContextConfiguration(classes = AdminPostgresConfig.class)
public class AdminApiTest extends Base {

    @LocalServerPort
    private int port;

    private String base_url;
    private HttpHeaders headersWithToken;

    @Autowired
    private TestRestTemplate client;
    @Autowired
    private AmazonS3 storage;
    @Autowired
    private FileStorageProperties storageProperties;


    @PostConstruct
    public void init() {
        if (!storage.doesBucketExistV2(storageProperties.getBucket())) {
            storage.createBucket(storageProperties.getBucket());
        }
        headersWithToken = getHeadersWithAccessTokenAndJson();
        base_url = TRANSFER_PROTOCOL + "://localhost:" + port + "/api/v1/admin/users";
    }

    @Test
    public void createUser() {
        var url = base_url + "/create";
        var requestBody = new CreateUserByAdminRequest();
        requestBody.setLogin("romb");
        requestBody.setEmail("romb@gmail.com");
        requestBody.setFirstName("Romb");
        requestBody.setLastName("Twin");
        requestBody.setMiddleName("Twin");
        requestBody.setMsisdn("79094567865");
        requestBody.setBirthdayAt(System.currentTimeMillis());
        requestBody.setSex("MALE");
        var request = new HttpEntity<>(requestBody, headersWithToken);
        var response = client.postForEntity(url, request, Void.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        //TODO проверка в базе
    }

    @Test
    public void getUser() {
        var userUUid = "R3345EER34IJREI23423JERI234EF5VB";
        var url = base_url + "/" + userUUid;
        var httpEntity = new HttpEntity<>(null, headersWithToken);
        var response = client.exchange(url, HttpMethod.GET, httpEntity, UserResponse.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        var body = response.getBody();
        assertNotNull(body);
        //TODO проверить поля
    }

    @Test
    public void deleteUser() {
        var userUUid = "11345EER34IJREI23423JERI234EF5VB";
        var url = base_url + "/" + userUUid;
        var httpEntity = new HttpEntity<>(null, headersWithToken);
        var response = client.exchange(url, HttpMethod.DELETE, httpEntity, Void.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        //TODO проверка в базе
    }

    @Test
    public void deleteAvatar() {
        var userUUid = "22345EER34IJREI23423JERI234EF5VB";
        var url = base_url + "/" + userUUid + "/avatar";
        var httpEntity = new HttpEntity<>(null, headersWithToken);
        var response = client.exchange(url, HttpMethod.DELETE, httpEntity, Void.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        //TODO проверка в базе
    }

    private HttpHeaders getHeadersWithAccessTokenAndJson() {
        var accessToken = getAccessToken("admin", client);
        var headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + accessToken);
        return headers;
    }
}