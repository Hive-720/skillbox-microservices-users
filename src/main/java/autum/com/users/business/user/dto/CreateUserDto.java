package autum.com.users.business.user.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CreateUserDto {

    private String login;
    private String firstName;
    private String lastName;
    private String middleName;
    private String msisdn;
    private String email;
    private UserDto.Sex sex;
    private LocalDateTime birthdayAt;
}
