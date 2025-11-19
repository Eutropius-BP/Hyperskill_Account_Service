package account.domain.model.user;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class User {
    Long id;
    String name;
    String lastname;
    String email;
    String password;
    String username;
}