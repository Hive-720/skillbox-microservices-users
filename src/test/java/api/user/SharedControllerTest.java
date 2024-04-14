package api.user;

import autum.com.users.api.controller.user.SharedController;
import autum.com.users.api.model.response.PublicUserResponse;
import autum.com.users.api.model.response.ShortUserResponse;
import autum.com.users.api.model.response.UserShortListResponse;
import autum.com.users.api.model.response.UserResponse;
import autum.com.users.business.city.dto.CityDto;
import autum.com.users.business.user.UserService;
import autum.com.users.business.user.UserServiceImpl;
import autum.com.users.business.user.dto.UserDto;
import autum.com.users.business.user.dto.UserListDto;
import autum.com.users.infrastructure.mapstruct.Mapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.data.domain.PageRequest;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class SharedControllerTest {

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
        userDto.setLogin("oleg_one");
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

        var userResponse = new PublicUserResponse();
        userResponse.setUuid(userDto.getUuid());
        userResponse.setFirstName(userDto.getFirstName());
        userResponse.setLastName(userDto.getLastName());
        userResponse.setMiddleName(userDto.getMiddleName());
        userResponse.setCity(cityResponse);
        userResponse.setSkills(List.of(skillsResponse));
        userResponse.setAvatarUrl(userDto.getAvatarName());
        userResponse.setAbout(userDto.getAbout());
        userResponse.setStatus(userDto.getStatus().name());
        userResponse.setSex(userDto.getSex().name());
        userResponse.setSubscriptions(userDto.getSubscriptions());
        userResponse.setSubscribers(userDto.getSubscribers());

        Mockito.when(mapper.map(userDto, PublicUserResponse.class))
                .thenReturn(userResponse);

        var userController = new SharedController(userService, mapper);
        var result = userController.get(uuid);
        assertEquals(userResponse, result);

        Mockito.verify(userService, Mockito.times(1))
                .getUserWithCount(uuid);
        Mockito.verify(mapper, Mockito.times(1))
                .map(userDto, PublicUserResponse.class);
    }

    @Test
    public void search() {
        var name = "Olgerd";
        var pageable = PageRequest.of(0, 10);

        var userService = Mockito.mock(UserService.class);
        var mapper = Mockito.mock(Mapper.class);

        var time = LocalDateTime.now();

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
        userDto.setUuid("GFYRTIYERTY678954VBGFR567GFRTE56");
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

        var userListDto = UserListDto.builder()
                .totalCount(1L)
                .users(List.of(userDto))
                .build();

        Mockito.when(userService.getUserListByName(name, pageable))
                .thenReturn(userListDto);

        var userShort = new ShortUserResponse();
        userShort.setUuid(userDto.getUuid());
        userShort.setFirstName(userDto.getFirstName());
        userShort.setLastName(userDto.getLastName());
        userShort.setAvatarUrl(userDto.getAvatarName());

        var userListResponse = new UserShortListResponse();
        userListResponse.setTotalCount(userListDto.getTotalCount());
        userListResponse.setUsers(List.of(userShort));

        Mockito.when(mapper.map(userListDto, UserShortListResponse.class))
                .thenReturn(userListResponse);

        var userController = new SharedController(userService, mapper);
        var result = userController.search(name, pageable);
        assertEquals(userListResponse, result);

        Mockito.verify(userService, Mockito.times(1))
                .getUserListByName(name, pageable);
        Mockito.verify(mapper, Mockito.times(1))
                .map(userListDto, UserShortListResponse.class);
    }

    @Test
    public void listSubscriber() {
        var uuid = "FGTUIRERTOPVCXSDE89076ZXDERW54F9";
        var pageable = PageRequest.of(0, 10);

        var userService = Mockito.mock(UserService.class);
        var mapper = Mockito.mock(Mapper.class);

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid("1112IRERTOPVCXSDE89076ZXDERW54F9");
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ryan");
        userDto.setStatus(UserDto.Status.ACTIVE);
        userDto.setAvatarUrl("https://android-obzor.com/man-silhouette.jpg");

        var userListDto = UserListDto.builder().users(List.of(userDto)).totalCount(1).build();

        Mockito.when(userService.getSubscribers(uuid, pageable))
                .thenReturn(userListDto);

        var shortUser = new ShortUserResponse();
        shortUser.setUuid(userDto.getUuid());
        shortUser.setFirstName(userDto.getFirstName());
        shortUser.setLastName(userDto.getLastName());
        shortUser.setAvatarUrl(userDto.getAvatarUrl());

        var expectedResult = new UserShortListResponse();
        expectedResult.setTotalCount(1);
        expectedResult.setUsers(List.of(shortUser));

        Mockito.when(mapper.map(userListDto, UserShortListResponse.class))
                .thenReturn(expectedResult);

        var subscribeController = new SharedController(userService, mapper);

        var result = subscribeController.listSubscriber(uuid, pageable);
        assertEquals(expectedResult, result);

        Mockito.verify(userService, Mockito.times(1))
                .getSubscribers(uuid, pageable);
        Mockito.verify(mapper, Mockito.times(1))
                .map(userListDto, UserShortListResponse.class);
    }

    @Test
    public void listSubscription() {
        var uuid = "FGTUIRERTOPVCXSDE89076ZXDERW54F9";
        var pageable = PageRequest.of(0, 10);

        var subscribeService = Mockito.mock(UserServiceImpl.class);
        var mapper = Mockito.mock(Mapper.class);

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid("1112IRERTOPVCXSDE89076ZXDERW54F9");
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ryan");
        userDto.setStatus(UserDto.Status.ACTIVE);
        userDto.setAvatarUrl("https://android-obzor.com/man-silhouette.jpg");

        var userListDto = UserListDto.builder().users(List.of(userDto)).totalCount(1).build();

        Mockito.when(subscribeService.getSubscriptions(uuid, pageable))
                .thenReturn(userListDto);

        var shortUser = new ShortUserResponse();
        shortUser.setUuid(userDto.getUuid());
        shortUser.setFirstName(userDto.getFirstName());
        shortUser.setLastName(userDto.getLastName());
        shortUser.setAvatarUrl(userDto.getAvatarUrl());

        var shortUserList = new UserShortListResponse();
        shortUserList.setTotalCount(1);
        shortUserList.setUsers(List.of(shortUser));

        Mockito.when(mapper.map(userListDto, UserShortListResponse.class))
                .thenReturn(shortUserList);

        var subscribeController = new SharedController(subscribeService, mapper);

        var result = subscribeController.listSubscription(uuid, pageable);

        assertEquals(shortUserList, result);

        Mockito.verify(subscribeService, Mockito.times(1))
                .getSubscriptions(uuid, pageable);
        Mockito.verify(mapper, Mockito.times(1))
                .map(userListDto, UserShortListResponse.class);
    }
}