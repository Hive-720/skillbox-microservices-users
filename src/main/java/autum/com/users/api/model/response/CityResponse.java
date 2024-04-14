package autum.com.users.api.model.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CityResponse {

    private String uuid;
    private String name;
    private String region;
    private String country;
}