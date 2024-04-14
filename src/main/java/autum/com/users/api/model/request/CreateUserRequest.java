package autum.com.users.api.model.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateUserRequest {

    private String firstName;
    private String lastName;
    private String middleName;
    private String msisdn;
    private String sex;
    private Long birthdayAt;
}