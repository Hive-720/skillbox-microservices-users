package autum.com.users.business.user;

import autum.com.users.business.user.dto.CreateUserDto;
import autum.com.users.business.user.dto.UpdateUserDto;
import autum.com.users.business.user.dto.UserDto;
import autum.com.users.business.user.dto.UserListDto;
import org.springframework.data.domain.Pageable;
import org.apache.commons.lang3.tuple.Pair;
import org.springframework.web.multipart.MultipartFile;


public interface UserService {

    UserDto getUserWithCount(String uuid);

    UserDto getUserWithCountByLogin(String login);

    UserDto getUser(String uuid);

    UserListDto getUserListByName(String name, Pageable pageable);

    void createUser(CreateUserDto dto);

    void updateUser(UpdateUserDto dto, String uuid);

    void updateUserByLogin(UpdateUserDto dto, String login);

    void deactivateUser(String uuid);

    void deactivateUserByLogin(String login);

    void addAvatarByLogin(String login, MultipartFile image);

    void deleteAvatar(String userUuid);

    void deleteAvatarByLogin(String login);

    UserListDto getSubscribers(String uuid, Pageable pageable);

    UserListDto getSubscriptions(String uuid, Pageable pageable);

    void subscribe(String login, String targetUuid);

    void unsubscribe(String login, String targetUuid);
}