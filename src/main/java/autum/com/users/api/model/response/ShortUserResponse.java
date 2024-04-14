package autum.com.users.api.model.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ShortUserResponse {

    private String uuid;
    private String firstName;
    private String lastName;
    private String avatarUrl;
}