package business;

import autum.com.users.business.city.dto.CityDto;
import autum.com.users.business.user.UserService;
import autum.com.users.business.user.UserServiceImpl;
import autum.com.users.business.user.dto.CreateUserDto;
import autum.com.users.business.user.dto.UpdateUserDto;
import autum.com.users.business.user.dto.UserDto;
import autum.com.users.business.user.dto.UserListDto;
import autum.com.users.business.user.exception.*;
import autum.com.users.business.user.persistance.PhotoStorageRepository;
import autum.com.users.business.user.persistance.UserRepository;
import autum.com.users.persistence.user.UserRepositoryImpl;
import autum.com.users.properties.PhotoStorageProperties;
import autum.com.users.utils.DateUtil;
import autum.com.users.utils.Generator;
import mockit.Mock;
import mockit.MockUp;
import org.apache.commons.lang3.tuple.Pair;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.data.domain.PageRequest;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;


public class UserServiceTest {

    @Test
    public void getUserWithCount_active() {
        var userUuid = "123HTUIR324534DDDRTTE234523VRTEE";

        var userRepo = Mockito.mock(UserRepository.class);
        var properties = Mockito.mock(PhotoStorageProperties.class);
        var userService = new UserServiceImpl(userRepo, null, properties);

        var bucket = "user-photo";
        var externalHost = "http://localhost:9000/";
        var avatarName = "avatar_1.jpg";
        Mockito.when(properties.getBucket())
                .thenReturn(bucket);
        Mockito.when(properties.getExternalHost())
                .thenReturn(externalHost);
        var avatarUrl = externalHost + bucket + "/" + userUuid + "/" + avatarName;

        var city = new CityDto();
        city.setName("London");
        city.setCountry("UK");
        city.setUuid("VBFRTEYSDFGDD23423FDSDFD5647DFFD");
        city.setRegion("Greater London");
        city.setId(1L);

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid(userUuid);
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ruyan");
        userDto.setMiddleName("Omen");
        userDto.setMsisdn("375291467890");
        userDto.setEmail("email@gmail.com");
        userDto.setCity(city);
        userDto.setSkills(
                List.of(UserDto.SkillDto.builder()
                        .id(1L)
                        .uuid("VBFHTUIR324534DDDRTTE234523VRTEE")
                        .name("java")
                        .level(9)
                        .build())
        );
        userDto.setAvatarName(avatarName);
        userDto.setAvatarUrl(avatarUrl);
        userDto.setAbout("wtf");
        userDto.setCreatedAt(LocalDateTime.now());
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.ACTIVE);
        userDto.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));
        userDto.setSubscribers(100L);
        userDto.setSubscriptions(99L);

        Mockito.when(userRepo.getUserWithSubsCount(userUuid))
                .thenReturn(userDto);

        var result = userService.getUserWithCount(userUuid);
        assertEquals(userDto, result);

        Mockito.verify(userRepo, Mockito.times(1))
                .getUserWithSubsCount(userUuid);
    }

    @Test
    public void getUserWithCount_blocked() {
        var userUuid = "123HTUIR324534DDDRTTE234523VRTEE";
        var userRepo = Mockito.mock(UserRepository.class);

        var properties = Mockito.mock(PhotoStorageProperties.class);
        var userService = new UserServiceImpl(userRepo, null, properties);

        var bucket = "user-photo";
        var externalHost = "http://localhost:9000/";
        var avatarName = "avatar_1.jpg";
        Mockito.when(properties.getBucket())
                .thenReturn(bucket);
        Mockito.when(properties.getExternalHost())
                .thenReturn(externalHost);
        var avatarUrl = externalHost + bucket + "/" + userUuid + "/" + avatarName;

        var city = new CityDto();
        city.setName("London");
        city.setCountry("UK");
        city.setUuid("VBFRTEYSDFGDD23423FDSDFD5647DFFD");
        city.setRegion("Greater London");
        city.setId(1L);

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid(userUuid);
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ruyan");
        userDto.setMiddleName("Omen");
        userDto.setMsisdn("375291467890");
        userDto.setEmail("email@gmail.com");
        userDto.setCity(city);
        userDto.setSkills(
                List.of(UserDto.SkillDto.builder()
                        .id(1L)
                        .uuid("VBFHTUIR324534DDDRTTE234523VRTEE")
                        .name("java")
                        .level(9)
                        .build())
        );
        userDto.setAvatarName(avatarName);
        userDto.setAvatarUrl(avatarUrl);
        userDto.setAbout("wtf");
        userDto.setCreatedAt(LocalDateTime.now());
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.BLOCKED);
        userDto.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));
        userDto.setSubscribers(100L);
        userDto.setSubscriptions(99L);

        Mockito.when(userRepo.getUserWithSubsCount(userUuid))
                .thenReturn(userDto);

        assertThrows(UserBlockedException.class, () -> userService.getUserWithCount(userUuid));

        Mockito.verify(userRepo, Mockito.times(1))
                .getUserWithSubsCount(userUuid);
    }

    @Test
    public void getUserWithCount_deactivated() {
        var userUuid = "123HTUIR324534DDDRTTE234523VRTEE";
        var userRepo = Mockito.mock(UserRepository.class);

        var properties = Mockito.mock(PhotoStorageProperties.class);
        var userService = new UserServiceImpl(userRepo, null, properties);

        var bucket = "user-photo";
        var externalHost = "http://localhost:9000/";
        var avatarName = "avatar_1.jpg";
        Mockito.when(properties.getBucket())
                .thenReturn(bucket);
        Mockito.when(properties.getExternalHost())
                .thenReturn(externalHost);
        var avatarUrl = externalHost + bucket + "/" + userUuid + "/" + avatarName;

        var city = new CityDto();
        city.setName("London");
        city.setCountry("UK");
        city.setUuid("VBFRTEYSDFGDD23423FDSDFD5647DFFD");
        city.setRegion("Greater London");
        city.setId(1L);

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid(userUuid);
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ruyan");
        userDto.setMiddleName("Omen");
        userDto.setMsisdn("375291467890");
        userDto.setEmail("email@gmail.com");
        userDto.setCity(city);
        userDto.setSkills(
                List.of(UserDto.SkillDto.builder()
                        .id(1L)
                        .uuid("VBFHTUIR324534DDDRTTE234523VRTEE")
                        .name("java")
                        .level(9)
                        .build())
        );
        userDto.setAvatarName(avatarName);
        userDto.setAvatarUrl(avatarUrl);
        userDto.setAbout("wtf");
        userDto.setCreatedAt(LocalDateTime.now());
        userDto.setDeactivatedAt(LocalDateTime.now());
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.DEACTIVATED);
        userDto.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));
        userDto.setSubscribers(100L);
        userDto.setSubscriptions(99L);

        Mockito.when(userRepo.getUserWithSubsCount(userUuid))
                .thenReturn(userDto);

        assertThrows(UserDeactivatedException.class, () -> userService.getUserWithCount(userUuid));

        Mockito.verify(userRepo, Mockito.times(1))
                .getUserWithSubsCount(userUuid);
    }

    @Test
    public void getUserWithCount_notFound() {
        var userUuid = "123HTUIR324534DDDRTTE234523VRTEE";
        var userRepo = Mockito.mock(UserRepository.class);
        UserService userService = new UserServiceImpl(userRepo, null, null);

        Mockito.when(userRepo.getUserWithSubsCount(userUuid))
                .thenReturn(null);

        assertThrows(UserNotFoundException.class, () -> userService.getUserWithCount(userUuid));

        Mockito.verify(userRepo, Mockito.times(1))
                .getUserWithSubsCount(userUuid);
    }

    @Test
    public void getUserWithCountByLogin_active() {
        var login = "login";

        var userRepo = Mockito.mock(UserRepository.class);
        var properties = Mockito.mock(PhotoStorageProperties.class);
        var userService = new UserServiceImpl(userRepo, null, properties);

        var bucket = "user-photo";
        var externalHost = "http://localhost:9000/";
        var avatarName = "avatar_1.jpg";
        Mockito.when(properties.getBucket())
                .thenReturn(bucket);
        Mockito.when(properties.getExternalHost())
                .thenReturn(externalHost);
        var avatarUrl = externalHost + bucket + "/" + login + "/" + avatarName;

        var city = new CityDto();
        city.setName("London");
        city.setCountry("UK");
        city.setUuid("VBFRTEYSDFGDD23423FDSDFD5647DFFD");
        city.setRegion("Greater London");
        city.setId(1L);

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid("123HTUIR324534DDDRTTE234523VRTEE");
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ruyan");
        userDto.setMiddleName("Omen");
        userDto.setMsisdn("375291467890");
        userDto.setEmail("email@gmail.com");
        userDto.setLogin(login);
        userDto.setCity(city);
        userDto.setSkills(
                List.of(UserDto.SkillDto.builder()
                        .id(1L)
                        .uuid("VBFHTUIR324534DDDRTTE234523VRTEE")
                        .name("java")
                        .level(9)
                        .build())
        );
        userDto.setAvatarName(avatarName);
        userDto.setAvatarUrl(avatarUrl);
        userDto.setAbout("wtf");
        userDto.setCreatedAt(LocalDateTime.now());
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.ACTIVE);
        userDto.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));
        userDto.setSubscribers(100L);
        userDto.setSubscriptions(99L);

        Mockito.when(userRepo.getUserWithSubsCountByLogin(login))
                .thenReturn(userDto);

        var result = userService.getUserWithCountByLogin(login);
        assertEquals(userDto, result);

        Mockito.verify(userRepo, Mockito.times(1))
                .getUserWithSubsCountByLogin(login);
    }

    @Test
    public void getUserWithCountByLogin_blocked() {
        var login = "login";
        var userUuid = "123HTUIR324534DDDRTTE234523VRTEE";
        var userRepo = Mockito.mock(UserRepository.class);

        var properties = Mockito.mock(PhotoStorageProperties.class);
        var userService = new UserServiceImpl(userRepo, null, properties);

        var bucket = "user-photo";
        var externalHost = "http://localhost:9000/";
        var avatarName = "avatar_1.jpg";
        Mockito.when(properties.getBucket())
                .thenReturn(bucket);
        Mockito.when(properties.getExternalHost())
                .thenReturn(externalHost);
        var avatarUrl = externalHost + bucket + "/" + userUuid + "/" + avatarName;

        var city = new CityDto();
        city.setName("London");
        city.setCountry("UK");
        city.setUuid("VBFRTEYSDFGDD23423FDSDFD5647DFFD");
        city.setRegion("Greater London");
        city.setId(1L);

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid(userUuid);
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ruyan");
        userDto.setMiddleName("Omen");
        userDto.setMsisdn("375291467890");
        userDto.setEmail("email@gmail.com");
        userDto.setLogin(login);
        userDto.setCity(city);
        userDto.setSkills(
                List.of(UserDto.SkillDto.builder()
                        .id(1L)
                        .uuid("VBFHTUIR324534DDDRTTE234523VRTEE")
                        .name("java")
                        .level(9)
                        .build())
        );
        userDto.setAvatarName(avatarName);
        userDto.setAvatarUrl(avatarUrl);
        userDto.setAbout("wtf");
        userDto.setCreatedAt(LocalDateTime.now());
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.BLOCKED);
        userDto.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));
        userDto.setSubscribers(100L);
        userDto.setSubscriptions(99L);

        Mockito.when(userRepo.getUserWithSubsCountByLogin(login))
                .thenReturn(userDto);

        assertThrows(UserBlockedException.class, () -> userService.getUserWithCountByLogin(login));

        Mockito.verify(userRepo, Mockito.times(1))
                .getUserWithSubsCountByLogin(login);
    }

    @Test
    public void getUserWithCountByLogin_deactivated() {
        var login = "login";
        var userUuid = "123HTUIR324534DDDRTTE234523VRTEE";
        var userRepo = Mockito.mock(UserRepository.class);

        var properties = Mockito.mock(PhotoStorageProperties.class);
        var userService = new UserServiceImpl(userRepo, null, properties);

        var bucket = "user-photo";
        var externalHost = "http://localhost:9000/";
        var avatarName = "avatar_1.jpg";
        Mockito.when(properties.getBucket())
                .thenReturn(bucket);
        Mockito.when(properties.getExternalHost())
                .thenReturn(externalHost);
        var avatarUrl = externalHost + bucket + "/" + userUuid + "/" + avatarName;

        var city = new CityDto();
        city.setName("London");
        city.setCountry("UK");
        city.setUuid("VBFRTEYSDFGDD23423FDSDFD5647DFFD");
        city.setRegion("Greater London");
        city.setId(1L);

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid(userUuid);
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ruyan");
        userDto.setMiddleName("Omen");
        userDto.setMsisdn("375291467890");
        userDto.setEmail("email@gmail.com");
        userDto.setLogin(login);
        userDto.setCity(city);
        userDto.setSkills(
                List.of(UserDto.SkillDto.builder()
                        .id(1L)
                        .uuid("VBFHTUIR324534DDDRTTE234523VRTEE")
                        .name("java")
                        .level(9)
                        .build())
        );
        userDto.setAvatarName(avatarName);
        userDto.setAvatarUrl(avatarUrl);
        userDto.setAbout("wtf");
        userDto.setCreatedAt(LocalDateTime.now());
        userDto.setDeactivatedAt(LocalDateTime.now());
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.DEACTIVATED);
        userDto.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));
        userDto.setSubscribers(100L);
        userDto.setSubscriptions(99L);

        Mockito.when(userRepo.getUserWithSubsCountByLogin(login))
                .thenReturn(userDto);

        assertThrows(UserDeactivatedException.class, () -> userService.getUserWithCountByLogin(login));

        Mockito.verify(userRepo, Mockito.times(1))
                .getUserWithSubsCountByLogin(login);
    }

    @Test
    public void getUserWithCountByLogin_notFound() {
        var login = "login";
        var userRepo = Mockito.mock(UserRepository.class);
        var userService = new UserServiceImpl(userRepo, null, null);

        Mockito.when(userRepo.getUserWithSubsCountByLogin(login))
                .thenReturn(null);

        assertThrows(UserNotFoundException.class, () -> userService.getUserWithCountByLogin(login));

        Mockito.verify(userRepo, Mockito.times(1))
                .getUserWithSubsCountByLogin(login);
    }

    @Test
    public void getUserListByName() {
        var name = "Olgerd Ruyan";
        var userRepo = Mockito.mock(UserRepository.class);
        var properties = Mockito.mock(PhotoStorageProperties.class);
        var userService = new UserServiceImpl(userRepo, null, properties);

        var bucket = "user-photo";
        var externalHost = "http://localhost:9000/";
        var avatarName = "avatar_1.jpg";
        Mockito.when(properties.getBucket())
                .thenReturn(bucket);
        Mockito.when(properties.getExternalHost())
                .thenReturn(externalHost);
        var userUuid = "123HTUIR324534DDDRTTE234523VRTEE";
        var avatarUrl = externalHost + bucket + "/" + userUuid + "/" + avatarName;

        var pageable = PageRequest.of(0, 10);

        var city = new CityDto();
        city.setName("London");
        city.setCountry("UK");
        city.setUuid("VBFRTEYSDFGDD23423FDSDFD5647DFFD");
        city.setRegion("Greater London");
        city.setId(1L);

        var user1 = new UserDto();
        user1.setId(1L);
        user1.setUuid(userUuid);
        user1.setFirstName("Olgerd");
        user1.setLastName("Ruyan");
        user1.setMiddleName("Omen");
        user1.setMsisdn("375291467890");
        user1.setEmail("email@gmail.com");
        user1.setCity(city);
        user1.setSkills(
                List.of(UserDto.SkillDto.builder()
                        .id(1L)
                        .uuid("VBFHTUIR324534DDDRTTE234523VRTEE")
                        .name("java")
                        .level(9)
                        .build())
        );
        user1.setAvatarName(avatarName);
        user1.setAvatarUrl(avatarUrl);
        user1.setAbout("wtf");
        user1.setCreatedAt(LocalDateTime.now());
        user1.setSex(UserDto.Sex.MALE);
        user1.setStatus(UserDto.Status.ACTIVE);
        user1.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));

        var expendedResult = UserListDto.builder()
                .users(List.of(user1))
                .totalCount(1L)
                .build();

        Mockito.when(userRepo.getUserListByName(name, pageable))
                .thenReturn(expendedResult);

        var result = userService.getUserListByName(name, pageable);
        assertEquals(expendedResult, result);

        Mockito.verify(userRepo, Mockito.times(1))
                .getUserListByName(name, pageable);
    }

    @Test
    public void getUser_active() {
        var uuid = "11111111111112222211111111111111";
        var avatarName = "avatar_1.jpg";
        var bucket = "user-photo";
        var externalHost = "http://localhost:9000/";
        var avatarUrl = externalHost + bucket + "/" + uuid + "/" + avatarName;

        var userRepo = Mockito.mock(UserRepository.class);
        var properties = Mockito.mock(PhotoStorageProperties.class);
        var userService = new UserServiceImpl(userRepo, null, properties);

        var city = new CityDto();
        city.setName("London");
        city.setCountry("UK");
        city.setUuid("VBFRTEYSDFGDD23423FDSDFD5647DFFD");
        city.setRegion("Greater London");
        city.setId(1L);

        var user = new UserDto();
        user.setId(1L);
        user.setUuid(uuid);
        user.setFirstName("Olgerd");
        user.setLastName("Ruyan");
        user.setMiddleName("Omen");
        user.setMsisdn("375291467890");
        user.setEmail("email@gmail.com");
        user.setCity(city);
        user.setSkills(
                List.of(UserDto.SkillDto.builder()
                        .id(1L)
                        .uuid("VBFHTUIR324534DDDRTTE234523VRTEE")
                        .name("java")
                        .level(9)
                        .build())
        );
        user.setAvatarName(avatarName);
        user.setAvatarUrl(avatarUrl);
        user.setAbout("wtf");
        user.setCreatedAt(LocalDateTime.now());
        user.setSex(UserDto.Sex.MALE);
        user.setStatus(UserDto.Status.ACTIVE);
        user.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));

        Mockito.when(userRepo.getUser(uuid))
                .thenReturn(user);

        var result = userService.getUser(uuid);
        assertEquals(user, result);

        Mockito.verify(userRepo, Mockito.times(1))
                .getUser(uuid);
    }

    @Test
    public void getUser_blocked() {
        var uuid = "11111111111112222211111111111111";
        var avatarName = "avatar_1.jpg";
        var bucket = "user-photo";
        var externalHost = "http://localhost:9000/";
        var avatarUrl = externalHost + bucket + "/" + uuid + "/" + avatarName;

        var userRepo = Mockito.mock(UserRepository.class);
        var properties = Mockito.mock(PhotoStorageProperties.class);
        var userService = new UserServiceImpl(userRepo, null, properties);

        var city = new CityDto();
        city.setName("London");
        city.setCountry("UK");
        city.setUuid("VBFRTEYSDFGDD23423FDSDFD5647DFFD");
        city.setRegion("Greater London");
        city.setId(1L);

        var user = new UserDto();
        user.setId(1L);
        user.setUuid(uuid);
        user.setFirstName("Olgerd");
        user.setLastName("Ruyan");
        user.setMiddleName("Omen");
        user.setMsisdn("375291467890");
        user.setEmail("email@gmail.com");
        user.setCity(city);
        user.setSkills(
                List.of(UserDto.SkillDto.builder()
                        .id(1L)
                        .uuid("VBFHTUIR324534DDDRTTE234523VRTEE")
                        .name("java")
                        .level(9)
                        .build())
        );
        user.setAvatarName(avatarName);
        user.setAvatarUrl(avatarUrl);
        user.setAbout("wtf");
        user.setCreatedAt(LocalDateTime.now());
        user.setSex(UserDto.Sex.MALE);
        user.setStatus(UserDto.Status.BLOCKED);
        user.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));

        Mockito.when(userRepo.getUser(uuid))
                .thenReturn(user);

        assertThrows(UserBlockedException.class, () -> userService.getUser(uuid));

        Mockito.verify(userRepo, Mockito.times(1))
                .getUser(uuid);
    }

    @Test
    public void getUser_deactivate() {
        var uuid = "11111111111112222211111111111111";
        var avatarName = "avatar_1.jpg";
        var bucket = "user-photo";
        var externalHost = "http://localhost:9000/";
        var avatarUrl = externalHost + bucket + "/" + uuid + "/" + avatarName;

        var userRepo = Mockito.mock(UserRepository.class);
        var properties = Mockito.mock(PhotoStorageProperties.class);
        var userService = new UserServiceImpl(userRepo, null, properties);

        var city = new CityDto();
        city.setName("London");
        city.setCountry("UK");
        city.setUuid("VBFRTEYSDFGDD23423FDSDFD5647DFFD");
        city.setRegion("Greater London");
        city.setId(1L);

        var user = new UserDto();
        user.setId(1L);
        user.setUuid(uuid);
        user.setFirstName("Olgerd");
        user.setLastName("Ruyan");
        user.setMiddleName("Omen");
        user.setMsisdn("375291467890");
        user.setEmail("email@gmail.com");
        user.setCity(city);
        user.setSkills(
                List.of(UserDto.SkillDto.builder()
                        .id(1L)
                        .uuid("VBFHTUIR324534DDDRTTE234523VRTEE")
                        .name("java")
                        .level(9)
                        .build())
        );
        user.setAvatarName(avatarName);
        user.setAvatarUrl(avatarUrl);
        user.setAbout("wtf");
        user.setCreatedAt(LocalDateTime.now());
        user.setSex(UserDto.Sex.MALE);
        user.setStatus(UserDto.Status.DEACTIVATED);
        user.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));

        Mockito.when(userRepo.getUser(uuid))
                .thenReturn(user);

        assertThrows(UserDeactivatedException.class, () -> userService.getUser(uuid));

        Mockito.verify(userRepo, Mockito.times(1))
                .getUser(uuid);
    }

    @Test
    public void getUser_notFound() {
        var uuid = "11111111111112222211111111111111";

        var userRepo = Mockito.mock(UserRepository.class);
        var properties = Mockito.mock(PhotoStorageProperties.class);
        var userService = new UserServiceImpl(userRepo, null, properties);

        Mockito.when(userRepo.getUser(uuid))
                .thenReturn(null);

        assertThrows(UserNotFoundException.class, () -> userService.getUser(uuid));

        Mockito.verify(userRepo, Mockito.times(1))
                .getUser(uuid);
    }

    @Test
    public void getUserListByName_empty() {
        var name = "Olgerd Ruyan";
        var userRepo = Mockito.mock(UserRepository.class);
        var userService = new UserServiceImpl(userRepo, null, null);

        var pageable = PageRequest.of(0, 10);

        var expendedResult = UserListDto.builder()
                .users(List.of())
                .totalCount(0L)
                .build();

        Mockito.when(userRepo.getUserListByName(name, pageable))
                .thenReturn(expendedResult);

        var result = userService.getUserListByName(name, pageable);
        assertEquals(expendedResult, result);

        Mockito.verify(userRepo, Mockito.times(1))
                .getUserListByName(name, pageable);
    }

    //TODO full text search preparation test!!!

    @Test
    public void createUser() {
        var login = "anna";
        var email = "email@gmail.com";
        var userRepo = Mockito.mock(UserRepository.class);

        var time = LocalDateTime.now();
        new MockUp<DateUtil>() {
            @Mock
            public LocalDateTime getLocalDateTimeUTCNow() {
                return time;
            }
        };

        var uuid = "11111111111112222211111111111111";
        new MockUp<Generator>() {
            @Mock
            public String generateUUID() {
                return uuid;
            }
        };

        var userService = new UserServiceImpl(userRepo, null, null);

        Mockito.when(userRepo.existsByLoginOrEmail(login, email))
                .thenReturn(false);

        var createDto = new CreateUserDto();
        createDto.setFirstName("Anna");
        createDto.setLastName("Karenina");
        createDto.setMiddleName("Arkadievna");
        createDto.setEmail("email@gmail.com");
        createDto.setLogin(login);
        createDto.setMsisdn("79097893456");
        createDto.setSex(UserDto.Sex.FEMALE);
        createDto.setBirthdayAt(time);

        var userDto = new UserDto();
        userDto.setUuid(uuid);
        userDto.setFirstName("Anna");
        userDto.setLastName("Karenina");
        userDto.setMiddleName("Arkadievna");
        userDto.setEmail("email@gmail.com");
        userDto.setLogin("anna");
        userDto.setMsisdn("79097893456");
        userDto.setSex(UserDto.Sex.FEMALE);
        userDto.setBirthdayAt(time);
        userDto.setCreatedAt(time);
        userDto.setStatus(UserDto.Status.ACTIVE);

        var userDtoSaved = new UserDto();
        userDtoSaved.setId(1L);
        userDtoSaved.setUuid(uuid);
        userDtoSaved.setFirstName("Anna");
        userDtoSaved.setLastName("Karenina");
        userDtoSaved.setMiddleName("Arkadievna");
        userDtoSaved.setEmail("email@gmail.com");
        userDtoSaved.setMsisdn("79097893456");
        userDtoSaved.setSex(UserDto.Sex.FEMALE);
        userDtoSaved.setBirthdayAt(time);
        userDtoSaved.setCreatedAt(time);
        userDtoSaved.setStatus(UserDto.Status.ACTIVE);

        Mockito.when(userRepo.saveUser(userDto))
                .thenReturn(userDtoSaved);

        userService.createUser(createDto);

        Mockito.verify(userRepo, Mockito.times(1))
                .existsByLoginOrEmail(login, email);
        Mockito.verify(userRepo, Mockito.times(1))
                .saveUser(userDto);
    }

    @Test
    public void createUser_alreadyExists() {
        var time = LocalDateTime.now();
        var login = "anna";
        var email = "email@gmail.com";
        var userRepo = Mockito.mock(UserRepository.class);
        var userService = new UserServiceImpl(userRepo, null, null);

        Mockito.when(userRepo.existsByLoginOrEmail(login, email))
                .thenReturn(true);

        var createDto = new CreateUserDto();
        createDto.setFirstName("Anna");
        createDto.setLastName("Karenina");
        createDto.setMiddleName("Arkadievna");
        createDto.setEmail("email@gmail.com");
        createDto.setLogin(login);
        createDto.setMsisdn("79097893456");
        createDto.setSex(UserDto.Sex.FEMALE);
        createDto.setBirthdayAt(time);

        assertThrows(UserAlreadyExistsException.class, () -> userService.createUser(createDto));

        Mockito.verify(userRepo, Mockito.times(1))
                .existsByLoginOrEmail(login, email);
        Mockito.verify(userRepo, Mockito.times(0))
                .saveUser(any());
    }

    @Test
    public void updateUser_full_changes() {
        var userUuid = "123HTUIR324534DDDRTTE234523VRTEE";
        var userRepo = Mockito.mock(UserRepositoryImpl.class);

        var userService = new UserServiceImpl(userRepo, null, null);

        var city = new CityDto();
        city.setName("London");
        city.setCountry("UK");
        city.setUuid("VBFRTEYSDFGDD23423FDSDFD5647DFFD");
        city.setRegion("Greater London");
        city.setId(1L);

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid(userUuid);
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ruyan");
        userDto.setMiddleName("Omen");
        userDto.setMsisdn("375291467890");
        userDto.setEmail("email@gmail.com");
        userDto.setCity(city);
        userDto.setAvatarName("avatar_1.jpg");
        userDto.setAbout("wtf");
        userDto.setCreatedAt(LocalDateTime.now());
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.ACTIVE);
        userDto.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));

        Mockito.when(userRepo.getUser(userUuid))
                .thenReturn(userDto);

        var updateUserDto = new UpdateUserDto();
        updateUserDto.setFirstName("Gerd");
        updateUserDto.setLastName("Ruy");
        updateUserDto.setMiddleName("Om");
        updateUserDto.setAbout("ftw");
        updateUserDto.setSex(UserDto.Sex.UNKNOWN);
        updateUserDto.setBirthdayAt(LocalDateTime.now());

        var updatedUserDto = new UserDto();
        updatedUserDto.setId(userDto.getId());
        updatedUserDto.setUuid(userDto.getUuid());
        updatedUserDto.setFirstName(updateUserDto.getFirstName());
        updatedUserDto.setLastName(updateUserDto.getLastName());
        updatedUserDto.setMiddleName(updateUserDto.getMiddleName());
        updatedUserDto.setMsisdn(userDto.getMsisdn());
        updatedUserDto.setEmail(userDto.getEmail());
        updatedUserDto.setCity(userDto.getCity());
        updatedUserDto.setAvatarName(userDto.getAvatarName());
        updatedUserDto.setAbout(updateUserDto.getAbout());
        updatedUserDto.setCreatedAt(userDto.getCreatedAt());
        updatedUserDto.setSex(updateUserDto.getSex());
        updatedUserDto.setStatus(userDto.getStatus());
        updatedUserDto.setBirthdayAt(updateUserDto.getBirthdayAt());

        Mockito.when(userRepo.saveUser(updatedUserDto))
                .thenReturn(updatedUserDto);

        assertAll(() -> userService.updateUser(updateUserDto, userUuid));

        Mockito.verify(userRepo, Mockito.times(1))
                .getUser(userUuid);
        Mockito.verify(userRepo, Mockito.times(1))
                .saveUser(any());
    }

    @Test
    public void updateUser_some_changes() {
        var userUuid = "123HTUIR324534DDDRTTE234523VRTEE";
        var userRepo = Mockito.mock(UserRepository.class);

        var userService = new UserServiceImpl(userRepo, null, null);

        var city = new CityDto();
        city.setName("London");
        city.setCountry("UK");
        city.setUuid("VBFRTEYSDFGDD23423FDSDFD5647DFFD");
        city.setRegion("Greater London");
        city.setId(1L);

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid(userUuid);
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ruyan");
        userDto.setMiddleName("Omen");
        userDto.setMsisdn("375291467890");
        userDto.setEmail("email@gmail.com");
        userDto.setCity(city);
        userDto.setAvatarName("avatar_1.jpg");
        userDto.setAbout("wtf");
        userDto.setCreatedAt(LocalDateTime.now());
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.ACTIVE);
        userDto.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));

        Mockito.when(userRepo.getUser(userUuid))
                .thenReturn(userDto);

        var updateUserDto = new UpdateUserDto();
        updateUserDto.setAbout("ftw");
        updateUserDto.setSex(UserDto.Sex.UNKNOWN);
        updateUserDto.setBirthdayAt(LocalDateTime.now());

        var updatedUserDto = new UserDto();
        updatedUserDto.setId(userDto.getId());
        updatedUserDto.setUuid(userDto.getUuid());
        updatedUserDto.setFirstName(userDto.getFirstName());
        updatedUserDto.setLastName(userDto.getLastName());
        updatedUserDto.setMiddleName(userDto.getMiddleName());
        updatedUserDto.setMsisdn(userDto.getMsisdn());
        updatedUserDto.setEmail(userDto.getEmail());
        updatedUserDto.setCity(userDto.getCity());
        updatedUserDto.setAvatarName(userDto.getAvatarName());
        updatedUserDto.setAbout(updateUserDto.getAbout());
        updatedUserDto.setCreatedAt(userDto.getCreatedAt());
        updatedUserDto.setSex(updateUserDto.getSex());
        updatedUserDto.setStatus(UserDto.Status.ACTIVE);
        updatedUserDto.setBirthdayAt(updateUserDto.getBirthdayAt());

        Mockito.when(userRepo.saveUser(updatedUserDto))
                .thenReturn(updatedUserDto);

        userService.updateUser(updateUserDto, userUuid);

        Mockito.verify(userRepo, Mockito.times(1))
                .getUser(userUuid);
        Mockito.verify(userRepo, Mockito.times(1))
                .saveUser(updatedUserDto);
    }

    @Test
    public void updateUserByLogin_active() {
        var login = "login";
        var uuid = "VBFRTEYSDFGDD23423FDSDFD5647DFFD";
        var avatarName = "avatar_1.jpg";
        var bucket = "user-photo";
        var externalHost = "http://localhost:9000/";
        var avatarUrl = externalHost + bucket + "/" + uuid + "/" + avatarName;

        var userRepo = Mockito.mock(UserRepository.class);
        var userService = new UserServiceImpl(userRepo, null, null);

        var updateUserDto = new UpdateUserDto();
        updateUserDto.setFirstName("Ruby");
        updateUserDto.setLastName("Nex");
        updateUserDto.setMiddleName("XxX");
        updateUserDto.setAbout("ftw");
        updateUserDto.setSex(UserDto.Sex.UNKNOWN);
        updateUserDto.setBirthdayAt(LocalDateTime.of(1983, 12, 30, 4, 0));

        var city = new CityDto();
        city.setName("London");
        city.setCountry("UK");
        city.setUuid("VBFRTEYSDFGDD23423FDSDFD5647DFFD");
        city.setRegion("Greater London");
        city.setId(1L);

        var user = new UserDto();
        user.setId(1L);
        user.setUuid(uuid);
        user.setFirstName("Olgerd");
        user.setLastName("Ruyan");
        user.setMiddleName("Omen");
        user.setMsisdn("375291467890");
        user.setEmail("email@gmail.com");
        user.setCity(city);
        user.setSkills(
                List.of(UserDto.SkillDto.builder()
                        .id(1L)
                        .uuid("VBFHTUIR324534DDDRTTE234523VRTEE")
                        .name("java")
                        .level(9)
                        .build())
        );
        user.setAvatarName(avatarName);
        user.setAvatarUrl(avatarUrl);
        user.setAbout("wtf");
        user.setCreatedAt(LocalDateTime.now());
        user.setSex(UserDto.Sex.MALE);
        user.setStatus(UserDto.Status.ACTIVE);
        user.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));

        var updatedUser = new UserDto();
        updatedUser.setId(1L);
        updatedUser.setUuid(uuid);
        updatedUser.setFirstName(updateUserDto.getFirstName());
        updatedUser.setLastName(updateUserDto.getLastName());
        updatedUser.setMiddleName(updateUserDto.getMiddleName());
        updatedUser.setMsisdn(user.getMsisdn());
        updatedUser.setEmail(user.getEmail());
        updatedUser.setCity(user.getCity());
        updatedUser.setSkills(user.getSkills());
        updatedUser.setAvatarName(user.getAvatarName());
        updatedUser.setAvatarUrl(user.getAvatarUrl());
        updatedUser.setAbout(updateUserDto.getAbout());
        updatedUser.setCreatedAt(user.getCreatedAt());
        updatedUser.setSex(updateUserDto.getSex());
        updatedUser.setStatus(user.getStatus());
        updatedUser.setBirthdayAt(updateUserDto.getBirthdayAt());

        Mockito.when(userRepo.getUserByLogin(login))
                .thenReturn(user);
        Mockito.when(userRepo.saveUser(updatedUser))
                .thenReturn(updatedUser);

        userService.updateUserByLogin(updateUserDto, login);

        Mockito.verify(userRepo, Mockito.times(1))
                .getUserByLogin(login);
        Mockito.verify(userRepo, Mockito.times(1))
                .saveUser(updatedUser);
    }

    @Test
    public void updateUserByLogin_blocked() {
        var login = "login";
        var uuid = "VBFRTEYSDFGDD23423FDSDFD5647DFFD";
        var avatarName = "avatar_1.jpg";
        var bucket = "user-photo";
        var externalHost = "http://localhost:9000/";
        var avatarUrl = externalHost + bucket + "/" + uuid + "/" + avatarName;

        var userRepo = Mockito.mock(UserRepository.class);
        var userService = new UserServiceImpl(userRepo, null, null);

        var updateUserDto = new UpdateUserDto();
        updateUserDto.setFirstName("Ruby");
        updateUserDto.setLastName("Nex");
        updateUserDto.setMiddleName("XxX");
        updateUserDto.setAbout("ftw");
        updateUserDto.setSex(UserDto.Sex.UNKNOWN);
        updateUserDto.setBirthdayAt(LocalDateTime.of(1983, 12, 30, 4, 0));

        var city = new CityDto();
        city.setName("London");
        city.setCountry("UK");
        city.setUuid("VBFRTEYSDFGDD23423FDSDFD5647DFFD");
        city.setRegion("Greater London");
        city.setId(1L);

        var user = new UserDto();
        user.setId(1L);
        user.setUuid(uuid);
        user.setFirstName("Olgerd");
        user.setLastName("Ruyan");
        user.setMiddleName("Omen");
        user.setMsisdn("375291467890");
        user.setEmail("email@gmail.com");
        user.setCity(city);
        user.setSkills(
                List.of(UserDto.SkillDto.builder()
                        .id(1L)
                        .uuid("VBFHTUIR324534DDDRTTE234523VRTEE")
                        .name("java")
                        .level(9)
                        .build())
        );
        user.setAvatarName(avatarName);
        user.setAvatarUrl(avatarUrl);
        user.setAbout("wtf");
        user.setCreatedAt(LocalDateTime.now());
        user.setSex(UserDto.Sex.MALE);
        user.setStatus(UserDto.Status.BLOCKED);
        user.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));


        Mockito.when(userRepo.getUserByLogin(login))
                .thenReturn(user);

        assertThrows(UserBlockedException.class, () -> userService.updateUserByLogin(updateUserDto, login));

        Mockito.verify(userRepo, Mockito.times(1))
                .getUserByLogin(login);
    }

    @Test
    public void updateUserByLogin_deactivated() {
        var login = "login";
        var uuid = "VBFRTEYSDFGDD23423FDSDFD5647DFFD";
        var avatarName = "avatar_1.jpg";
        var bucket = "user-photo";
        var externalHost = "http://localhost:9000/";
        var avatarUrl = externalHost + bucket + "/" + uuid + "/" + avatarName;

        var userRepo = Mockito.mock(UserRepository.class);
        var userService = new UserServiceImpl(userRepo, null, null);

        var updateUserDto = new UpdateUserDto();
        updateUserDto.setFirstName("Ruby");
        updateUserDto.setLastName("Nex");
        updateUserDto.setMiddleName("XxX");
        updateUserDto.setAbout("ftw");
        updateUserDto.setSex(UserDto.Sex.UNKNOWN);
        updateUserDto.setBirthdayAt(LocalDateTime.of(1983, 12, 30, 4, 0));

        var city = new CityDto();
        city.setName("London");
        city.setCountry("UK");
        city.setUuid("VBFRTEYSDFGDD23423FDSDFD5647DFFD");
        city.setRegion("Greater London");
        city.setId(1L);

        var user = new UserDto();
        user.setId(1L);
        user.setUuid(uuid);
        user.setFirstName("Olgerd");
        user.setLastName("Ruyan");
        user.setMiddleName("Omen");
        user.setMsisdn("375291467890");
        user.setEmail("email@gmail.com");
        user.setCity(city);
        user.setSkills(
                List.of(UserDto.SkillDto.builder()
                        .id(1L)
                        .uuid("VBFHTUIR324534DDDRTTE234523VRTEE")
                        .name("java")
                        .level(9)
                        .build())
        );
        user.setAvatarName(avatarName);
        user.setAvatarUrl(avatarUrl);
        user.setAbout("wtf");
        user.setCreatedAt(LocalDateTime.now());
        user.setSex(UserDto.Sex.MALE);
        user.setStatus(UserDto.Status.DEACTIVATED);
        user.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));


        Mockito.when(userRepo.getUserByLogin(login))
                .thenReturn(user);

        assertThrows(UserDeactivatedException.class, () -> userService.updateUserByLogin(updateUserDto, login));

        Mockito.verify(userRepo, Mockito.times(1))
                .getUserByLogin(login);
    }

    @Test
    public void updateUserByLogin_notFound() {
        var login = "login";

        var userRepo = Mockito.mock(UserRepository.class);
        var userService = new UserServiceImpl(userRepo, null, null);

        var updateUserDto = new UpdateUserDto();
        updateUserDto.setFirstName("Ruby");
        updateUserDto.setLastName("Nex");
        updateUserDto.setMiddleName("XxX");
        updateUserDto.setAbout("ftw");
        updateUserDto.setSex(UserDto.Sex.UNKNOWN);
        updateUserDto.setBirthdayAt(LocalDateTime.of(1983, 12, 30, 4, 0));

        Mockito.when(userRepo.getUserByLogin(login))
                .thenReturn(null);

        assertThrows(UserNotFoundException.class, () -> userService.updateUserByLogin(updateUserDto, login));

        Mockito.verify(userRepo, Mockito.times(1))
                .getUserByLogin(login);
    }

    @Test
    public void deactivateUser() {
        var userUuid = "123HTUIR324534DDDRTTE234523VRTEE";
        var userRepo = Mockito.mock(UserRepository.class);

        var userService = new UserServiceImpl(userRepo, null, null);

        var time = LocalDateTime.now();
        new MockUp<DateUtil>() {
            @Mock
            public LocalDateTime getLocalDateTimeUTCNow() {
                return time;
            }
        };

        var city = new CityDto();
        city.setName("London");
        city.setCountry("UK");
        city.setUuid("VBFRTEYSDFGDD23423FDSDFD5647DFFD");
        city.setRegion("Greater London");
        city.setId(1L);

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid(userUuid);
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ruyan");
        userDto.setMiddleName("Omen");
        userDto.setMsisdn("375291467890");
        userDto.setEmail("email@gmail.com");
        userDto.setLogin("login");
        userDto.setCity(city);
        userDto.setAvatarName("avatar_1.jpg");
        userDto.setAbout("wtf");
        userDto.setCreatedAt(time);
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.ACTIVE);
        userDto.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));

        Mockito.when(userRepo.getUser(userUuid))
                .thenReturn(userDto);

        var userDtoEdited = new UserDto();
        userDtoEdited.setId(1L);
        userDtoEdited.setUuid(userUuid);
        userDtoEdited.setFirstName("Olgerd");
        userDtoEdited.setLastName("Ruyan");
        userDtoEdited.setMiddleName("Omen");
        userDtoEdited.setMsisdn("375291467890");
        userDtoEdited.setEmail("email@gmail.com");
        userDtoEdited.setLogin("login");
        userDtoEdited.setCity(city);
        userDtoEdited.setAvatarName("avatar_1.jpg");
        userDtoEdited.setAbout("wtf");
        userDtoEdited.setCreatedAt(time);
        userDtoEdited.setSex(UserDto.Sex.MALE);
        userDtoEdited.setStatus(UserDto.Status.DEACTIVATED);
        userDtoEdited.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));
        userDtoEdited.setDeactivatedAt(time);

        Mockito.when(userRepo.saveUser(userDtoEdited))
                .thenReturn(userDtoEdited);

        userService.deactivateUser(userUuid);

        Mockito.verify(userRepo, Mockito.times(1))
                .saveUser(userDtoEdited);
        Mockito.verify(userRepo, Mockito.times(1))
                .getUser(userUuid);
    }

    @Test
    public void deactivateUser_blocked() {
        var userUuid = "123HTUIR324534DDDRTTE234523VRTEE";
        var userRepo = Mockito.mock(UserRepository.class);

        var userService = new UserServiceImpl(userRepo, null, null);

        var city = new CityDto();
        city.setName("London");
        city.setCountry("UK");
        city.setUuid("VBFRTEYSDFGDD23423FDSDFD5647DFFD");
        city.setRegion("Greater London");
        city.setId(1L);

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid(userUuid);
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ruyan");
        userDto.setMiddleName("Omen");
        userDto.setMsisdn("375291467890");
        userDto.setEmail("email@gmail.com");
        userDto.setLogin("login");
        userDto.setCity(city);
        userDto.setAvatarName("avatar_1.jpg");
        userDto.setAbout("wtf");
        userDto.setCreatedAt(LocalDateTime.now());
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.BLOCKED);
        userDto.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));

        Mockito.when(userRepo.getUser(userUuid))
                .thenReturn(userDto);

        assertThrows(UserBlockedException.class, () -> userService.deactivateUser(userUuid));

        Mockito.verify(userRepo, Mockito.times(1))
                .getUser(userUuid);
    }

    @Test
    public void deactivateUser_deactivated() {
        var userUuid = "123HTUIR324534DDDRTTE234523VRTEE";
        var userRepo = Mockito.mock(UserRepository.class);

        var userService = new UserServiceImpl(userRepo, null, null);

        var city = new CityDto();
        city.setName("London");
        city.setCountry("UK");
        city.setUuid("VBFRTEYSDFGDD23423FDSDFD5647DFFD");
        city.setRegion("Greater London");
        city.setId(1L);

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid(userUuid);
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ruyan");
        userDto.setMiddleName("Omen");
        userDto.setMsisdn("375291467890");
        userDto.setEmail("email@gmail.com");
        userDto.setLogin("login");
        userDto.setCity(city);
        userDto.setAvatarName("avatar_1.jpg");
        userDto.setAbout("wtf");
        userDto.setCreatedAt(LocalDateTime.now());
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.DEACTIVATED);
        userDto.setDeactivatedAt(LocalDateTime.now());
        userDto.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));

        Mockito.when(userRepo.getUser(userUuid))
                .thenReturn(userDto);

        assertThrows(UserDeactivatedException.class, () -> userService.deactivateUser(userUuid));

        Mockito.verify(userRepo, Mockito.times(1))
                .getUser(userUuid);
    }

    @Test
    public void deactivateUser_null() {
        var userUuid = "123HTUIR324534DDDRTTE234523VRTEE";
        var userRepo = Mockito.mock(UserRepository.class);
        UserService userService = new UserServiceImpl(userRepo, null, null);

        Mockito.when(userRepo.getUser(userUuid))
                .thenReturn(null);

        assertThrows(UserNotFoundException.class, () -> userService.deactivateUser(userUuid));

        Mockito.verify(userRepo, Mockito.times(1))
                .getUser(userUuid);
    }

    @Test
    public void deactivateUserByLogin() {
        var login = "login";
        var userRepo = Mockito.mock(UserRepository.class);

        var userService = new UserServiceImpl(userRepo, null, null);

        var time = LocalDateTime.now();
        new MockUp<DateUtil>() {
            @Mock
            public LocalDateTime getLocalDateTimeUTCNow() {
                return time;
            }
        };

        var city = new CityDto();
        city.setName("London");
        city.setCountry("UK");
        city.setUuid("VBFRTEYSDFGDD23423FDSDFD5647DFFD");
        city.setRegion("Greater London");
        city.setId(1L);

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid("123HTUIR324534DDDRTTE234523VRTEE");
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ruyan");
        userDto.setMiddleName("Omen");
        userDto.setMsisdn("375291467890");
        userDto.setEmail("email@gmail.com");
        userDto.setLogin(login);
        userDto.setCity(city);
        userDto.setAvatarName("avatar_1.jpg");
        userDto.setAbout("wtf");
        userDto.setCreatedAt(time);
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.ACTIVE);
        userDto.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));

        Mockito.when(userRepo.getUserByLogin(login))
                .thenReturn(userDto);

        var userDtoEdited = new UserDto();
        userDtoEdited.setId(1L);
        userDtoEdited.setUuid("123HTUIR324534DDDRTTE234523VRTEE");
        userDtoEdited.setFirstName("Olgerd");
        userDtoEdited.setLastName("Ruyan");
        userDtoEdited.setMiddleName("Omen");
        userDtoEdited.setMsisdn("375291467890");
        userDtoEdited.setEmail("email@gmail.com");
        userDtoEdited.setLogin(login);
        userDtoEdited.setCity(city);
        userDtoEdited.setAvatarName("avatar_1.jpg");
        userDtoEdited.setAbout("wtf");
        userDtoEdited.setCreatedAt(time);
        userDtoEdited.setSex(UserDto.Sex.MALE);
        userDtoEdited.setStatus(UserDto.Status.DEACTIVATED);
        userDtoEdited.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));
        userDtoEdited.setDeactivatedAt(time);

        Mockito.when(userRepo.saveUser(userDtoEdited))
                .thenReturn(userDtoEdited);

        userService.deactivateUserByLogin(login);

        Mockito.verify(userRepo, Mockito.times(1))
                .saveUser(userDtoEdited);
        Mockito.verify(userRepo, Mockito.times(1))
                .getUserByLogin(login);
    }

    @Test
    public void deactivateUserByLogin_blocked() {
        var login = "login";
        var userRepo = Mockito.mock(UserRepository.class);

        var userService = new UserServiceImpl(userRepo, null, null);

        var city = new CityDto();
        city.setName("London");
        city.setCountry("UK");
        city.setUuid("VBFRTEYSDFGDD23423FDSDFD5647DFFD");
        city.setRegion("Greater London");
        city.setId(1L);

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid("123HTUIR324534DDDRTTE234523VRTEE");
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ruyan");
        userDto.setMiddleName("Omen");
        userDto.setMsisdn("375291467890");
        userDto.setEmail("email@gmail.com");
        userDto.setLogin(login);
        userDto.setCity(city);
        userDto.setAvatarName("avatar_1.jpg");
        userDto.setAbout("wtf");
        userDto.setCreatedAt(LocalDateTime.now());
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.BLOCKED);
        userDto.setDeactivatedAt(LocalDateTime.now());
        userDto.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));

        Mockito.when(userRepo.getUserByLogin(login))
                .thenReturn(userDto);

        assertThrows(UserBlockedException.class, () -> userService.deactivateUserByLogin(login));

        Mockito.verify(userRepo, Mockito.times(1))
                .getUserByLogin(login);
    }

    @Test
    public void deactivateUserByLogin_deactivated() {
        var login = "login";
        var userRepo = Mockito.mock(UserRepository.class);

        var userService = new UserServiceImpl(userRepo, null, null);

        var city = new CityDto();
        city.setName("London");
        city.setCountry("UK");
        city.setUuid("VBFRTEYSDFGDD23423FDSDFD5647DFFD");
        city.setRegion("Greater London");
        city.setId(1L);

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid("123HTUIR324534DDDRTTE234523VRTEE");
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ruyan");
        userDto.setMiddleName("Omen");
        userDto.setMsisdn("375291467890");
        userDto.setEmail("email@gmail.com");
        userDto.setLogin(login);
        userDto.setCity(city);
        userDto.setAvatarName("avatar_1.jpg");
        userDto.setAbout("wtf");
        userDto.setCreatedAt(LocalDateTime.now());
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.DEACTIVATED);
        userDto.setDeactivatedAt(LocalDateTime.now());
        userDto.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));

        Mockito.when(userRepo.getUserByLogin(login))
                .thenReturn(userDto);

        assertThrows(UserDeactivatedException.class, () -> userService.deactivateUserByLogin(login));

        Mockito.verify(userRepo, Mockito.times(1))
                .getUserByLogin(login);
    }

    @Test
    public void deactivateUserByLogin_null() {
        var login = "login";
        var userRepo = Mockito.mock(UserRepository.class);
        var userService = new UserServiceImpl(userRepo, null, null);

        Mockito.when(userRepo.getUserByLogin(login))
                .thenReturn(null);

        assertThrows(UserNotFoundException.class, () -> userService.deactivateUserByLogin(login));

        Mockito.verify(userRepo, Mockito.times(1))
                .getUserByLogin(login);
    }

    @Test  //TODO
    public void addAvatarByLogin() {
//        userRepo.getUserByLogin(login)
//        userRepo.saveUser(dto)
    }

    @Test
    public void deleteAvatarByLogin() {
        var login = "olgerd";
        var uuid = "123HTUIR324534DDDRTTE234523VRTEE";
        var avatarName = "avatar_1.jpg";

        var userRepo = Mockito.mock(UserRepository.class);
        var photoStorage = Mockito.mock(PhotoStorageRepository.class);
        var userService = new UserServiceImpl(userRepo, photoStorage, null);

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid(uuid);
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ruyan");
        userDto.setMiddleName("Omen");
        userDto.setMsisdn("375291467890");
        userDto.setEmail("email@gmail.com");
        userDto.setLogin(login);
        userDto.setAvatarName(avatarName);
        userDto.setAbout("wtf");
        userDto.setCreatedAt(LocalDateTime.of(2020, 12, 30, 4, 0));
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.ACTIVE);
        userDto.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));

        Mockito.when(userRepo.getUserByLogin(login))
                .thenReturn(userDto);

        var userDtoSaved = new UserDto();
        userDtoSaved.setId(1L);
        userDtoSaved.setUuid(uuid);
        userDtoSaved.setFirstName("Olgerd");
        userDtoSaved.setLastName("Ruyan");
        userDtoSaved.setMiddleName("Omen");
        userDtoSaved.setMsisdn("375291467890");
        userDtoSaved.setEmail("email@gmail.com");
        userDtoSaved.setLogin(login);
        userDtoSaved.setAvatarName(null);
        userDtoSaved.setAbout("wtf");
        userDtoSaved.setCreatedAt(LocalDateTime.of(2020, 12, 30, 4, 0));
        userDtoSaved.setSex(UserDto.Sex.MALE);
        userDtoSaved.setStatus(UserDto.Status.ACTIVE);
        userDtoSaved.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));

        Mockito.when(userRepo.saveUser(userDtoSaved))
                .thenReturn(userDtoSaved);
        doNothing().when(photoStorage).delete(uuid + "/" + avatarName);

        userService.deleteAvatarByLogin(login);

        Mockito.verify(userRepo, Mockito.times(1))
                .getUserByLogin(login);
        Mockito.verify(userRepo, Mockito.times(1))
                .saveUser(userDtoSaved);
        Mockito.verify(photoStorage, Mockito.times(1))
                .delete(uuid + "/" + avatarName);
    }

    @Test //TODO
    public void deleteAvatar() {
        var uuid = "123HTUIR324534DDDRTTE234523VRTEE";
        var avatarName = "avatar_1.jpg";

        var userRepo = Mockito.mock(UserRepository.class);
        var photoStorage = Mockito.mock(PhotoStorageRepository.class);
        var userService = new UserServiceImpl(userRepo, photoStorage, null);

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid(uuid);
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ruyan");
        userDto.setMiddleName("Omen");
        userDto.setMsisdn("375291467890");
        userDto.setEmail("email@gmail.com");
        userDto.setLogin("olgerd");
        userDto.setAvatarName(avatarName);
        userDto.setAbout("wtf");
        userDto.setCreatedAt(LocalDateTime.of(2020, 12, 30, 4, 0));
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.ACTIVE);
        userDto.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));

        Mockito.when(userRepo.getUser(uuid))
                .thenReturn(userDto);

        var userDtoSaved = new UserDto();
        userDtoSaved.setId(1L);
        userDtoSaved.setUuid(uuid);
        userDtoSaved.setFirstName("Olgerd");
        userDtoSaved.setLastName("Ruyan");
        userDtoSaved.setMiddleName("Omen");
        userDtoSaved.setMsisdn("375291467890");
        userDtoSaved.setEmail("email@gmail.com");
        userDtoSaved.setLogin("olgerd");
        userDtoSaved.setAvatarName(null);
        userDtoSaved.setAbout("wtf");
        userDtoSaved.setCreatedAt(LocalDateTime.of(2020, 12, 30, 4, 0));
        userDtoSaved.setSex(UserDto.Sex.MALE);
        userDtoSaved.setStatus(UserDto.Status.ACTIVE);
        userDtoSaved.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));

        Mockito.when(userRepo.saveUser(userDtoSaved))
                .thenReturn(userDtoSaved);
        doNothing().when(photoStorage).delete(uuid + "/" + avatarName);

        userService.deleteAvatar(uuid);

        Mockito.verify(userRepo, Mockito.times(1))
                .getUser(uuid);
        Mockito.verify(userRepo, Mockito.times(1))
                .saveUser(userDtoSaved);
        Mockito.verify(photoStorage, Mockito.times(1))
                .delete(uuid + "/" + avatarName);
    }

    @Test
    void getSubscriptions() {
        var uuid = "IFRTYERT456743VBHGTY876DRET678OI";
        var userRepo = Mockito.mock(UserRepository.class);
        var properties = Mockito.mock(PhotoStorageProperties.class);

        var userService = new UserServiceImpl(userRepo, null, properties);
        var pageable = PageRequest.of(0, 10);

        var bucket = "user-photo";
        var externalHost = "http://localhost:9000/";
        var avatarName = "avatar_1.jpg";
        Mockito.when(properties.getBucket())
                .thenReturn(bucket);
        Mockito.when(properties.getExternalHost())
                .thenReturn(externalHost);
        var subscrUuid1 = "FGHTYREITO345678VCDFRE456GHYTO90";
        var subscrUuid2 = "111TYREITO345678VCDFRE456GHYTO90";
        var avatarUrl1 = externalHost + bucket + "/" + subscrUuid1 + "/" + avatarName;
        var avatarUrl2 = externalHost + bucket + "/" + subscrUuid2 + "/" + avatarName;

        var city = new CityDto();
        city.setName("London");
        city.setCountry("UK");
        city.setUuid("VBFRTEYSDFGDD23423FDSDFD5647DFFD");
        city.setRegion("Greater London");
        city.setId(1L);

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid("IFRTYERT456743VBHGTY876DRET678OI");
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ruyan");
        userDto.setMiddleName("Omen");
        userDto.setMsisdn("375291467890");
        userDto.setEmail("email@gmail.com");
        userDto.setCity(city);
        userDto.setAvatarName(avatarName);
        userDto.setAbout("wtf");
        userDto.setCreatedAt(LocalDateTime.now());
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.ACTIVE);
        userDto.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));

        Mockito.when(userRepo.getUser(uuid))
                .thenReturn(userDto);

        var subscriber1 = new UserDto();
        subscriber1.setId(1L);
        subscriber1.setFirstName("Ony");
        subscriber1.setLastName("Ty");
        subscriber1.setAvatarName(avatarName);
        subscriber1.setUuid(subscrUuid1);
        subscriber1.setStatus(UserDto.Status.ACTIVE);

        var subscriber2 = new UserDto();
        subscriber2.setId(2L);
        subscriber2.setFirstName("Odin");
        subscriber2.setLastName("Tyr");
        subscriber2.setAvatarName(avatarName);
        subscriber2.setUuid(subscrUuid2);
        subscriber2.setStatus(UserDto.Status.ACTIVE);

        var userListDto = UserListDto.builder().users(List.of(subscriber1, subscriber2)).totalCount(2).build();

        Mockito.when(userRepo.getSubscriptions(1L, pageable))
                .thenReturn(userListDto);

        var subscriberResult1 = new UserDto();
        subscriberResult1.setId(1L);
        subscriberResult1.setFirstName("Ony");
        subscriberResult1.setLastName("Ty");
        subscriberResult1.setAvatarName(avatarName);
        subscriberResult1.setAvatarUrl(avatarUrl1);
        subscriberResult1.setUuid(subscrUuid1);
        subscriberResult1.setStatus(UserDto.Status.ACTIVE);

        var subscriberResult2 = new UserDto();
        subscriberResult2.setId(2L);
        subscriberResult2.setFirstName("Odin");
        subscriberResult2.setLastName("Tyr");
        subscriberResult2.setAvatarName(avatarName);
        subscriberResult2.setAvatarUrl(avatarUrl2);
        subscriberResult2.setUuid(subscrUuid2);
        subscriberResult2.setStatus(UserDto.Status.ACTIVE);

        var userListDtoResult = UserListDto.builder().users(List.of(subscriberResult1, subscriberResult2)).totalCount(2).build();

        var result = userService.getSubscriptions(uuid, pageable);
        assertEquals(userListDtoResult, result);

        Mockito.verify(userRepo, Mockito.times(1))
                .getUser(uuid);
        Mockito.verify(userRepo, Mockito.times(1))
                .getSubscriptions(1L, pageable);
    }

    @Test
    void getSubscribers() {
        var uuid = "IFRTYERT456743VBHGTY876DRET678OI";
        var userRepo = Mockito.mock(UserRepository.class);
        var properties = Mockito.mock(PhotoStorageProperties.class);

        var userService = new UserServiceImpl(userRepo, null, properties);
        var pageable = PageRequest.of(0, 10);

        var bucket = "user-photo";
        var externalHost = "http://localhost:9000/";
        var avatarName = "avatar_1.jpg";
        Mockito.when(properties.getBucket())
                .thenReturn(bucket);
        Mockito.when(properties.getExternalHost())
                .thenReturn(externalHost);
        var subscrUuid1 = "FGHTYREITO345678VCDFRE456GHYTO90";
        var subscrUuid2 = "111TYREITO345678VCDFRE456GHYTO90";
        var avatarUrl1 = externalHost + bucket + "/" + subscrUuid1 + "/" + avatarName;
        var avatarUrl2 = externalHost + bucket + "/" + subscrUuid2 + "/" + avatarName;

        var city = new CityDto();
        city.setName("London");
        city.setCountry("UK");
        city.setUuid("VBFRTEYSDFGDD23423FDSDFD5647DFFD");
        city.setRegion("Greater London");
        city.setId(1L);

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid("IFRTYERT456743VBHGTY876DRET678OI");
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ruyan");
        userDto.setMiddleName("Omen");
        userDto.setMsisdn("375291467890");
        userDto.setEmail("email@gmail.com");
        userDto.setCity(city);
        userDto.setAvatarName(avatarName);
        userDto.setAbout("wtf");
        userDto.setCreatedAt(LocalDateTime.now());
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.ACTIVE);
        userDto.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));

        Mockito.when(userRepo.getUser(uuid))
                .thenReturn(userDto);

        var subscriber1 = new UserDto();
        subscriber1.setId(1L);
        subscriber1.setFirstName("Ony");
        subscriber1.setLastName("Ty");
        subscriber1.setAvatarName(avatarName);
        subscriber1.setUuid(subscrUuid1);
        subscriber1.setStatus(UserDto.Status.ACTIVE);

        var subscriber2 = new UserDto();
        subscriber2.setId(2L);
        subscriber2.setFirstName("Odin");
        subscriber2.setLastName("Tyr");
        subscriber2.setAvatarName(avatarName);
        subscriber2.setUuid(subscrUuid2);
        subscriber2.setStatus(UserDto.Status.ACTIVE);

        var userListDto = UserListDto.builder().users(List.of(subscriber1, subscriber2)).totalCount(2).build();

        Mockito.when(userRepo.getSubscribers(1L, pageable))
                .thenReturn(userListDto);

        var subscriberResult1 = new UserDto();
        subscriberResult1.setId(1L);
        subscriberResult1.setFirstName("Ony");
        subscriberResult1.setLastName("Ty");
        subscriberResult1.setAvatarName(avatarName);
        subscriberResult1.setAvatarUrl(avatarUrl1);
        subscriberResult1.setUuid(subscrUuid1);
        subscriberResult1.setStatus(UserDto.Status.ACTIVE);

        var subscriberResult2 = new UserDto();
        subscriberResult2.setId(2L);
        subscriberResult2.setFirstName("Odin");
        subscriberResult2.setLastName("Tyr");
        subscriberResult2.setAvatarName(avatarName);
        subscriberResult2.setAvatarUrl(avatarUrl2);
        subscriberResult2.setUuid(subscrUuid2);
        subscriberResult2.setStatus(UserDto.Status.ACTIVE);

        var userListDtoResult = UserListDto.builder().users(List.of(subscriberResult1, subscriberResult2)).totalCount(2).build();

        var result = userService.getSubscribers(uuid, pageable);
        assertEquals(userListDtoResult, result);

        Mockito.verify(userRepo, Mockito.times(1))
                .getUser(uuid);
        Mockito.verify(userRepo, Mockito.times(1))
                .getSubscribers(1L, pageable);
    }

    @Test
    void subscribe() {
        var login = "olger";
        var targetUuid = "111TYERT456743VBHGTY876DRET678OI";

        var userRepo = Mockito.mock(UserRepository.class);
        var userService = new UserServiceImpl(userRepo, null, null);

        var city = new CityDto();
        city.setName("London");
        city.setCountry("UK");
        city.setUuid("VBFRTEYSDFGDD23423FDSDFD5647DFFD");
        city.setRegion("Greater London");
        city.setId(1L);

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid("IFRTYERT456743VBHGTY876DRET678OI");
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ruyan");
        userDto.setMiddleName("Omen");
        userDto.setMsisdn("375291467890");
        userDto.setEmail("email@gmail.com");
        userDto.setLogin(login);
        userDto.setCity(city);
        userDto.setAvatarName("http://avatars.com/avatar_1.jpg");
        userDto.setAbout("wtf");
        userDto.setCreatedAt(LocalDateTime.now());
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.ACTIVE);
        userDto.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));

        var userDto1 = new UserDto();
        userDto1.setId(2L);
        userDto1.setUuid(targetUuid);
        userDto1.setFirstName("Olg");
        userDto1.setLastName("Ruy");
        userDto1.setMiddleName("Omen");
        userDto1.setMsisdn("375291467890");
        userDto1.setEmail("amail@gmail.com");
        userDto1.setLogin("olg_ruy");
        userDto1.setCity(city);
        userDto1.setAvatarName("http://avatars.com/avatar_1.jpg");
        userDto1.setAbout("wtf");
        userDto1.setCreatedAt(LocalDateTime.now());
        userDto1.setSex(UserDto.Sex.MALE);
        userDto1.setStatus(UserDto.Status.ACTIVE);
        userDto1.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));

        Mockito.when(userRepo.getUserPairByLoginOrUuid(login, targetUuid))
                .thenReturn(Pair.of(userDto, userDto1));

        userService.subscribe(login, targetUuid);

        Mockito.verify(userRepo, Mockito.times(1))
                .subscribe(1, 2);
        Mockito.verify(userRepo, Mockito.times(1))
                .getUserPairByLoginOrUuid(login, targetUuid);

    }

    @Test
    void unsubscribe() {
        var login = "IFRTYERT456743VBHGTY876DRET678OI";
        var targetUuid = "111TYERT456743VBHGTY876DRET678OI";

        var userRepo = Mockito.mock(UserRepository.class);
        var userService = new UserServiceImpl(userRepo, null, null);

        var city = new CityDto();
        city.setName("London");
        city.setCountry("UK");
        city.setUuid("VBFRTEYSDFGDD23423FDSDFD5647DFFD");
        city.setRegion("Greater London");
        city.setId(1L);

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid("IFRTYERT456743VBHGTY876DRET678OI");
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ruyan");
        userDto.setMiddleName("Omen");
        userDto.setMsisdn("375291467890");
        userDto.setEmail("email@gmail.com");
        userDto.setLogin(login);
        userDto.setCity(city);
        userDto.setAvatarName("http://avatars.com/avatar_1.jpg");
        userDto.setAbout("wtf");
        userDto.setCreatedAt(LocalDateTime.now());
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.ACTIVE);
        userDto.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));

        var userDto1 = new UserDto();
        userDto1.setId(2L);
        userDto1.setUuid("111TYERT456743VBHGTY876DRET678OI");
        userDto1.setFirstName("Olg");
        userDto1.setLastName("Ruy");
        userDto1.setMiddleName("Omen");
        userDto1.setMsisdn("375291467890");
        userDto1.setEmail("amail@gmail.com");
        userDto1.setLogin("olg-ruy");
        userDto1.setCity(city);
        userDto1.setAvatarName("http://avatars.com/avatar_1.jpg");
        userDto1.setAbout("wtf");
        userDto1.setCreatedAt(LocalDateTime.now());
        userDto1.setSex(UserDto.Sex.MALE);
        userDto1.setStatus(UserDto.Status.ACTIVE);
        userDto1.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));

        Mockito.when(userRepo.getUserPairByLoginOrUuid(login, targetUuid))
                .thenReturn(Pair.of(userDto, userDto1));
        Mockito.when(userRepo.hasSubscribe(1, 2))
                .thenReturn(true);

        userService.unsubscribe(login, targetUuid);

        Mockito.verify(userRepo, Mockito.times(1))
                .unsubscribe(1, 2);
        Mockito.verify(userRepo, Mockito.times(1))
                .getUserPairByLoginOrUuid(login, targetUuid);
        Mockito.verify(userRepo, Mockito.times(1))
                .hasSubscribe(1, 2);
    }

    @Test
    void unsubscribe_notFoundSubscribe() {
        var login = "olgerd";
        var targetUuid = "111TYERT456743VBHGTY876DRET678OI";
        var userRepo = Mockito.mock(UserRepository.class);
        var userService = new UserServiceImpl(userRepo, null, null);

        var city = new CityDto();
        city.setName("London");
        city.setCountry("UK");
        city.setUuid("VBFRTEYSDFGDD23423FDSDFD5647DFFD");
        city.setRegion("Greater London");
        city.setId(1L);

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid("IFRTYERT456743VBHGTY876DRET678OI");
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ruyan");
        userDto.setMiddleName("Omen");
        userDto.setMsisdn("375291467890");
        userDto.setEmail("email@gmail.com");
        userDto.setLogin(login);
        userDto.setCity(city);
        userDto.setAvatarName("http://avatars.com/avatar_1.jpg");
        userDto.setAbout("wtf");
        userDto.setCreatedAt(LocalDateTime.now());
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.ACTIVE);
        userDto.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));

        var userDto1 = new UserDto();
        userDto1.setId(2L);
        userDto1.setUuid(targetUuid);
        userDto1.setFirstName("Olg");
        userDto1.setLastName("Ruy");
        userDto1.setMiddleName("Omen");
        userDto1.setMsisdn("375291467890");
        userDto1.setEmail("amail@gmail.com");
        userDto1.setLogin("olg-ruy");
        userDto1.setCity(city);
        userDto1.setAvatarName("http://avatars.com/avatar_1.jpg");
        userDto1.setAbout("wtf");
        userDto1.setCreatedAt(LocalDateTime.now());
        userDto1.setSex(UserDto.Sex.MALE);
        userDto1.setStatus(UserDto.Status.ACTIVE);
        userDto1.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));

        Mockito.when(userRepo.getUserPairByLoginOrUuid(login, targetUuid))
                .thenReturn(Pair.of(userDto, userDto1));
        Mockito.when(userRepo.hasSubscribe(1, 2))
                .thenReturn(false);

        assertThrows(NotSubscribedException.class, () -> userService.unsubscribe(login, targetUuid));

        Mockito.verify(userRepo, Mockito.times(1))
                .getUserPairByLoginOrUuid(login, targetUuid);
        Mockito.verify(userRepo, Mockito.times(1))
                .hasSubscribe(1, 2);
    }

    /**
     * Один из users деактивирован.
     */
    @Test
    public void unsubscribe_targetUserDeactivated() {
        var userRepo = Mockito.mock(UserRepository.class);
        var properties = Mockito.mock(PhotoStorageProperties.class);
        var userService = new UserServiceImpl(userRepo, null, properties);

        var bucket = "user-photo";
        var externalHost = "http://localhost:9000/";
        var avatarName = "avatar_1.jpg";
        Mockito.when(properties.getBucket())
                .thenReturn(bucket);
        Mockito.when(properties.getExternalHost())
                .thenReturn(externalHost);

        var login1 = "olgerd";
        var userUuid1 = "123HTUIR324534DDDRTTE234523VRTEE";
        var userUuid2 = "GUTIREDFVCX546785FGHYR56744FRTEW";
        var avatarUrl1 = externalHost + bucket + "/" + userUuid1 + "/" + avatarName;
        var avatarUrl2 = externalHost + bucket + "/" + userUuid2 + "/" + avatarName;

        var city = new CityDto();
        city.setName("London");
        city.setCountry("UK");
        city.setUuid("VBFRTEYSDFGDD23423FDSDFD5647DFFD");
        city.setRegion("Greater London");
        city.setId(1L);

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid(userUuid1);
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ruyan");
        userDto.setMiddleName("Omen");
        userDto.setMsisdn("375291467890");
        userDto.setEmail("email@gmail.com");
        userDto.setLogin(login1);
        userDto.setCity(city);
        userDto.setAvatarName(avatarName);
        userDto.setAvatarUrl(avatarUrl1);
        userDto.setAbout("wtf");
        userDto.setCreatedAt(LocalDateTime.now());
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.ACTIVE);
        userDto.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));

        var userDto1 = new UserDto();
        userDto1.setId(1L);
        userDto1.setUuid(userUuid2);
        userDto1.setFirstName("Olgerd");
        userDto1.setLastName("Ruyan");
        userDto1.setMiddleName("Omen");
        userDto1.setMsisdn("375291467890");
        userDto1.setEmail("email@gmail.com");
        userDto1.setLogin("login");
        userDto1.setCity(city);
        userDto1.setAvatarName(avatarName);
        userDto1.setAvatarUrl(avatarUrl2);
        userDto1.setAbout("wtf");
        userDto1.setCreatedAt(LocalDateTime.now());
        userDto1.setSex(UserDto.Sex.MALE);
        userDto1.setStatus(UserDto.Status.DEACTIVATED);
        userDto1.setDeactivatedAt(LocalDateTime.now());
        userDto1.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));

        var pair = Pair.of(userDto, userDto1);
        Mockito.when(userRepo.getUserPairByLoginOrUuid(login1, userUuid2))
                .thenReturn(pair);

        assertThrows(UserDeactivatedException.class, () -> userService.unsubscribe(login1, userUuid2));

        Mockito.verify(userRepo, Mockito.times(1))
                .getUserPairByLoginOrUuid(login1, userUuid2);
    }

    /**
     * Один из users заблокирован.
     */
    @Test
    public void unsubscribe_targetUserBlocked() {
        var login1 = "olgerd";
        var userUuid2 = "GUTIREDFVCX546785FGHYR56744FRTEW";

        var userRepo = Mockito.mock(UserRepository.class);
        var userService = new UserServiceImpl(userRepo, null, null);

        var city = new CityDto();
        city.setName("London");
        city.setCountry("UK");
        city.setUuid("VBFRTEYSDFGDD23423FDSDFD5647DFFD");
        city.setRegion("Greater London");
        city.setId(1L);

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid("123HTUIR324534DDDRTTE234523VRTEE");
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ruyan");
        userDto.setMiddleName("Omen");
        userDto.setMsisdn("375291467890");
        userDto.setEmail("olgerd");
        userDto.setLogin(login1);
        userDto.setCity(city);
        userDto.setAvatarName("avatar_1.jpg");
        userDto.setAbout("wtf");
        userDto.setCreatedAt(LocalDateTime.now());
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.ACTIVE);
        userDto.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));

        var userDto1 = new UserDto();
        userDto1.setId(2L);
        userDto1.setUuid(userUuid2);
        userDto1.setFirstName("Olgerd");
        userDto1.setLastName("Ruyan");
        userDto1.setMiddleName("Omen");
        userDto1.setMsisdn("375291467890");
        userDto1.setEmail("email@gmail.com");
        userDto1.setLogin("login2");
        userDto1.setCity(city);
        userDto1.setAvatarName("avatar_1.jpg");
        userDto1.setAbout("wtf");
        userDto1.setCreatedAt(LocalDateTime.now());
        userDto1.setSex(UserDto.Sex.MALE);
        userDto1.setStatus(UserDto.Status.BLOCKED);
        userDto1.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));

        var pair = Pair.of(userDto, userDto1);

        Mockito.when(userRepo.getUserPairByLoginOrUuid(login1, userUuid2))
                .thenReturn(pair);

        assertThrows(UserBlockedException.class, () -> userService.unsubscribe(login1, userUuid2));

        Mockito.verify(userRepo, Mockito.times(1))
                .getUserPairByLoginOrUuid(login1, userUuid2);
    }

    /**
     * Найден 1 из двух.
     */
    @Test
    public void unsubscribe_targetUserNotFound() {
        var login1 = "olgerd";
        var userUuid2 = "GUTIREDFVCX546785FGHYR56744FRTEW";

        var userRepo = Mockito.mock(UserRepository.class);
        var userService = new UserServiceImpl(userRepo, null, null);

        var city = new CityDto();
        city.setName("London");
        city.setCountry("UK");
        city.setUuid("VBFRTEYSDFGDD23423FDSDFD5647DFFD");
        city.setRegion("Greater London");
        city.setId(1L);

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid("123HTUIR324534DDDRTTE234523VRTEE");
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ruyan");
        userDto.setMiddleName("Omen");
        userDto.setMsisdn("375291467890");
        userDto.setEmail("email@gmail.com");
        userDto.setLogin(login1);
        userDto.setCity(city);
        userDto.setAvatarName("avatar_1.jpg");
        userDto.setAbout("wtf");
        userDto.setCreatedAt(LocalDateTime.now());
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.ACTIVE);
        userDto.setBirthdayAt(LocalDateTime.of(1993, 12, 30, 4, 0));

        var pair = Pair.of(userDto, (UserDto) null);

        Mockito.when(userRepo.getUserPairByLoginOrUuid(login1, userUuid2))
                .thenReturn(pair);

        assertThrows(UserNotFoundException.class, () -> userService.unsubscribe(login1, userUuid2));

        Mockito.verify(userRepo, Mockito.times(1))
                .getUserPairByLoginOrUuid(login1, userUuid2);
    }
}