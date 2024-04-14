package autum.com.users.api.model.response;

import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Getter
@Setter
public class PublicUserResponse {

    private String uuid;
    private String firstName;
    private String lastName;
    private String middleName;
    private UserResponse.City city;
    private List<UserResponse.Skill> skills;
    private String avatarUrl;
    private String about;
    private String status;
    private String sex;
    private Long subscriptions;
    private Long subscribers;
}