package account.application.service.impl;


import account.application.dto.RegisterUserDTO;
import account.application.dto.UserInfoDTO;
import account.application.service.AuthService;
import account.application.service.UserService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class AuthServiceImpl implements AuthService {

    @Resource
    private UserService userService;



    @Override
    public UserInfoDTO register(RegisterUserDTO reqVO) {
        log.info("Registering user with email: {}", reqVO.getEmail());
        Long id = userService.registerUser(reqVO);
        return UserInfoDTO.builder()
                .id(id)
                .name(reqVO.getName())
                .lastname(reqVO.getLastname())
                .email(reqVO.getEmail())
                .build();
    }
}
