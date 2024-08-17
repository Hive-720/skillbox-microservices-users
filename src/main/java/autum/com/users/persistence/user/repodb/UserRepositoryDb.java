package autum.com.users.persistence.user.repodb;

import autum.com.users.persistence.user.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;


@Repository
public interface UserRepositoryDb extends PagingAndSortingRepository<User, Long> {

    @Query(value = "SELECT u.*, " +
            "(SELECT COUNT(*) AS subscribers FROM subscriptions subs WHERE u.id = subs.to_user_id), " +
            "(SELECT COUNT(*) AS subscriptions FROM subscriptions subs WHERE u.id = subs.user_id) " +
            "FROM users u " +
            "WHERE u.uuid = :uuid AND u.status <> 3", nativeQuery = true)
    User findByUuidWithSubscrCount(String uuid);

    @Query(value = "SELECT u.*, " +
            "(SELECT COUNT(*) AS subscribers FROM subscriptions subs WHERE u.id = subs.to_user_id), " +
            "(SELECT COUNT(*) AS subscriptions FROM subscriptions subs WHERE u.id = subs.user_id) " +
            "FROM users u " +
            "WHERE u.login = :login AND u.status <> 3", nativeQuery = true)
    User findByLoginWithSubscrCount(String login);

    //TODO скрыть удаленных
    @Query(value = "SELECT * FROM users WHERE " +
            "to_tsvector('simple', first_name) || to_tsvector('simple', last_name) @@ to_tsquery('simple', :name)",
            nativeQuery = true)
    Page<User> findByName(String name, Pageable pageable);

    //TODO удаленные пользователи не должны учитываться
    User findByUuid(String uuid);

    //TODO удаленные пользователи не должны учитываться
    User findByLogin(String login);

    //TODO удаленные пользователи не должны учитываться
    boolean existsByLoginOrEmail(String login, String email);

    //TODO удаленные пользователи не должны учитываться
    List<User> findAllByLoginOrUuid(String login, String uuid);

    @Query(value = "SELECT u.* " +
            "FROM subscriptions AS s " +
            "LEFT JOIN users AS u ON s.to_user_id = u.id " +
            "WHERE s.user_id = :userId ", nativeQuery = true)
    Page<User> findAllSubscription(Long userId, Pageable pageable);

    @Query(value = "SELECT u.* " +
            "FROM subscriptions AS s " +
            "LEFT JOIN users AS u ON s.user_id = u.id " +
            "WHERE s.to_user_id = :userId ", nativeQuery = true)
    Page<User> findAllSubscriber(Long userId, Pageable pageable);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO subscriptions (user_id, to_user_id) VALUES (:id, :targetId)", nativeQuery = true)
    void subscribe(long id, long targetId);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM subscriptions WHERE user_id = :id AND to_user_id = :targetId", nativeQuery = true)
    void unsubscribe(long id, long targetId);

    @Query(value = "SELECT true FROM subscriptions WHERE user_id = :id AND to_user_id = :targetId", nativeQuery = true)
    Boolean hasSubscribe(long id, long targetId);
}