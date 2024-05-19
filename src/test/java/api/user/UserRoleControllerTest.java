package api.user;

import autum.com.users.api.controller.user.UserRoleController;
import autum.com.users.api.model.request.CreateUserRequest;
import autum.com.users.api.model.request.UpdateUserRequest;
import autum.com.users.api.model.response.UserResponse;
import autum.com.users.business.city.dto.CityDto;
import autum.com.users.business.user.UserService;
import autum.com.users.business.user.dto.CreateUserDto;
import autum.com.users.business.user.dto.UpdateUserDto;
import autum.com.users.business.user.dto.UserDto;
import autum.com.users.infrastructure.mapstruct.Mapper;
import autum.com.users.utils.DateUtil;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.multipart.MultipartFile;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.doNothing;


public class UserRoleControllerTest {

    @Test
    public void create() {
        var login = "xan";
        var email = "email@gmail.com";

        var userService = Mockito.mock(UserService.class);
        var mapper = Mockito.mock(Mapper.class);

        var time = System.currentTimeMillis();

        var userController = new UserRoleController(userService, mapper);

        var request = new CreateUserRequest();
        request.setFirstName("Olgerd");
        request.setLastName("Ryan");
        request.setMiddleName("Oly");
        request.setMsisdn("375334560978");
        request.setSex("MALE");
        request.setBirthdayAt(time);

        var userDto = new CreateUserDto();
        userDto.setFirstName(request.getFirstName());
        userDto.setLastName(request.getLastName());
        userDto.setMiddleName(request.getMiddleName());
        userDto.setMsisdn(request.getMsisdn());
        userDto.setEmail(email);
        userDto.setLogin(login);
        userDto.setSex(UserDto.Sex.valueOf(request.getSex()));
        userDto.setBirthdayAt(DateUtil.getLocalDateTimeUTC(request.getBirthdayAt()));

        Mockito.when(mapper.map(request, CreateUserDto.class))
                .thenReturn(userDto);

        doNothing().when(userService)
                .createUser(userDto);

        userController.create(request, getToken());

        Mockito.verify(userService, Mockito.times(1))
                .createUser(userDto);
        Mockito.verify(mapper, Mockito.times(1))
                .map(request, CreateUserDto.class);
    }

    @Test
    public void get() {
        var login = "xan";

        var time = LocalDateTime.now();

        var userService = Mockito.mock(UserService.class);
        var mapper = Mockito.mock(Mapper.class);

        var city = new CityDto();
        city.setName("London");
        city.setCountry("UK");
        city.setUuid("FOTPREWQERTY78965FVCDRT89GHYTU09");
        city.setRegion("Greater London");
        city.setId(1L);

        var skill = UserDto.SkillDto.builder()
                .id(1L)
                .uuid("TYIREOTRYF45678VBFGT657FGTRIOE45")
                .name("java")
                .level(9)
                .build();

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid("FGTIRETOPTUIRE5678VBFD456FGTR984");
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ryan");
        userDto.setMiddleName("Oly");
        userDto.setMsisdn("375295567700");
        userDto.setEmail("email@gmail.com");
        userDto.setLogin(login);
        userDto.setCity(city);
        userDto.setSkills(List.of(skill));
        userDto.setAvatarName("https://android-obzor.com/man-silhouette.jpg");
        userDto.setAbout("wtf");
        userDto.setCreatedAt(time);
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.ACTIVE);
        userDto.setBirthdayAt(time);
        userDto.setSubscriptions(100L);
        userDto.setSubscribers(99L);

        Mockito.when(userService.getUserWithCountByLogin(login))
                .thenReturn(userDto);

        var cityResponse = new UserResponse.City();
        cityResponse.setName(city.getName());
        cityResponse.setCountry(city.getCountry());
        cityResponse.setUuid(city.getUuid());
        cityResponse.setRegion(city.getRegion());

        var skillsResponse = new UserResponse.Skill();
        skillsResponse.setUuid(skill.getUuid());
        skillsResponse.setName(skill.getName());
        skillsResponse.setLevel(skill.getLevel());

        var userResponse = new UserResponse();
        userResponse.setUuid(userDto.getUuid());
        userResponse.setFirstName(userDto.getFirstName());
        userResponse.setLastName(userDto.getLastName());
        userResponse.setMiddleName(userDto.getMiddleName());
        userResponse.setMsisdn(userDto.getMsisdn());
        userResponse.setEmail(userDto.getEmail());
        userResponse.setLogin(login);
        userResponse.setCity(cityResponse);
        userResponse.setSkills(List.of(skillsResponse));
        userResponse.setAvatarUrl(userDto.getAvatarName());
        userResponse.setAbout(userDto.getAbout());
        userResponse.setCreatedAt(DateUtil.getMillisFromLocalDateTime(userDto.getBirthdayAt()));
        userResponse.setStatus(userDto.getStatus().name());
        userResponse.setSex(userDto.getSex().name());
        userResponse.setBirthdayAt(DateUtil.getMillisFromLocalDateTime(userDto.getBirthdayAt()));
        userResponse.setSubscriptions(userDto.getSubscriptions());
        userResponse.setSubscribers(userDto.getSubscribers());

        Mockito.when(mapper.map(userDto, UserResponse.class))
                .thenReturn(userResponse);

        var userController = new UserRoleController(userService, mapper);
        var result = userController.get(getToken());
        assertEquals(userResponse, result);

        Mockito.verify(userService, Mockito.times(1))
                .getUserWithCountByLogin(login);
        Mockito.verify(mapper, Mockito.times(1))
                .map(userDto, UserResponse.class);
    }

    @Test
    public void update() {
        var login = "xan";

        var time = System.currentTimeMillis();

        var userService = Mockito.mock(UserService.class);
        var mapper = Mockito.mock(Mapper.class);

        var request = new UpdateUserRequest();
        request.setFirstName("Onyx");
        request.setLastName("Lin");
        request.setMiddleName("Yu");
        request.setAbout("wtf");
        request.setSex("MALE");
        request.setBirthdayAt(time);

        var requestDto = new UpdateUserDto();
        requestDto.setFirstName(request.getFirstName());
        requestDto.setLastName(request.getLastName());
        requestDto.setMiddleName(request.getMiddleName());
        requestDto.setAbout(request.getAbout());
        requestDto.setSex(UserDto.Sex.valueOf(request.getSex()));
        requestDto.setBirthdayAt(DateUtil.getLocalDateTimeUTC(request.getBirthdayAt()));

        Mockito.when(mapper.map(request, UpdateUserDto.class))
                .thenReturn(requestDto);

        doNothing().when(userService)
                .updateUserByLogin(requestDto, login);

        var userController = new UserRoleController(userService, mapper);
        userController.update(request, getToken());

        Mockito.verify(userService, Mockito.times(1))
                .updateUserByLogin(requestDto, login);
        Mockito.verify(mapper, Mockito.times(1))
                .map(request, UpdateUserDto.class);
    }

    @Test
    public void delete() {
        var login = "xan";

        var userService = Mockito.mock(UserService.class);

        var userController = new UserRoleController(userService, null);
        userController.delete(getToken());

        Mockito.verify(userService, Mockito.times(1))
                .deleteUserByLogin(login);
    }

    @Test
    public void subscribe() {
        var login = "xan";
        var dstUuid = "111UIRERTOPVCXSDE89076ZXDERW54F9";

        var userService = Mockito.mock(UserService.class);

        doNothing().when(userService)
                .subscribe(login, dstUuid);

        var subscribeController = new UserRoleController(userService, null);

        subscribeController.subscribe(dstUuid, getToken());

        Mockito.verify(userService, Mockito.times(1))
                .subscribe(login, dstUuid);
    }

    @Test
    public void unsubscribe() {
        var login = "xan";
        var dstUuid = "111UIRERTOPVCXSDE89076ZXDERW54F9";

        var userService = Mockito.mock(UserService.class);

        doNothing().when(userService)
                .unsubscribe(login, dstUuid);

        var subscribeController = new UserRoleController(userService, null);

        subscribeController.unsubscribe(dstUuid, getToken());

        Mockito.verify(userService, Mockito.times(1))
                .unsubscribe(login, dstUuid);
    }

    @Test
    public void addAvatar() {
        var login = "xan";
        var image = new MockMultipartFile("images", "image1.jpg", "image/jpg", "dummy image1".getBytes());

        var userService = Mockito.mock(UserService.class);
        var mapper = Mockito.mock(Mapper.class);
        var controller = new UserRoleController(userService, mapper);

        doNothing().when(userService)
                .addAvatarByLogin(login, image);

        controller.addAvatar(image, getToken());

        Mockito.verify(userService, Mockito.times(1))
                .addAvatarByLogin(login, image);
    }

    @Test
    public void deleteAvatar() {
        var login = "xan";

        var userService = Mockito.mock(UserService.class);
        var mapper = Mockito.mock(Mapper.class);
        var controller = new UserRoleController(userService, mapper);

        doNothing().when(userService)
                .deleteAvatarByLogin(login);

        controller.deleteAvatar(getToken());

        Mockito.verify(userService, Mockito.times(1))
                .deleteAvatarByLogin(login);
    }

    //TODO сделать метод генерации токена
    private Jwt getToken() {
        var issuedAt = Instant.ofEpochMilli(1712083574L);
        var expiredAt = Instant.ofEpochMilli(1798397174L);

        var token = "eyJhbGciOiJSUzI1NiIsInR5cCIgOiAiSldUIiwia2lkIiA6ICJ1WEVZaGw4SklOMVpaM0ZuX2tybG82MF9qUkVQRjlvSnRuOE9CYzZUX1BRIn0.eyJleHAiOjE3OTgzOTcxNzQsImlhdCI6MTcxMjA4MzU3NCwianRpIjoiMjQ1MDczYzktNGZiNS00NzhlLThhODItYjM4NTM5NjgzZDFiIiwiaXNzIjoiaHR0cDovL2xvY2FsaG9zdDo4NTU2L3JlYWxtcy9zb2NpYWwtbmV0d29yay1hcHAiLCJhdWQiOiJhY2NvdW50Iiwic3ViIjoiM2ZhMzQwNDQtNTU4Ni00NTczLTg3OGItY2Q1N2RhNmI4MDY2IiwidHlwIjoiQmVhcmVyIiwiYXpwIjoic29jaWFsLW5ldHdvcmstY2xpZW50Iiwic2Vzc2lvbl9zdGF0ZSI6ImQyNDBlZTkzLWFmYzEtNGFmMC1hNTQ2LTllYjYzOGY1M2MzYyIsImFjciI6IjEiLCJhbGxvd2VkLW9yaWdpbnMiOlsiLyoiXSwicmVhbG1fYWNjZXNzIjp7InJvbGVzIjpbIm9mZmxpbmVfYWNjZXNzIiwiVVNFUlNfVklFV0VSIiwidW1hX2F1dGhvcml6YXRpb24iLCJkZWZhdWx0LXJvbGVzLXNvY2lhbC1uZXR3b3JrLWFwcCIsIkJPQVJEX1ZJRVdFUiJdfSwicmVzb3VyY2VfYWNjZXNzIjp7ImFjY291bnQiOnsicm9sZXMiOlsibWFuYWdlLWFjY291bnQiLCJtYW5hZ2UtYWNjb3VudC1saW5rcyIsInZpZXctcHJvZmlsZSJdfX0sInNjb3BlIjoiZW1haWwgcHJvZmlsZSIsInNpZCI6ImQyNDBlZTkzLWFmYzEtNGFmMC1hNTQ2LTllYjYzOGY1M2MzYyIsImVtYWlsX3ZlcmlmaWVkIjp0cnVlLCJuYW1lIjoiSGFuIFNvbG8iLCJwcmVmZXJyZWRfdXNlcm5hbWUiOiJ4YW4iLCJnaXZlbl9uYW1lIjoiSGFuIiwiZmFtaWx5X25hbWUiOiJTb2xvIiwiZW1haWwiOiJlbWFpbEBnbWFpbC5jb20ifQ.B5FhyDOhDPgHZOBbfOvMcJrrAui4rJWgGSB1uYDQsOnTXLWn9kBK5_gXEFqQ4jyDc1AX5onfK9N52c-WzjfSIPneyYUZGbjHZR8yL69M0sAJdBJ692ASFgC8wivigtZEivRRyz54lqzwCcb4yw1JN4yU4h1Z116O2OCAm32KpZrQ4Rasivke6o0SANy5k3VJCliHZZ3RF3ZvXPjiLJ5a_KtL-nW_tHg6OPHTbqmlWiKGnBGzp4MmCKTvFqxJZXpbvwYIz2Z4LgJ_t8TR1rJCXcC_0ZMd8y4qT574FI5Z5Q8VMIa733GLVq6khvA501zpLWHg_dhNBXAvwQN-nTueug";
        var headers = new HashMap<String, Object>();
        headers.put("alg", "RS256");
        headers.put("typ", "JWT");
        headers.put("kid", "uXEYhl8JIN1ZZ3Fn_krlo60_jREPF9oJtn8OBc6T_PQ");
        var claims = new HashMap<String, Object>();
        claims.put("exp", "1798397174");
        claims.put("iat", "1798397174");
        claims.put("jti", "245073c9-4fb5-478e-8a82-b38539683d1b");
        claims.put("iss", "http://localhost:8556/realms/social-network-app");
        claims.put("aud", "account");
        claims.put("sub", "3fa34044-5586-4573-878b-cd57da6b8066");
        claims.put("typ", "Bearer");
        claims.put("azp", "social-network-client");
        claims.put("session_state", "d240ee93-afc1-4af0-a546-9eb638f53c3c");
        claims.put("acr", "1");
        claims.put("scope", "email profile");
        claims.put("sid", "d240ee93-afc1-4af0-a546-9eb638f53c3c");
        claims.put("email_verified", "true");
        claims.put("name", "Han Solo");
        claims.put("preferred_username", "xan");
        claims.put("given_name", "Han");
        claims.put("family_name", "Solo");
        claims.put("email", "email@gmail.com");

        var rolesAccount = List.of("manage-account", "manage-account-links", "view-profile");
        var accountRoles = Map.of("roles", rolesAccount);
        var resourceAccess = Map.of("account", accountRoles);
        claims.put("resource_access", resourceAccess);

        var rolesRealm = List.of("offline_access", "USERS_VIEWER", "BOARD_VIEWER", "uma_authorization", "default-roles-social-network-app");
        var realmAccess = Map.of("roles", rolesRealm);
        claims.put("realm_access", realmAccess);

        var allowedOrigin = List.of("/*");
        claims.put("allowed-origins", allowedOrigin);

        return new Jwt(token, issuedAt, expiredAt, headers, claims);
    }
}