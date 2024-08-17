package persistence;

import autum.com.users.business.city.dto.CityDto;
import autum.com.users.business.user.dto.UserDto;
import autum.com.users.business.user.dto.UserListDto;
import autum.com.users.business.user.persistance.UserRepository;
import autum.com.users.infrastructure.mapstruct.Mapper;
import autum.com.users.persistence.city.entity.City;
import autum.com.users.persistence.user.UserRepositoryImpl;
import autum.com.users.persistence.user.entity.Skill;
import autum.com.users.persistence.user.entity.User;
import autum.com.users.persistence.user.repodb.UserRepositoryDb;
import org.apache.commons.lang3.tuple.Pair;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.doNothing;


public class UserRepoTest {

    @Test
    public void getUserWithSubsCount() {
        var uuid = "RTYIO567FDDER235BNJH34353FDERRFT";
        var repo = Mockito.mock(UserRepositoryDb.class);
        var mapper = Mockito.mock(Mapper.class);

        var time = LocalDateTime.now();

        var city = new City();
        city.setId(1L);
        city.setUuid("1234FGTRIOER5678VBNFJDRT4567OPIR");
        city.setName("London");
        city.setRegion("Greater London");
        city.setCountry("UK");

        var skill = new Skill();
        skill.setId(1L);
        skill.setUuid("RTYUIGFHRT23445GGFF23DDFGD353453");
        skill.setName("Java");
        skill.setLevel(9);

        var user = new User();
        user.setId(1L);
        user.setUuid(uuid);
        user.setFirstName("Olgerd");
        user.setLastName("Ryan");
        user.setMiddleName("Oly");
        user.setMsisdn("375291009911");
        user.setEmail("email@gmail.com");
        user.setLogin("login");
        user.setCity(city);
        user.setSkills(List.of(skill));
        user.setAvatarName("image107-65.jpg");
        user.setAbout("wtf");
        user.setCreatedAt(time);
        user.setSex(1);
        user.setStatus(1);
        user.setBirthdayAt(time);
        user.setSubscribers(10L);
        user.setSubscriptions(20L);

        Mockito.when(repo.findByUuidWithSubscrCount(uuid))
                .thenReturn(user);

        var cityDto = new CityDto();
        cityDto.setId(1L);
        cityDto.setUuid("1234FGTRIOER5678VBNFJDRT4567OPIR");
        cityDto.setName("London");
        cityDto.setRegion("Greater London");
        cityDto.setCountry("UK");

        var skillDto = UserDto.SkillDto.builder()
                .id(1L)
                .uuid("RTYUIGFHRT23445GGFF23DDFGD353453")
                .name("Java")
                .level(9)
                .build();

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid(uuid);
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ryan");
        userDto.setMiddleName("Oly");
        userDto.setMsisdn("375291009911");
        userDto.setEmail("email@gmail.com");
        userDto.setLogin("login");
        userDto.setCity(cityDto);
        userDto.setSkills(List.of(skillDto));
        userDto.setAvatarName("https://uprostim.com/image107-65.jpg");
        userDto.setAbout("wtf");
        userDto.setCreatedAt(time);
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.ACTIVE);
        userDto.setBirthdayAt(time);
        userDto.setSubscribers(10L);
        userDto.setSubscriptions(20L);

        Mockito.when(mapper.map(user, UserDto.class))
                .thenReturn(userDto);

        UserRepository userRepository = new UserRepositoryImpl(repo, mapper);

        var result = userRepository.getUserWithSubsCount(uuid);
        assertEquals(userDto, result);

        Mockito.verify(repo, Mockito.times(1))
                .findByUuidWithSubscrCount(uuid);
        Mockito.verify(mapper, Mockito.times(1))
                .map(user, UserDto.class);
    }

    @Test
    public void getUserWithSubsCountByLogin() {
        var login = "login";
        var repo = Mockito.mock(UserRepositoryDb.class);
        var mapper = Mockito.mock(Mapper.class);

        var time = LocalDateTime.now();

        var city = new City();
        city.setId(1L);
        city.setUuid("1234FGTRIOER5678VBNFJDRT4567OPIR");
        city.setName("London");
        city.setRegion("Greater London");
        city.setCountry("UK");

        var skill = new Skill();
        skill.setId(1L);
        skill.setUuid("RTYUIGFHRT23445GGFF23DDFGD353453");
        skill.setName("Java");
        skill.setLevel(9);

        var user = new User();
        user.setId(1L);
        user.setUuid("RTYIO567FDDER235BNJH34353FDERRFT");
        user.setFirstName("Olgerd");
        user.setLastName("Ryan");
        user.setMiddleName("Oly");
        user.setMsisdn("375291009911");
        user.setEmail("email@gmail.com");
        user.setLogin(login);
        user.setCity(city);
        user.setSkills(List.of(skill));
        user.setAvatarName("image107-65.jpg");
        user.setAbout("wtf");
        user.setCreatedAt(time);
        user.setSex(1);
        user.setStatus(1);
        user.setBirthdayAt(time);
        user.setSubscribers(10L);
        user.setSubscriptions(20L);

        Mockito.when(repo.findByLoginWithSubscrCount(login))
                .thenReturn(user);

        var cityDto = new CityDto();
        cityDto.setId(1L);
        cityDto.setUuid("1234FGTRIOER5678VBNFJDRT4567OPIR");
        cityDto.setName("London");
        cityDto.setRegion("Greater London");
        cityDto.setCountry("UK");

        var skillDto = UserDto.SkillDto.builder()
                .id(1L)
                .uuid("RTYUIGFHRT23445GGFF23DDFGD353453")
                .name("Java")
                .level(9)
                .build();

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid("RTYIO567FDDER235BNJH34353FDERRFT");
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ryan");
        userDto.setMiddleName("Oly");
        userDto.setMsisdn("375291009911");
        userDto.setEmail("email@gmail.com");
        userDto.setLogin(login);
        userDto.setCity(cityDto);
        userDto.setSkills(List.of(skillDto));
        userDto.setAvatarName("https://uprostim.com/image107-65.jpg");
        userDto.setAbout("wtf");
        userDto.setCreatedAt(time);
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.ACTIVE);
        userDto.setBirthdayAt(time);
        userDto.setSubscribers(10L);
        userDto.setSubscriptions(20L);

        Mockito.when(mapper.map(user, UserDto.class))
                .thenReturn(userDto);

        UserRepository userRepository = new UserRepositoryImpl(repo, mapper);

        var result = userRepository.getUserWithSubsCountByLogin(login);
        assertEquals(userDto, result);

        Mockito.verify(repo, Mockito.times(1))
                .findByLoginWithSubscrCount(login);
        Mockito.verify(mapper, Mockito.times(1))
                .map(user, UserDto.class);
    }

    @Test
    public void getUser() {
        var uuid = "RTYIO567FDDER235BNJH34353FDERRFT";
        var repo = Mockito.mock(UserRepositoryDb.class);
        var mapper = Mockito.mock(Mapper.class);

        var time = LocalDateTime.now();

        var city = new City();
        city.setId(1L);
        city.setUuid("1234FGTRIOER5678VBNFJDRT4567OPIR");
        city.setName("London");
        city.setRegion("Greater London");
        city.setCountry("UK");

        var skill = new Skill();
        skill.setId(1L);
        skill.setUuid("RTYUIGFHRT23445GGFF23DDFGD353453");
        skill.setName("Java");
        skill.setLevel(9);

        var user = new User();
        user.setId(1L);
        user.setUuid(uuid);
        user.setFirstName("Olgerd");
        user.setLastName("Ryan");
        user.setMiddleName("Oly");
        user.setMsisdn("375291009911");
        user.setEmail("email@gmail.com");
        user.setLogin("login");
        user.setCity(city);
        user.setSkills(List.of(skill));
        user.setAvatarName("image107-65.jpg");
        user.setAbout("wtf");
        user.setCreatedAt(time);
        user.setSex(1);
        user.setStatus(1);
        user.setBirthdayAt(time);

        Mockito.when(repo.findByUuid(uuid))
                .thenReturn(user);

        var cityDto = new CityDto();
        cityDto.setId(1L);
        cityDto.setUuid("1234FGTRIOER5678VBNFJDRT4567OPIR");
        cityDto.setName("London");
        cityDto.setRegion("Greater London");
        cityDto.setCountry("UK");

        var skillDto = UserDto.SkillDto.builder()
                .id(1L)
                .uuid("RTYUIGFHRT23445GGFF23DDFGD353453")
                .name("Java")
                .level(9)
                .build();

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid(uuid);
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ryan");
        userDto.setMiddleName("Oly");
        userDto.setMsisdn("375291009911");
        userDto.setEmail("email@gmail.com");
        userDto.setLogin("login");
        userDto.setCity(cityDto);
        userDto.setSkills(List.of(skillDto));
        userDto.setAvatarName("image107-65.jpg");
        userDto.setAbout("wtf");
        userDto.setCreatedAt(time);
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.ACTIVE);
        userDto.setBirthdayAt(time);

        Mockito.when(mapper.map(user, UserDto.class))
                .thenReturn(userDto);

        var userRepository = new UserRepositoryImpl(repo, mapper);

        var result = userRepository.getUser(uuid);
        assertEquals(userDto, result);

        Mockito.verify(repo, Mockito.times(1))
                .findByUuid(uuid);
        Mockito.verify(mapper, Mockito.times(1))
                .map(user, UserDto.class);
    }

    @Test
    public void getUserByLogin() {
        var login = "login";
        var repo = Mockito.mock(UserRepositoryDb.class);
        var mapper = Mockito.mock(Mapper.class);

        var time = LocalDateTime.now();

        var city = new City();
        city.setId(1L);
        city.setUuid("1234FGTRIOER5678VBNFJDRT4567OPIR");
        city.setName("London");
        city.setRegion("Greater London");
        city.setCountry("UK");

        var skill = new Skill();
        skill.setId(1L);
        skill.setUuid("RTYUIGFHRT23445GGFF23DDFGD353453");
        skill.setName("Java");
        skill.setLevel(9);

        var user = new User();
        user.setId(1L);
        user.setUuid("RTYIO567FDDER235BNJH34353FDERRFT");
        user.setFirstName("Olgerd");
        user.setLastName("Ryan");
        user.setMiddleName("Oly");
        user.setMsisdn("375291009911");
        user.setEmail("email@gmail.com");
        user.setLogin(login);
        user.setCity(city);
        user.setSkills(List.of(skill));
        user.setAvatarName("image107-65.jpg");
        user.setAbout("wtf");
        user.setCreatedAt(time);
        user.setSex(1);
        user.setStatus(1);
        user.setBirthdayAt(time);

        Mockito.when(repo.findByLogin(login))
                .thenReturn(user);

        var cityDto = new CityDto();
        cityDto.setId(1L);
        cityDto.setUuid("1234FGTRIOER5678VBNFJDRT4567OPIR");
        cityDto.setName("London");
        cityDto.setRegion("Greater London");
        cityDto.setCountry("UK");

        var skillDto = UserDto.SkillDto.builder()
                .id(1L)
                .uuid("RTYUIGFHRT23445GGFF23DDFGD353453")
                .name("Java")
                .level(9)
                .build();

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid("RTYIO567FDDER235BNJH34353FDERRFT");
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ryan");
        userDto.setMiddleName("Oly");
        userDto.setMsisdn("375291009911");
        userDto.setEmail("email@gmail.com");
        userDto.setLogin(login);
        userDto.setCity(cityDto);
        userDto.setSkills(List.of(skillDto));
        userDto.setAvatarName("image107-65.jpg");
        userDto.setAbout("wtf");
        userDto.setCreatedAt(time);
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.ACTIVE);
        userDto.setBirthdayAt(time);

        Mockito.when(mapper.map(user, UserDto.class))
                .thenReturn(userDto);

        var userRepository = new UserRepositoryImpl(repo, mapper);

        var result = userRepository.getUserByLogin(login);
        assertEquals(userDto, result);

        Mockito.verify(repo, Mockito.times(1))
                .findByLogin(login);
        Mockito.verify(mapper, Mockito.times(1))
                .map(user, UserDto.class);
    }

    @Test
    public void getUserListByName() {
        var name = "Olgerd Ryan";
        var pageable = PageRequest.of(0, 10);
        var repo = Mockito.mock(UserRepositoryDb.class);
        var mapper = Mockito.mock(Mapper.class);

        var time = LocalDateTime.now();

        var user = new User();
        user.setId(1L);
        user.setUuid("DFGRTUYIOFDER45678VBGF56FGTR4567");
        user.setFirstName("Olgerd");
        user.setLastName("Ryan");
        user.setMiddleName("Oly");
        user.setEmail("email@gmail.com");
        user.setCreatedAt(time);
        user.setSex(1);
        user.setStatus(1);
        user.setBirthdayAt(time);

        var page = new PageImpl<>(List.of(user), pageable, 1);

        var fullTextSearch = "'Olgerd':*&'Ryan':*";

        Mockito.when(repo.findByName(fullTextSearch, pageable))
                .thenReturn(page);

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid("DFGRTUYIOFDER45678VBGF56FGTR4567");
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ryan");
        userDto.setMiddleName("Oly");
        userDto.setEmail("email@gmail.com");
        userDto.setCreatedAt(time);
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.ACTIVE);
        userDto.setBirthdayAt(time);

        Mockito.when(mapper.map(user, UserDto.class))
                .thenReturn(userDto);

        UserRepository userRepository = new UserRepositoryImpl(repo, mapper);

        var result = userRepository.getUserListByName(name, pageable);

        var extended = UserListDto.builder()
                .totalCount(1)
                .users(List.of(userDto))
                .build();
        assertEquals(extended, result);

        Mockito.verify(repo, Mockito.times(1))
                .findByName(fullTextSearch, pageable);
        Mockito.verify(mapper, Mockito.times(1))
                .map(user, UserDto.class);
    }

    @Test
    public void existByLoginOrEmail_true() {
        var login = "login";
        var email = "email@gmail.com";

        var repo = Mockito.mock(UserRepositoryDb.class);

        Mockito.when(repo.existsByLoginOrEmail(login, email))
                .thenReturn(true);

        var userRepository = new UserRepositoryImpl(repo, null);

        var result = userRepository.existsByLoginOrEmail(login, email);
        assertTrue(result);

        Mockito.verify(repo, Mockito.times(1))
                .existsByLoginOrEmail(login, email);
    }

    @Test
    public void existByLoginOrEmail_false() {
        var login = "login";
        var email = "email@gmail.com";

        var repo = Mockito.mock(UserRepositoryDb.class);

        Mockito.when(repo.existsByLoginOrEmail(login, email))
                .thenReturn(false);

        UserRepository userRepository = new UserRepositoryImpl(repo, null);

        var result = userRepository.existsByLoginOrEmail(login, email);
        assertFalse(result);

        Mockito.verify(repo, Mockito.times(1))
                .existsByLoginOrEmail(login, email);
    }

    @Test
    public void saveUser() {
        var repo = Mockito.mock(UserRepositoryDb.class);
        var mapper = Mockito.mock(Mapper.class);

        var time = LocalDateTime.now();

        var userDto = new UserDto();
        userDto.setUuid("DFGRTUYIOFDER45678VBGF56FGTR4567");
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ryan");
        userDto.setMiddleName("Oly");
        userDto.setEmail("email@gmail.com");
        userDto.setCreatedAt(time);
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.ACTIVE);
        userDto.setBirthdayAt(time);

        var user = new User();
        user.setId(1L);
        user.setUuid("DFGRTUYIOFDER45678VBGF56FGTR4567");
        user.setFirstName("Olgerd");
        user.setLastName("Ryan");
        user.setMiddleName("Oly");
        user.setEmail("email@gmail.com");
        user.setCreatedAt(time);
        user.setSex(1);
        user.setStatus(1);
        user.setBirthdayAt(time);

        var savedUser = new User();
        user.setId(1L);
        user.setUuid("DFGRTUYIOFDER45678VBGF56FGTR4567");
        user.setFirstName("Olgerd");
        user.setLastName("Ryan");
        user.setMiddleName("Oly");
        user.setEmail("email@gmail.com");
        user.setCreatedAt(time);
        user.setSex(1);
        user.setStatus(1);
        user.setBirthdayAt(time);

        var savedUserDto = new UserDto();
        savedUserDto.setId(1L);
        savedUserDto.setUuid("DFGRTUYIOFDER45678VBGF56FGTR4567");
        savedUserDto.setFirstName("Olgerd");
        savedUserDto.setLastName("Ryan");
        savedUserDto.setMiddleName("Oly");
        savedUserDto.setEmail("email@gmail.com");
        savedUserDto.setCreatedAt(time);
        savedUserDto.setSex(UserDto.Sex.MALE);
        savedUserDto.setStatus(UserDto.Status.ACTIVE);
        savedUserDto.setBirthdayAt(time);

        Mockito.when(repo.save(user))
                .thenReturn(savedUser);

        Mockito.when(mapper.map(userDto, User.class))
                .thenReturn(user);
        Mockito.when(mapper.map(savedUser, UserDto.class))
                .thenReturn(savedUserDto);

        UserRepository userRepository = new UserRepositoryImpl(repo, mapper);

        var result = userRepository.saveUser(userDto);
        assertEquals(savedUserDto, result);

        Mockito.verify(repo, Mockito.times(1))
                .save(user);
        Mockito.verify(mapper, Mockito.times(1))
                .map(userDto, User.class);
        Mockito.verify(mapper, Mockito.times(1))
                .map(savedUser, UserDto.class);

    }

    @Test
    public void getUserListByLoginOrUuid() {
        var login = "login";
        var uuid2 = "111IGFDR875614CVGFRT897RTYPO89U1";

        var repo = Mockito.mock(UserRepositoryDb.class);
        var mapper = Mockito.mock(Mapper.class);

        var time = LocalDateTime.now();

        var user = new User();
        user.setId(1L);
        user.setUuid("DFGRTUYIOFDER45678VBGF56FGTR4567");
        user.setFirstName("Olgerd");
        user.setLastName("Ryan");
        user.setMiddleName("Oly");
        user.setEmail("email@gmail.com");
        user.setLogin(login);
        user.setCreatedAt(time);
        user.setSex(1);
        user.setStatus(1);
        user.setBirthdayAt(time);

        var user1 = new User();
        user1.setId(2L);
        user1.setUuid(uuid2);
        user1.setFirstName("Olg");
        user1.setLastName("R");
        user1.setMiddleName("Ol");
        user1.setEmail("email123@gmail.com");
        user1.setLogin("login2");
        user1.setCreatedAt(time);
        user1.setSex(1);
        user1.setStatus(1);
        user1.setBirthdayAt(time);

        var userList = List.of(user, user1);

        Mockito.when(repo.findAllByLoginOrUuid(login, uuid2))
                .thenReturn(userList);

        var userDto = new UserDto();
        userDto.setId(1L);
        userDto.setUuid("DFGRTUYIOFDER45678VBGF56FGTR4567");
        userDto.setFirstName("Olgerd");
        userDto.setLastName("Ryan");
        userDto.setMiddleName("Oly");
        userDto.setEmail("email@gmail.com");
        userDto.setCreatedAt(time);
        userDto.setSex(UserDto.Sex.MALE);
        userDto.setStatus(UserDto.Status.ACTIVE);
        userDto.setBirthdayAt(time);

        var user1Dto = new UserDto();
        user1Dto.setId(2L);
        user1Dto.setUuid("111RTUYIOFDER45678VBGF56FGTR4567");
        user1Dto.setFirstName("Olg");
        user1Dto.setLastName("R");
        user1Dto.setMiddleName("Ol");
        user1Dto.setEmail("email123@gmail.com");
        user1Dto.setCreatedAt(time);
        user1Dto.setSex(UserDto.Sex.MALE);
        user1Dto.setStatus(UserDto.Status.ACTIVE);
        user1Dto.setBirthdayAt(time);

        Mockito.when(mapper.map(user, UserDto.class))
                .thenReturn(userDto);
        Mockito.when(mapper.map(user1, UserDto.class))
                .thenReturn(user1Dto);

        var expectedResult = Pair.of(userDto, user1Dto);

        var userRepository = new UserRepositoryImpl(repo, mapper);
        var result = userRepository.getUserPairByLoginOrUuid(login, uuid2);
        assertEquals(expectedResult, result);

        Mockito.verify(repo, Mockito.times(1))
                .findAllByLoginOrUuid(login, uuid2);
        Mockito.verify(mapper, Mockito.times(1))
                .map(user, UserDto.class);
        Mockito.verify(mapper, Mockito.times(1))
                .map(user1, UserDto.class);
    }

    @Test
    public void getSubscriptions() {
        var userId = 1L;
        var pageable = PageRequest.of(0, 10);

        var repo = Mockito.mock(UserRepositoryDb.class);
        var mapper = Mockito.mock(Mapper.class);
        var userRepository = new UserRepositoryImpl(repo, mapper);

        var user1 = new User();
        user1.setId(2L);
        user1.setUuid("DFGRTUYIOFDER45678VBGF56FGTR4567");
        user1.setFirstName("Olgerd");
        user1.setLastName("Ryan");
        user1.setMiddleName("Oly");
        user1.setEmail("email@gmail.com");
        user1.setLogin("login");
        user1.setCreatedAt(LocalDateTime.of(1980, 12, 12, 10, 15));
        user1.setSex(1);
        user1.setStatus(1);
        user1.setBirthdayAt(LocalDateTime.of(1980, 12, 12, 10, 15));

        var user2 = new User();
        user2.setId(3L);
        user2.setUuid("111RTUYIOFDER45678VBGF56FGTR4564");
        user2.setFirstName("Olg");
        user2.setLastName("R");
        user2.setMiddleName("Ol");
        user2.setEmail("email123@gmail.com");
        user2.setLogin("login2");
        user2.setCreatedAt(LocalDateTime.of(1980, 12, 12, 10, 15));
        user2.setSex(1);
        user2.setStatus(1);
        user2.setBirthdayAt(LocalDateTime.of(1980, 12, 12, 10, 15));

        var userDto1 = new UserDto();
        userDto1.setId(2L);
        userDto1.setUuid("DFGRTUYIOFDER45678VBGF56FGTR4567");
        userDto1.setFirstName("Olgerd");
        userDto1.setLastName("Ryan");
        userDto1.setMiddleName("Oly");
        userDto1.setEmail("email@gmail.com");
        userDto1.setLogin("login");
        userDto1.setCreatedAt(LocalDateTime.of(1980, 12, 12, 10, 15));
        userDto1.setSex(UserDto.Sex.MALE);
        userDto1.setStatus(UserDto.Status.ACTIVE);
        userDto1.setBirthdayAt(LocalDateTime.of(1980, 12, 12, 10, 15));

        var userDto2 = new UserDto();
        userDto2.setId(3L);
        userDto2.setUuid("111RTUYIOFDER45678VBGF56FGTR4564");
        userDto2.setFirstName("Olg");
        userDto2.setLastName("R");
        userDto2.setMiddleName("Ol");
        userDto2.setEmail("email123@gmail.com");
        userDto2.setLogin("login2");
        userDto2.setCreatedAt(LocalDateTime.of(1980, 12, 12, 10, 15));
        userDto2.setSex(UserDto.Sex.MALE);
        userDto2.setStatus(UserDto.Status.ACTIVE);
        userDto2.setBirthdayAt(LocalDateTime.of(1980, 12, 12, 10, 15));

        var page = new PageImpl<>(List.of(user1, user2), pageable, 2);

        Mockito.when(repo.findAllSubscription(userId, pageable))
                .thenReturn(page);
        Mockito.when(mapper.map(user1, UserDto.class))
                .thenReturn(userDto1);
        Mockito.when(mapper.map(user2, UserDto.class))
                .thenReturn(userDto2);

        var listDto = List.of(userDto1, userDto2);

        var expectedUserListDot = UserListDto.builder().totalCount(2).users(listDto).build();

        var result = userRepository.getSubscriptions(userId, pageable);
        assertEquals(expectedUserListDot, result);

        Mockito.verify(repo, Mockito.times(1))
                .findAllSubscription(userId, pageable);
        Mockito.verify(mapper, Mockito.times(1))
                .map(user2, UserDto.class);
        Mockito.verify(mapper, Mockito.times(1))
                .map(user2, UserDto.class);
    }

    @Test
    public void getSubscribers() {
        var userId = 1L;
        var pageable = PageRequest.of(0, 10);

        var repo = Mockito.mock(UserRepositoryDb.class);
        var mapper = Mockito.mock(Mapper.class);
        var userRepository = new UserRepositoryImpl(repo, mapper);

        var user1 = new User();
        user1.setId(2L);
        user1.setUuid("DFGRTUYIOFDER45678VBGF56FGTR4567");
        user1.setFirstName("Olgerd");
        user1.setLastName("Ryan");
        user1.setMiddleName("Oly");
        user1.setEmail("email@gmail.com");
        user1.setLogin("login");
        user1.setCreatedAt(LocalDateTime.of(1980, 12, 12, 10, 15));
        user1.setSex(1);
        user1.setStatus(1);
        user1.setBirthdayAt(LocalDateTime.of(1980, 12, 12, 10, 15));

        var user2 = new User();
        user2.setId(3L);
        user2.setUuid("111RTUYIOFDER45678VBGF56FGTR4564");
        user2.setFirstName("Olg");
        user2.setLastName("R");
        user2.setMiddleName("Ol");
        user2.setEmail("email123@gmail.com");
        user2.setLogin("login2");
        user2.setCreatedAt(LocalDateTime.of(1980, 12, 12, 10, 15));
        user2.setSex(1);
        user2.setStatus(1);
        user2.setBirthdayAt(LocalDateTime.of(1980, 12, 12, 10, 15));

        var userDto1 = new UserDto();
        userDto1.setId(2L);
        userDto1.setUuid("DFGRTUYIOFDER45678VBGF56FGTR4567");
        userDto1.setFirstName("Olgerd");
        userDto1.setLastName("Ryan");
        userDto1.setMiddleName("Oly");
        userDto1.setEmail("email@gmail.com");
        userDto1.setLogin("login");
        userDto1.setCreatedAt(LocalDateTime.of(1980, 12, 12, 10, 15));
        userDto1.setSex(UserDto.Sex.MALE);
        userDto1.setStatus(UserDto.Status.ACTIVE);
        userDto1.setBirthdayAt(LocalDateTime.of(1980, 12, 12, 10, 15));

        var userDto2 = new UserDto();
        userDto2.setId(3L);
        userDto2.setUuid("111RTUYIOFDER45678VBGF56FGTR4564");
        userDto2.setFirstName("Olg");
        userDto2.setLastName("R");
        userDto2.setMiddleName("Ol");
        userDto2.setEmail("email123@gmail.com");
        userDto2.setLogin("login2");
        userDto2.setCreatedAt(LocalDateTime.of(1980, 12, 12, 10, 15));
        userDto2.setSex(UserDto.Sex.MALE);
        userDto2.setStatus(UserDto.Status.ACTIVE);
        userDto2.setBirthdayAt(LocalDateTime.of(1980, 12, 12, 10, 15));

        var page = new PageImpl<>(List.of(user1, user2), pageable, 2);

        Mockito.when(repo.findAllSubscriber(userId, pageable))
                .thenReturn(page);
        Mockito.when(mapper.map(user1, UserDto.class))
                .thenReturn(userDto1);
        Mockito.when(mapper.map(user2, UserDto.class))
                .thenReturn(userDto2);

        var listDto = List.of(userDto1, userDto2);

        var expectedUserListDot = UserListDto.builder().totalCount(2).users(listDto).build();

        var result = userRepository.getSubscribers(userId, pageable);
        assertEquals(expectedUserListDot, result);

        Mockito.verify(repo, Mockito.times(1))
                .findAllSubscriber(userId, pageable);
        Mockito.verify(mapper, Mockito.times(1))
                .map(user2, UserDto.class);
        Mockito.verify(mapper, Mockito.times(1))
                .map(user2, UserDto.class);
    }

    @Test
    public void hasSubscribe_true() {
        var srcId = 1;
        var dstId = 2;
        var repo = Mockito.mock(UserRepositoryDb.class);

        var subscriptionRepository = new UserRepositoryImpl(repo, null);

        Mockito.when(repo.hasSubscribe(srcId, dstId))
                .thenReturn(true);

        var result = subscriptionRepository.hasSubscribe(srcId, dstId);
        assertTrue(result);

        Mockito.verify(repo, Mockito.times(1))
                .hasSubscribe(srcId, dstId);
    }

    @Test
    public void hasSubscribe_false() {
        var srcId = 1;
        var dstId = 2;
        var repo = Mockito.mock(UserRepositoryDb.class);

        var subscriptionRepository = new UserRepositoryImpl(repo, null);

        Mockito.when(repo.hasSubscribe(srcId, dstId))
                .thenReturn(false);

        var result = subscriptionRepository.hasSubscribe(srcId, dstId);
        assertFalse(result);

        Mockito.verify(repo, Mockito.times(1))
                .hasSubscribe(srcId, dstId);
    }

    @Test
    public void subscribe() {
        var srcId = 1;
        var dstId = 2;
        var repo = Mockito.mock(UserRepositoryDb.class);

        var subscriptionRepository = new UserRepositoryImpl(repo, null);

        doNothing().when(repo).subscribe(srcId, dstId);

        subscriptionRepository.subscribe(srcId, dstId);

        Mockito.verify(repo, Mockito.times(1))
                .subscribe(srcId, dstId);
    }

    @Test
    public void unsubscribe() {
        var srcId = 1;
        var dstId = 2;
        var repo = Mockito.mock(UserRepositoryDb.class);

        var subscriptionRepository = new UserRepositoryImpl(repo, null);

        doNothing().when(repo).unsubscribe(srcId, dstId);

        subscriptionRepository.unsubscribe(srcId, dstId);

        Mockito.verify(repo, Mockito.times(1))
                .unsubscribe(srcId, dstId);
    }

}