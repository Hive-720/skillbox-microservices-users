package autum.com.users.business.user;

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
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


import javax.transaction.Transactional;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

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
    public UserDto getUserWithCount(String identifier) {
        var dto = userRepo.getUserWithSubsCount(identifier);
        checkUser(dto);
        initAvatarUrl(dto);
        return dto;
    }

    @Override
    public UserDto getUser(String identifier) {
        var user = userRepo.getUser(identifier);
        checkUser(user);
        return user;
    }

    @Override
    public UserListDto getUserListByName(String name, Pageable pageable) {
        var list = userRepo.getUserListByName(name, pageable);
        initAvatarUrlForList(list);
        return userRepo.getUserListByName(name, pageable);
    }

    private void initAvatarUrlForList(UserListDto dto) {
        dto.getUsers().forEach(this::initAvatarUrl);
    }

    @Override
    public void createUser(CreateUserDto dto) {
        if (!userRepo.existsByEmail(dto.getEmail())) {
            var user = new UserDto(dto);
            user = userRepo.saveUser(user);
            log.trace("User has been created with the uuid={}", user.getIdentifier());
        } else {
            throw new UserAlreadyExistsException();
        }
    }

    @Override
    public void updateUser(UpdateUserDto dto, String identifier) {
        var user = userRepo.getUser(identifier);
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
    public void deactivateUser(String identifier) {
        var user = userRepo.getUser(identifier);
        checkUser(user);
        user.setStatus(DEACTIVATED);
        user.setDeactivatedAt(DateUtil.getLocalDateTimeUTCNow());
        userRepo.saveUser(user);
    }

    @Override
    public List<UserDto> getActiveUserList(Set<String> identifiers) {
        var list = userRepo.getUserListByIdentifier(identifiers);
        if (list.size() < identifiers.size()) {
            throw new UserNotFoundException();
        }
        for (UserDto user : list) {
            checkUser(user);
        }
        return list;
    }

    //TODO проверить пересохранение на то же самое имя
    @Transactional
    @Override
    public void addAvatar(String userUuid, MultipartFile mf) {
        UserDto dto = userRepo.getUser(userUuid);
        checkUser(dto);
        if (dto.getAvatarName() == null) {
            dto.setAvatarName(Generator.generateUUID() + EXTENSION);
            dto = userRepo.saveUser(dto);
        }
        try {
            var tempFile = File.createTempFile("temp", EXTENSION);
            mf.transferTo(tempFile);
            var path = dto.getIdentifier() + "/" + dto.getAvatarName();
            photoStorage.put(path, tempFile);
            tempFile.deleteOnExit();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Transactional
    @Override
    public void deleteAvatar(String userUuid) {
        var dto = userRepo.getUser(userUuid);
        checkUser(dto);
        var avatarName = dto.getAvatarName();
        dto.setAvatarName(null);
        dto = userRepo.saveUser(dto);
        photoStorage.delete(dto.getIdentifier() + "/" + avatarName);
    }

    private void initAvatarUrl(UserDto dto) {
        if (dto.getAvatarName() != null) {
            var path = properties.getBucket() + "/" + dto.getIdentifier() + "/" + dto.getAvatarName();
            dto.setAvatarUrl(properties.getExternalHost() + path);
        }
    }

    public void checkUser(UserDto user) {
        if (user == null) {
            throw new UserNotFoundException();
        } else if (user.getStatus() == BLOCKED) {
            throw new UserBlockedException(user.getFirstName(), user.getLastName());
        } else if (user.getStatus() == DEACTIVATED) {
            throw new UserDeactivatedException(user.getFirstName(), user.getLastName());
        }
    }
}