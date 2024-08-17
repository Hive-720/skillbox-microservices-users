package autum.com.users.api.model.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UserShortListResponse {

    @Schema(description = "The total number of users in the database")
    private long totalCount;
    @Schema(description = "List of users")
    private List<ShortUserResponse> users;
}
