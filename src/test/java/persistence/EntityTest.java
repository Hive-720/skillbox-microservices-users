package persistence;

import autum.com.users.api.model.response.UserResponse;
import autum.com.users.persistence.city.entity.City;
import autum.com.users.persistence.user.entity.Skill;
import autum.com.users.persistence.user.entity.User;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class EntityTest {

    @Test
    public void skill() {
        var id = 1L;
        var uuid = "123";
        var name = "name";
        var level = 5;

        var skill = new Skill();
        skill.setId(id);
        skill.setUuid(uuid);
        skill.setName(name);
        skill.setLevel(level);

        assertEquals(id, skill.getId());
        assertEquals(uuid, skill.getUuid());
        assertEquals(name, skill.getName());
        assertEquals(level, skill.getLevel());

    }

    @Test
    public void user() {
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
        var city = new City();
        city.setUuid(uuidCity);
        city.setName(nameCity);
        city.setRegion(regionCity);
        city.setCountry(countryCity);

        var uuidSkill = "123";
        var nameSkill = "name";
        var levelSkill = 10;
        var skill = new Skill();
        skill.setUuid(uuidSkill);
        skill.setName(nameSkill);
        skill.setLevel(levelSkill);
        var skills = List.of(skill);

        var about = "long...";
        var createdAt = LocalDateTime.now();
        var status = 1;
        var sex = 1;
        var birthdayAt = LocalDateTime.now();
        var subscriptions = 100L;
        var subscribers = 100L;

        var user = new User();
        user.setUuid(uuid);
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setMiddleName(middleName);
        user.setMsisdn(msisdn);
        user.setEmail(email);
        user.setLogin(login);
        user.setCity(city);
        user.setSkills(skills);
        user.setAbout(about);
        user.setCreatedAt(createdAt);
        user.setStatus(status);
        user.setSex(sex);
        user.setBirthdayAt(birthdayAt);
        user.setSubscriptions(subscriptions);
        user.setSubscribers(subscribers);

        assertEquals(uuid, user.getUuid());
        assertEquals(firstName, user.getFirstName());
        assertEquals(lastName, user.getLastName());
        assertEquals(middleName, user.getMiddleName());
        assertEquals(msisdn, user.getMsisdn());
        assertEquals(email, user.getEmail());
        assertEquals(login, user.getLogin());

        assertEquals(city.getUuid(), user.getCity().getUuid());
        assertEquals(city.getName(), user.getCity().getName());
        assertEquals(city.getRegion(), user.getCity().getRegion());
        assertEquals(city.getCountry(), user.getCity().getCountry());

        assertEquals(1, user.getSkills().size());
        var skillResult = user.getSkills().get(0);
        assertEquals(uuidSkill, skillResult.getUuid());
        assertEquals(nameSkill, skillResult.getName());
        assertEquals(levelSkill, skillResult.getLevel());

        assertEquals(about, user.getAbout());
        assertEquals(createdAt, user.getCreatedAt());
        assertEquals(status, user.getStatus());
        assertEquals(sex, user.getSex());
        assertEquals(birthdayAt, user.getBirthdayAt());
        assertEquals(subscriptions, user.getSubscriptions());
        assertEquals(subscribers, user.getSubscribers());
    }
}
