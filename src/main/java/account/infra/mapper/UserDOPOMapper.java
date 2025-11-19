package account.infra.mapper;

import account.domain.model.user.User;
import account.infra.persistence.entity.user.UserPO;

public class UserDOPOMapper {

    public static UserPO toPO(User user) {
        if (user == null) {
            return null;
        }
        return UserPO.builder()
                .id(user.getId())
                .name(user.getName())
                .lastname(user.getLastname())
                .email(user.getEmail())
                .password(user.getPassword())
                .username(user.getUsername())
                .build();
    }

    public static User toDomain(UserPO po) {
        if (po == null) {
            return null;
        }
        return User.builder()
                .id(po.getId())
                .name(po.getName())
                .lastname(po.getLastname())
                .email(po.getEmail())
                .password(po.getPassword())
                .username(po.getUsername())
                .build();
    }

}
