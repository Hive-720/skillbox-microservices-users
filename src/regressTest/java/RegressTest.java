import autum.com.users.UsersApplication;
import autum.com.users.api.error.ErrorCode;
import autum.com.users.api.model.response.ErrorResponse;
import autum.com.users.api.model.request.CreateUserRequest;
import autum.com.users.api.model.request.UpdateUserRequest;
import autum.com.users.api.model.response.PublicUserResponse;
import autum.com.users.api.model.response.UserShortListResponse;
import autum.com.users.api.model.response.UserResponse;
import org.json.JSONException;
import org.json.JSONObject;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;
import org.springframework.util.LinkedMultiValueMap;


import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(classes = UsersApplication.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class RegressTest extends Base {

    @Autowired
    private TestRestTemplate client;
    @LocalServerPort
    private int port;


    //TODO рассмотреть варианты разделения

    /**
     * Создание 2х пользователей
     * Поиск по имени
     * Получение по uuid
     * Подписка одного на другого
     * Проверка подписчиков
     * Проверка подписок
     * Отписка
     * Обновление пользователя
     * Удаление всех пользователей
     */
    @Test
    public void userApiScriptTest() {
        var usernameOne = "xan";
        var usernameTwo = "autum";
        var headersOne = getHeadersWithAccessTokenAndJson(usernameOne);
        var headersTwo = getHeadersWithAccessTokenAndJson(usernameTwo);

        var baseUrl = "https://localhost:" + port + "/api/v1";
        var usersUrl = baseUrl + "/users/";
        //-----------------------------------CREATE-USERS---------------------------------------------------------------
        var urlUsersCreate = usersUrl + "yourself/create";

        var createUserOne = new CreateUserRequest();
        createUserOne.setFirstName("Xan");
        createUserOne.setLastName("Moren-Moon");
        createUserOne.setMiddleName("None");
        createUserOne.setMsisdn("79093245647");
        createUserOne.setSex("MALE");
        createUserOne.setBirthdayAt(System.currentTimeMillis() - 1577880000000L);

        var createOneUserRequest = new HttpEntity<>(createUserOne, headersOne);
        var createOneResponse = client.postForEntity(urlUsersCreate, createOneUserRequest, Void.class);
        assertEquals(HttpStatus.OK, createOneResponse.getStatusCode());

        var createUserTwoRequest = new CreateUserRequest();
        createUserTwoRequest.setFirstName("Autum");
        createUserTwoRequest.setLastName("Moren");
        createUserTwoRequest.setMiddleName("None");
        createUserTwoRequest.setMsisdn("79097465423");
        createUserTwoRequest.setSex("MALE");
        createUserTwoRequest.setBirthdayAt(System.currentTimeMillis() - 1577880000000L);

        var createTwoUserRequest = new HttpEntity<>(createUserTwoRequest, headersTwo);
        var createTwoResponse = client.postForEntity(urlUsersCreate, createTwoUserRequest, Void.class);
        assertEquals(HttpStatus.OK, createTwoResponse.getStatusCode());
        //-------------------------------------SEARCH-BY-NAME-----------------------------------------------------------;
        var urlUsersSearch = usersUrl + "search?name=" + "moren";
        var searchUserResponse = client.getForEntity(urlUsersSearch, UserShortListResponse.class);

        assertEquals(HttpStatus.OK, searchUserResponse.getStatusCode());

        var searchBodyResponse = searchUserResponse.getBody();

        assertNotNull(searchBodyResponse);
        assertEquals(2, searchBodyResponse.getTotalCount());
        assertEquals(2, searchBodyResponse.getUsers().size());

        var foundUserOne = searchBodyResponse.getUsers().get(0);
        var foundUserTwo = searchBodyResponse.getUsers().get(1);

        assertEquals("Xan", foundUserOne.getFirstName());
        assertEquals("Moren-Moon", foundUserOne.getLastName());
        //TODO проверка user 2?
        assertNull(foundUserOne.getAvatarUrl());
        assertNotNull(foundUserOne.getUuid());
        //--------------------------------------GET-BY-UUID------------------------------------------------------
        var userUuidOne = foundUserOne.getUuid();
        var userUuidTwo = foundUserTwo.getUuid();
        var getUserUrlOne = usersUrl + userUuidOne;
        var getUserUrlTwo = usersUrl + userUuidTwo;

        var userOneResponse = client.getForEntity(getUserUrlOne, PublicUserResponse.class);
        assertEquals(HttpStatus.OK, userOneResponse.getStatusCode());
        //TODO проверить поля
        var userTwoResponse = client.getForEntity(getUserUrlTwo, PublicUserResponse.class);
        assertEquals(HttpStatus.OK, userTwoResponse.getStatusCode());
        //----------------------------------SUBSCRIBE-ONE-TO-TWO--------------------------------------------------------
        var subscribeUrl = usersUrl + userUuidTwo + "/subscribe";
        var subscribeToTwoRequest = new HttpEntity<>(null, headersOne);
        var subscribeResponse = client.postForEntity(subscribeUrl, subscribeToTwoRequest, Void.class);
        assertEquals(HttpStatus.OK, subscribeResponse.getStatusCode());
        //----------------------------------------CHECK-ONE-SUBSCRIPTION------------------------------------------------
        var getListSubscriptionsUrl = usersUrl + userUuidOne + "/subscription/list";
        var subscriptionsResponse = client.getForEntity(getListSubscriptionsUrl, UserShortListResponse.class);

        assertEquals(HttpStatus.OK, subscriptionsResponse.getStatusCode());
        assertNotNull(subscriptionsResponse.getBody());
        assertEquals(1, subscriptionsResponse.getBody().getUsers().size());
        assertEquals(1, subscriptionsResponse.getBody().getTotalCount());

        var subscription = subscriptionsResponse.getBody().getUsers().get(0);

        assertEquals(userUuidTwo, subscription.getUuid());
        assertEquals("Autum", subscription.getFirstName());
        assertEquals("Moren", subscription.getLastName());
        assertNull(subscription.getAvatarUrl());
        //-------------------------------------UNSUBSCRIBE-ONE-FROM-TWO-------------------------------------------------
        var unsubscribeUrl = usersUrl + userUuidTwo + "/unsubscribe";
        var unsubscribeFromTwoRequest = new HttpEntity<>(null, headersOne);
        var unsubscribeResponse = client.postForEntity(unsubscribeUrl, unsubscribeFromTwoRequest, Void.class);
        assertEquals(HttpStatus.OK, unsubscribeResponse.getStatusCode());
        //-------------------------------------CHECK-UNSUBSCRIBE-ONE-FROM-TWO-------------------------------------------
        var subscriptionsAfterUnsubscrResponse = client.getForEntity(getListSubscriptionsUrl, UserShortListResponse.class);
        assertEquals(HttpStatus.OK, subscriptionsAfterUnsubscrResponse.getStatusCode());
        assertNotNull(subscriptionsAfterUnsubscrResponse.getBody());
        assertEquals(0, subscriptionsAfterUnsubscrResponse.getBody().getUsers().size());
        assertEquals(0, subscriptionsAfterUnsubscrResponse.getBody().getTotalCount());
        //-----------------------------------------USER-TWO-UPDATE----------------------------------------------------------
        var updateUserUrl = usersUrl + "yourself/update";
        var updateUserTwo = new UpdateUserRequest();
        updateUserTwo.setAbout("WTF");
        var updateUserTwoRequest = new HttpEntity<>(updateUserTwo, headersTwo);
        var updateUserResponse = client.postForEntity(updateUserUrl, updateUserTwoRequest, Void.class);
        assertEquals(HttpStatus.OK, updateUserResponse.getStatusCode());
        //-----------------------------------------CHECK-UPDATE-TWO-----------------------------------------------------
        var userOneUpdatedResponse = client.getForEntity(getUserUrlTwo, UserResponse.class);
        assertEquals(HttpStatus.OK, userOneUpdatedResponse.getStatusCode());
        var updatedBody = userOneUpdatedResponse.getBody();
        assertNotNull(updatedBody);
        assertEquals("WTF", updatedBody.getAbout());
        //-----------------------------------------DELETE-USERS---------------------------------------------------------
        var deleteUrl = baseUrl + "/users/yourself";
        var deleteUserOneRequest = new HttpEntity<>(null, headersOne);
        var deleteUserOneResponse = client.exchange(deleteUrl, HttpMethod.DELETE, deleteUserOneRequest, Void.class);
        assertEquals(HttpStatus.OK, deleteUserOneResponse.getStatusCode());

        var deleteUserTwoRequest = new HttpEntity<>(null, headersTwo);
        var deleteUserTwoResponse = client.exchange(deleteUrl, HttpMethod.DELETE, deleteUserTwoRequest, Void.class);
        assertEquals(HttpStatus.OK, deleteUserTwoResponse.getStatusCode());
        //-----------------------------------------CHECK-DELETED--------------------------------------------------------
        var userOneDeletedResponse = client.getForEntity(getUserUrlOne, ErrorResponse.class);
        assertEquals(HttpStatus.BAD_REQUEST, userOneDeletedResponse.getStatusCode());
        var deletedOneBody = userOneDeletedResponse.getBody();
        assertNotNull(deletedOneBody);
        assertEquals(ErrorCode.USER_DEACTIVATED, deletedOneBody.getErrorCode());

        var userTwoDeletedResponse = client.getForEntity(getUserUrlTwo, UserResponse.class);
        assertEquals(HttpStatus.BAD_REQUEST, userTwoDeletedResponse.getStatusCode());
        var deletedTwoBody = userOneDeletedResponse.getBody();
        assertNotNull(deletedTwoBody);
        assertEquals(ErrorCode.USER_DEACTIVATED, deletedTwoBody.getErrorCode());
    }

    private HttpHeaders getHeadersWithAccessTokenAndJson(String username) {
        var accessToken = getAccessToken(username);
        var headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Bearer " + accessToken);
        return headers;
    }

    private String getAccessToken(String username) {
        var headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        var map = new LinkedMultiValueMap<>();
        map.add("username", username);
        map.add("password", "123");
        map.add("grant_type", "password");
        map.add("client_id", "social-network-client");

        var request = new HttpEntity<>(map, headers);
        var host = getKeycloakHost();

        var response = client.postForEntity(host + "/realms/social-network-app/protocol/openid-connect/token", request, String.class);

        if (response.getStatusCode() == HttpStatus.OK) {
            try {
                var jsonObject = new JSONObject(response.getBody());
                return jsonObject.getString("access_token");
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        } else {
            throw new RuntimeException("Failed to get access token. Status code: " + response.getStatusCodeValue());
        }
    }
}