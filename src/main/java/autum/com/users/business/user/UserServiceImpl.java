package autum.com.users.business.user;

import autum.com.users.business.user.exception.AlreadySubscribedException;
import autum.com.users.business.user.exception.NotSubscribedException;
import autum.com.users.business.user.exception.SubscribeYourselfException;
import autum.com.users.business.user.dto.CreateUserDto;
import autum.com.users.business.user.dto.UpdateUserDto;
import autum.com.users.business.user.dto.UserDto;
import autum.com.users.business.user.dto.UserListDto;
import autum.com.users.business.user.exception.UserAlreadyExistsException;
import autum.com.users.business.user.exception.UserBlockedException;
import autum.com.users.business.user.exception.UserDeactivatedException;
import autum.com.users.business.user.exception.UserNotFoundException;
import autum.com.users.business.user.persistance.PhotoStorageRepository;
import autum.com.users.business.user.persistance.UserRepository;
import autum.com.users.properties.PhotoStorageProperties;
import autum.com.users.utils.DateUtil;
import autum.com.users.utils.Generator;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.apache.commons.lang3.tuple.Pair;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


import javax.transaction.Transactional;
import java.io.File;
import java.io.IOException;

import static autum.com.users.business.user.dto.UserDto.Status.BLOCKED;
import static autum.com.users.business.user.dto.UserDto.Status.DEACTIVATED;

@Service
@AllArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepo;
    private final PhotoStorageRepository photoStorage;
    private final PhotoStorageProperties properties;

    private static final String EXTENSION = ".jpeg";

    @Override
    public UserDto getUserWithCount(String uuid) {
        var dto = userRepo.getUserWithSubsCount(uuid);
        checkUser(dto);
        initAvatarUrl(dto);
        return dto;
    }

    @Override
    public UserDto getUserWithCountByLogin(String login) {
        var dto = userRepo.getUserWithSubsCountByLogin(login);
        checkUser(dto);
        initAvatarUrl(dto);
        return dto;
    }

    @Override
    public UserDto getUser(String uuid) {
        var user = userRepo.getUser(uuid);
        checkUser(user);
        return user;
    }

    @Override
    public UserListDto getUserListByName(String name, Pageable pageable) {
        var list = userRepo.getUserListByName(name, pageable);
        initAvatarUrlForList(list);
        return list;
    }

    private void initAvatarUrlForList(UserListDto dto) {
        dto.getUsers().forEach(this::initAvatarUrl);
    }

    @Override
    public void createUser(CreateUserDto dto) {
        if (!userRepo.existsByLoginOrEmail(dto.getLogin(), dto.getEmail())) {
            var user = new UserDto(dto);
            user = userRepo.saveUser(user);
            log.trace("User has been created with the uuid={}", user.getUuid());
        } else {
            throw new UserAlreadyExistsException();
        }
    }

    @Override
    public void updateUser(UpdateUserDto dto, String uuid) {
        var user = userRepo.getUser(uuid);
        checkAndUpdateUser(dto, user);
    }

    @Override
    public void updateUserByLogin(UpdateUserDto dto, String login) {
        var user = userRepo.getUserByLogin(login);
        checkAndUpdateUser(dto, user);
    }

    private void checkAndUpdateUser(UpdateUserDto dto, UserDto user) {
        checkUser(user);
        if (dto.getFirstName() != null) {
            user.setFirstName(dto.getFirstName());
        }
        if (dto.getLastName() != null) {
            user.setLastName(dto.getLastName());
        }
        if (dto.getMiddleName() != null) {
            user.setMiddleName(dto.getMiddleName());
        }
        if (dto.getAbout() != null) {
            user.setAbout(dto.getAbout());
        }
        if (dto.getBirthdayAt() != null) {
            user.setBirthdayAt(dto.getBirthdayAt());
        }
        if (dto.getSex() != null) {
            user.setSex(dto.getSex());
        }
        userRepo.saveUser(user);
    }

    @Override
    public void deactivateUser(String uuid) {
        var user = userRepo.getUser(uuid);
        checkAndDeactivateUser(user);
    }

    @Override
    public void deactivateUserByLogin(String login) {
        var user = userRepo.getUserByLogin(login);
        checkAndDeactivateUser(user);
    }

    private void checkAndDeactivateUser(UserDto user) {
        checkUser(user);
        user.setStatus(DEACTIVATED);
        user.setDeactivatedAt(DateUtil.getLocalDateTimeUTCNow());
        userRepo.saveUser(user);
    }

    //TODO проверить пересохранение на то же самое имя
    @Transactional
    @Override
    public void addAvatarByLogin(String login, MultipartFile image) {
        UserDto dto = userRepo.getUserByLogin(login);
        checkUser(dto);
        if (dto.getAvatarName() == null) {
            dto.setAvatarName(Generator.generateUUID() + EXTENSION);
            dto = userRepo.saveUser(dto);
        }
        try {
            var tempFile = File.createTempFile("temp", EXTENSION);
            image.transferTo(tempFile);
            var path = dto.getUuid() + "/" + dto.getAvatarName();
            photoStorage.put(path, tempFile);
            tempFile.deleteOnExit();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteAvatar(String userUuid) {
        var dto = userRepo.getUser(userUuid);
        checkUserAndDeleteAvatar(dto);
    }

    @Override
    public void deleteAvatarByLogin(String login) {
        var dto = userRepo.getUserByLogin(login);
        checkUserAndDeleteAvatar(dto);
    }

    @Transactional
    protected void checkUserAndDeleteAvatar(UserDto user) {
        checkUser(user);
        var avatarName = user.getAvatarName();
        user.setAvatarName(null);
        user = userRepo.saveUser(user);
        photoStorage.delete(user.getUuid() + "/" + avatarName);
    }

    @Override
    public UserListDto getSubscribers(String uuid, Pageable pageable) {
        var user = userRepo.getUser(uuid);
        var subscribers = userRepo.getSubscribers(user.getId(), pageable);
        subscribers.getUsers().forEach(this::initAvatarUrl);
        return subscribers;
    }

    @Override
    public UserListDto getSubscriptions(String uuid, Pageable pageable) {
        var user = userRepo.getUser(uuid);
        var subscriptions = userRepo.getSubscriptions(user.getId(), pageable);
        subscriptions.getUsers().forEach(this::initAvatarUrl);
        return subscriptions;
    }

    @Override
    public void subscribe(String login, String targetUuid) {
        var pair = getActivePairUserByLoginOrUuid(login, targetUuid);
        var user = pair.getLeft();
        var targetUser = pair.getRight();
        checkYourselfSubscr(login, targetUser.getLogin());
        if (userRepo.hasSubscribe(user.getId(), targetUser.getId())) {
            throw new AlreadySubscribedException();
        }
        userRepo.subscribe(user.getId(), targetUser.getId());
    }

    @Override
    public void unsubscribe(String login, String targetUuid) {
        var pair = getActivePairUserByLoginOrUuid(login, targetUuid);
        var user = pair.getLeft();
        var targetUser = pair.getRight();
        checkYourselfSubscr(login, targetUser.getLogin());
        if (!userRepo.hasSubscribe(user.getId(), targetUser.getId())) {
            throw new NotSubscribedException();
        }
        userRepo.unsubscribe(user.getId(), targetUser.getId());
    }

    private void checkYourselfSubscr(String login, String targetLogin) {
        if(targetLogin.equals(login)) {
            throw new SubscribeYourselfException();
        }
    }

    private Pair<UserDto, UserDto> getActivePairUserByLoginOrUuid(String login, String uuid) {
        var pair = userRepo.getUserPairByLoginOrUuid(login, uuid);
        checkUser(pair.getLeft());
        checkUser(pair.getRight());
        return pair;
    }

    private void initAvatarUrl(UserDto user) {
        if (user.getAvatarName() != null) {
            var path = properties.getBucket() + "/" + user.getUuid() + "/" + user.getAvatarName();
            //TODO если пользователь из списка заблокирован/деактивирован необходимо заменить avatar_url на (X_X)
            user.setAvatarUrl(properties.getExternalHost() + path);
        }
    }

    private void checkUser(UserDto user) {
        if (user == null) {
            throw new UserNotFoundException();
        } else if (user.getStatus() == BLOCKED) {
            throw new UserBlockedException(user.getFirstName(), user.getLastName());
        } else if (user.getStatus() == DEACTIVATED) {
            throw new UserDeactivatedException(user.getFirstName(), user.getLastName());
        }
    }
}