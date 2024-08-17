package autum.com.users.api.model.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.List;

@Getter
@Setter
public class UserResponse {

    @Schema(description = "Public user ID")
    private String uuid;
    @Schema(description = "First name")
    private String firstName;
    @Schema(description = "Last name")
    private String lastName;
    @Schema(description = "Middle name")
    private String middleName;
    private String msisdn;
    private String email;
    private String login;
    private City city;
    private List<Skill> skills;
    @Schema(description = "The URL of the avatar")
    private String avatarUrl;
    @Schema(description = "User Description")
    private String about;
    private Long createdAt;
    @Schema(description = "Account Status")
    private String status;
    @Schema(description = "Gender")
    private String sex;
    private Long birthdayAt;
    @Schema(description = "Number of subscriptions")
    private Long subscriptions;
    @Schema(description = "Number of subscribers")
    private Long subscribers;


    @Getter
    @Setter
    public static class City {
        private String uuid;
        private String name;
        private String region;
        private String country;
    }

    @Getter
    @Setter
    public static class Skill {
        private String uuid;
        private String name;
        private Integer level;
    }
}