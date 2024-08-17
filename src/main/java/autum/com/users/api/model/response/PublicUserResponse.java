package autum.com.users.api.model.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Getter
@Setter
public class PublicUserResponse {

    @Schema(description = "Public user ID")
    private String uuid;
    @Schema(description = "First name")
    private String firstName;
    @Schema(description = "Last name")
    private String lastName;
    @Schema(description = "Middle name")
    private String middleName;
    @Schema(description = "City")
    private UserResponse.City city;
    @Schema(description = "List of skills")
    private List<UserResponse.Skill> skills;
    @Schema(description = "The URL of the avatar")
    private String avatarUrl;
    @Schema(description = "User Description")
    private String about;
    @Schema(description = "Account Status")
    private String status;
    @Schema(description = "Gender")
    private String sex;
    @Schema(description = "Number of subscriptions")
    private Long subscriptions;
    @Schema(description = "Number of subscribers")
    private Long subscribers;
}