package account.application.dto;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class UserInfoDTO {

    Long id;
    String name;
    String lastname;
    String email;
}
