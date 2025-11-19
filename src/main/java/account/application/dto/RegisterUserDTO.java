package account.application.dto;


import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class RegisterUserDTO {

    String name;
    String lastname;
    String email;
    String password;
}
