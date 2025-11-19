package account.application.service;


import account.application.dto.RegisterUserDTO;
import account.application.dto.UserInfoDTO;

public interface UserService {

    Long registerUser(RegisterUserDTO reqVO);

    UserInfoDTO getUserByEmail(String email);

//    getUserDetails(UserDetailQuery query)
}
