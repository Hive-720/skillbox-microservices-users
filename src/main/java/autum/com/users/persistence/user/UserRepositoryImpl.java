package autum.com.users.persistence.user;

import autum.com.users.business.user.dto.UserDto;
import autum.com.users.business.user.dto.UserListDto;
import autum.com.users.business.user.persistance.UserRepository;
import autum.com.users.infrastructure.mapstruct.Mapper;
import autum.com.users.persistence.user.entity.User;
import autum.com.users.persistence.user.repodb.UserRepositoryDb;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.apache.commons.lang3.tuple.Pair;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.Optional;
import java.util.stream.Collectors;


@Component
@AllArgsConstructor
public class UserRepositoryImpl implements UserRepository {

    private final UserRepositoryDb repositoryDb;
    private final Mapper mapper;


    @Override
    public UserDto getUserWithSubsCount(String uuid) {
        var user = repositoryDb.findByUuidWithSubscrCount(uuid);
        return mapper.map(user, UserDto.class);
    }

    @Override
    public UserDto getUserWithSubsCountByLogin(String login) {
        var user = repositoryDb.findByLoginWithSubscrCount(login);
        return mapper.map(user, UserDto.class);
    }

    @Override
    public UserDto getUser(String uuid) {
        var user = repositoryDb.findByUuid(uuid);
        return mapper.map(user, UserDto.class);
    }

    @Override
    public UserDto getUserByLogin(String login) {
        var user = repositoryDb.findByLogin(login);
        return mapper.map(user, UserDto.class);
    }

    @Override
    public boolean existsByLoginOrEmail(String login, String email) {
        return repositoryDb.existsByLoginOrEmail(login, email);
    }

    @Override
    public UserListDto getUserListByName(String name, Pageable pageable) {
        var fullTextSearch = preparationFullTextSearch(name);
        var page = repositoryDb.findByName(fullTextSearch, pageable);
        return toUserListDto(page);
    }

    private String preparationFullTextSearch(String text) {
        StringBuilder result = new StringBuilder();
        for (String str : text.split("[ ,;._]")) {
            result.append("'").append(str.replace("'", "\\'")).append("':*&");
        }
        return result.toString().replaceAll("&$", "");
    }

    @Override
    public UserDto saveUser(UserDto dto) {
        var user = mapper.map(dto, User.class);
        var savedUser = repositoryDb.save(user);
        return mapper.map(savedUser, UserDto.class);
    }

    @Override
    public Pair<UserDto, UserDto> getUserPairByLoginOrUuid(String login, String uuid) {
        return repositoryDb.findAllByLoginOrUuid(login, uuid).stream()
                .sorted(Comparator.comparing(user -> !user.getLogin().equals(login)))
                .map(user -> mapper.map(user, UserDto.class))
                .collect(Collectors.collectingAndThen(Collectors.toList(), l -> Pair.of(l.get(0), l.get(1)))); //TODO если придет 1 элемент?
    }

    @Override
    public UserListDto getSubscriptions(Long userId, Pageable pageable) {
        var page = repositoryDb.findAllSubscription(userId, pageable);
        return toUserListDto(page);
    }

    @Override
    public UserListDto getSubscribers(Long userId, Pageable pageable) {
        var page = repositoryDb.findAllSubscriber(userId, pageable);
        return toUserListDto(page);
    }

    //TODO возможно подойдет маппер
    private UserListDto toUserListDto(Page<User> page) {
        return UserListDto.builder()
                .totalCount(page.getTotalElements())
                .users(page.get()
                        .map(user -> mapper.map(user, UserDto.class))
                        .collect(Collectors.toList())
                )
                .build();
    }

    @Override
    public boolean hasSubscribe(long srcId, long dstId) {
        return Optional.ofNullable(repositoryDb.hasSubscribe(srcId, dstId))
                .orElse(false);
    }

    @Override
    public void subscribe(long id, long targetId) {
        repositoryDb.subscribe(id, targetId);
    }

    @Override
    public void unsubscribe(long srcId, long dstId) {
        repositoryDb.unsubscribe(srcId, dstId);
    }
}