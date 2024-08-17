package api;

import autum.com.users.api.error.ErrorCode;
import autum.com.users.api.model.response.*;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class ModelTest {

    @Test
    public void cityResponse() {
        var uuid = "123";
        var name = "name";
        var region = "region";
        var country = "country";

        var response = new CityResponse();
        response.setUuid(uuid);
        response.setName(name);
        response.setRegion(region);
        response.setCountry(country);

        assertEquals(uuid, response.getUuid());
        assertEquals(name, response.getName());
        assertEquals(region, response.getRegion());
        assertEquals(country, response.getCountry());
    }

    @Test
    public void errorResponse() {
        var errorCode = ErrorCode.INTERNAL_ERROR;
        var message = "internal error";
        var details = Map.of("detail", "detail");

        var response = new ErrorResponse(errorCode, message);
        response.setDetails(details);

        assertEquals(errorCode, response.getErrorCode());
        assertEquals(message, response.getMessage());
        assertEquals(details, response.getDetails());
    }

    @Test
    public void publicUserResponse() {
        var uuid = "123";
        var firstName = "first";
        var lastName = "last";
        var middleName = "middle";

        var uuidCity = "123";
        var nameCity = "name";
        var regionCity = "region";
        var countryCity = "country";
        var city = new UserResponse.City();
        city.setUuid(uuidCity);
        city.setName(nameCity);
        city.setRegion(regionCity);
        city.setCountry(countryCity);

        var uuidSkill = "123";
        var nameSkill = "name";
        var levelSkill = 10;
        var skill = new UserResponse.Skill();
        skill.setUuid(uuidSkill);
        skill.setName(nameSkill);
        skill.setLevel(levelSkill);
        var skills = List.of(skill);

        var avatarUrl = "http://localhost:8090";
        var about = "long...";
        var status = "status";
        var sex = "MALE";
        var subscriptions = 100L;
        var subscribers = 100L;

        var response = new PublicUserResponse();
        response.setUuid(uuid);
        response.setFirstName(firstName);
        response.setLastName(lastName);
        response.setMiddleName(middleName);
        response.setCity(city);
        response.setSkills(skills);
        response.setAvatarUrl(avatarUrl);
        response.setAbout(about);
        response.setStatus(status);
        response.setSex(sex);
        response.setSubscriptions(subscriptions);
        response.setSubscribers(subscribers);

        assertEquals(uuid, response.getUuid());
        assertEquals(firstName, response.getFirstName());
        assertEquals(lastName, response.getLastName());
        assertEquals(middleName, response.getMiddleName());
        assertEquals(city, response.getCity());
        assertEquals(skills, response.getSkills());
        assertEquals(avatarUrl, response.getAvatarUrl());
        assertEquals(about, response.getAbout());
        assertEquals(status, response.getStatus());
        assertEquals(sex, response.getSex());
        assertEquals(subscriptions, response.getSubscriptions());
        assertEquals(subscribers, response.getSubscribers());
    }

    @Test
    public void shortUserResponse() {
        var uuid = "123";
        var firstName = "first";
        var lastName = "last";
        var avatarUrl = "http://localhost:8090";

        var response = new ShortUserResponse();
        response.setUuid(uuid);
        response.setFirstName(firstName);
        response.setLastName(lastName);
        response.setAvatarUrl(avatarUrl);

        assertEquals(uuid, response.getUuid());
        assertEquals(firstName, response.getFirstName());
        assertEquals(lastName, response.getLastName());
        assertEquals(avatarUrl, response.getAvatarUrl());
    }

    @Test
    public void userResponse() {
        var uuid = "123";
        var firstName = "first";
        var lastName = "last";
        var middleName = "middle";
        var msisdn = "79091231212";
        var email = "email@email.com";
        var login = "login";

        var uuidCity = "123";
        var nameCity = "name";
        var regionCity = "region";
        var countryCity = "country";
        var city = new UserResponse.City();
        city.setUuid(uuidCity);
        city.setName(nameCity);
        city.setRegion(regionCity);
        city.setCountry(countryCity);

        var uuidSkill = "123";
        var nameSkill = "name";
        var levelSkill = 10;
        var skill = new UserResponse.Skill();
        skill.setUuid(uuidSkill);
        skill.setName(nameSkill);
        skill.setLevel(levelSkill);
        var skills = List.of(skill);

        var avatarUrl = "http://localhost:8090";
        var about = "long...";
        var createdAt = System.currentTimeMillis();
        var status = "status";
        var sex = "MALE";
        var birthdayAt = System.currentTimeMillis();
        var subscriptions = 100L;
        var subscribers = 100L;

        var response = new UserResponse();
        response.setUuid(uuid);
        response.setFirstName(firstName);
        response.setLastName(lastName);
        response.setMiddleName(middleName);
        response.setMsisdn(msisdn);
        response.setEmail(email);
        response.setLogin(login);
        response.setCity(city);
        response.setSkills(skills);
        response.setAvatarUrl(avatarUrl);
        response.setAbout(about);
        response.setCreatedAt(createdAt);
        response.setStatus(status);
        response.setSex(sex);
        response.setBirthdayAt(birthdayAt);
        response.setSubscriptions(subscriptions);
        response.setSubscribers(subscribers);

        assertEquals(uuid, response.getUuid());
        assertEquals(firstName, response.getFirstName());
        assertEquals(lastName, response.getLastName());
        assertEquals(middleName, response.getMiddleName());
        assertEquals(msisdn, response.getMsisdn());
        assertEquals(email, response.getEmail());
        assertEquals(login, response.getLogin());

        assertEquals(city.getUuid(), response.getCity().getUuid());
        assertEquals(city.getName(), response.getCity().getName());
        assertEquals(city.getRegion(), response.getCity().getRegion());
        assertEquals(city.getCountry(), response.getCity().getCountry());

        assertEquals(1, response.getSkills().size());
        var skillResult = response.getSkills().get(0);
        assertEquals(uuidSkill, skillResult.getUuid());
        assertEquals(nameSkill, skillResult.getName());
        assertEquals(levelSkill, skillResult.getLevel());

        assertEquals(avatarUrl, response.getAvatarUrl());
        assertEquals(about, response.getAbout());
        assertEquals(createdAt, response.getCreatedAt());
        assertEquals(status, response.getStatus());
        assertEquals(sex, response.getSex());
        assertEquals(birthdayAt, response.getBirthdayAt());
        assertEquals(subscriptions, response.getSubscriptions());
        assertEquals(subscribers, response.getSubscribers());

    }

    @Test
    public void userShortListResponse() {
        var totalCount = 1L;

        var uuid = "123";
        var firstName = "first";
        var lastName = "last";
        var avatarUrl = "http://localhost:8090";
        var user = new ShortUserResponse();
        user.setUuid(uuid);
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setAvatarUrl(avatarUrl);
        var users = List.of(user);

        var response = new UserShortListResponse();
        response.setTotalCount(totalCount);
        response.setUsers(users);

        assertEquals(totalCount, response.getTotalCount());
        assertEquals(users, response.getUsers());
    }
}
