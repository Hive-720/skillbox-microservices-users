package autum.com.users.api.model.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateUserByAdminRequest {

    private String firstName;
    private String lastName;
    private String middleName;
    private String msisdn;
    private String email;
    private String login;
    private String sex;
    private Long birthdayAt;
}