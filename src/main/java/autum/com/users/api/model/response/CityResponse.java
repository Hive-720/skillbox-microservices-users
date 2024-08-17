package autum.com.users.api.model.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CityResponse {

    @Schema(description = "Public city ID")
    private String uuid;
    @Schema(description = "Name of the city")
    private String name;
    @Schema(description = "Name of the region")
    private String region;
    @Schema(description = "Country name")
    private String country;
}