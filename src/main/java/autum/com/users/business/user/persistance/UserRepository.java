package autum.com.users.business.user.persistance;

import autum.com.users.business.user.dto.UserDto;
import autum.com.users.business.user.dto.UserListDto;
import org.springframework.data.domain.Pageable;
import org.apache.commons.lang3.tuple.Pair;


public interface UserRepository {

    UserDto getUser(String uuid);

    UserDto getUserByLogin(String login);

    boolean existsByLoginOrEmail(String login, String email);

    UserListDto getUserListByName(String name, Pageable pageable);

    UserDto getUserWithSubsCount(String uuid);

    UserDto getUserWithSubsCountByLogin(String login);

    UserDto saveUser(UserDto dto);

    /**
     * @return pair, left -> login, right -> uuid
     */
    Pair<UserDto, UserDto> getUserPairByLoginOrUuid(String login, String uuid);

    UserListDto getSubscriptions(Long userId, Pageable pageable);

    UserListDto getSubscribers(Long userId, Pageable pageable);

    boolean hasSubscribe(long id, long targetId);

    void subscribe(long id, long targetId);

    void unsubscribe(long id, long targetId);
}