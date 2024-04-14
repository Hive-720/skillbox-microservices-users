package api.user;

import autum.com.users.api.controller.user.AdminRoleController;
import autum.com.users.api.model.request.CreateUserByAdminRequest;
import autum.com.users.api.model.response.UserResponse;
import autum.com.users.business.city.dto.CityDto;
import autum.com.users.business.user.UserService;
import autum.com.users.business.user.dto.CreateUserDto;
import autum.com.users.business.user.dto.UserDto;
import autum.com.users.infrastructure.mapstruct.Mapper;
import autum.com.users.utils.DateUtil;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.doNothing;


public class AdminRoleControllerTest {

    @Test
    public void create() {
        var userService = Mockito.mock(UserService.class);
        var mapper = Mockito.mock(Mapper.class);

        var time = System.currentTimeMillis();

        var userController = new AdminRoleController(userService, mapper);

        var request = new CreateUserByAdminRequest();
        request.setFirstName("Olgerd");
        request.setLastName("Ryan");
        request.setMiddleName("Oly");
        request.setMsisdn("375334560978");
        request.setEmail("email@gmail.com");
        request.setLogin("login");
        request.setSex("MALE");
        request.setBirthdayAt(time);

        var userDto = new CreateUserDto();
        userDto.setFirstName(request.getFirstName());
        userDto.setLastName(request.getLastName());
        userDto.setMiddleName(request.getMiddleName());
        userDto.setMsisdn(request.getMsisdn());
        userDto.setEmail(request.getEmail());
        userDto.setLogin(request.getLogin());
        userDto.setSex(UserDto.Sex.valueOf(request.getSex()));
        userDto.setBirthdayAt(DateUtil.getLocalDateTimeUTC(request.getBirthdayAt()));

        Mockito.when(mapper.map(request, CreateUserDto.class))
                .thenReturn(userDto);

        doNothing().when(userService)
                .createUser(userDto);

        userController.create(request);

        Mockito.verify(userService, Mockito.times(1))
                .createUser(userDto);
        Mockito.verify(mapper, Mockito.times(1))
                .map(request, CreateUserDto.class);
    }

    @Test
    public void deleteAvatar() {
        var userUuid = "FGTIRETOPTUIRE5678VBFD456FGTR984";

        var userService = Mockito.mock(UserService.class);
        var mapper = Mockito.mock(Mapper.class);

        var controller = new AdminRoleController(userService, mapper);

        controller.deleteAvatar(userUuid);
        Mockito.verify(userService, Mockito.times(1))
                .deleteAvatar(userUuid);
    }

    @Test
    public void get() {
        var uuid = "FGTIRETOPTUIRE5678VBFD456FGTR984";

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
        userDto.setUuid(uuid);
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ryan");
        userDto.setMiddleName("Oly");
        userDto.setMsisdn("375295567700");
        userDto.setEmail("email@gmail.com");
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

        Mockito.when(userService.getUserWithCount(uuid))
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

        var userController = new AdminRoleController(userService, mapper);
        var result = userController.get(uuid);
        assertEquals(userResponse, result);

        Mockito.verify(userService, Mockito.times(1))
                .getUserWithCount(uuid);
        Mockito.verify(mapper, Mockito.times(1))
                .map(userDto, UserResponse.class);
    }

    @Test
    public void delete() {
        var uuid = "FGTIRETOPTUIRE5678VBFD456FGTR984";

        var userService = Mockito.mock(UserService.class);

        var adminController = new AdminRoleController(userService, null);
        adminController.delete(uuid);

        Mockito.verify(userService, Mockito.times(1))
                .deactivateUser(uuid);
    }
}