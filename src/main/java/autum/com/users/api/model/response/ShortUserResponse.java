package autum.com.users.api.model.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ShortUserResponse {

    @Schema(description = "Public user ID")
    private String uuid;
    @Schema(description = "First name")
    private String firstName;
    @Schema(description = "Last name")
    private String lastName;
    @Schema(description = "The URL of the avatar")
    private String avatarUrl;
}