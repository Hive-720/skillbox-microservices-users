package autum.com.users.api.model.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateUserRequest {

    @Schema(description = "First name")
    private String firstName;
    @Schema(description = "Last name")
    private String lastName;
    @Schema(description = "Middle name")
    private String middleName;
    private String about;
    @Schema(description = "Gender")
    private String sex;
    @Schema(description = "Date of birth")
    private Long birthdayAt;
}