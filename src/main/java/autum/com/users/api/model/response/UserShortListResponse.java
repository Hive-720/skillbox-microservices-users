package autum.com.users.api.model.response;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UserShortListResponse {

    private long totalCount;
    private List<ShortUserResponse> users;
}
