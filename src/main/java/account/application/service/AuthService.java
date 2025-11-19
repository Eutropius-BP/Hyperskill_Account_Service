package account.application.service;


import account.application.dto.RegisterUserDTO;
import account.application.dto.UserInfoDTO;

public interface AuthService {

    UserInfoDTO register(RegisterUserDTO reqVO);

}
