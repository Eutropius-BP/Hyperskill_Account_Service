package account.ui.assembler;

import account.application.dto.RegisterUserDTO;
import account.application.dto.UserInfoDTO;
import account.ui.web.dto.RegisterRequest;
import account.ui.web.vo.AuthResponse;
import org.springframework.stereotype.Component;

@Component
public class AuthAssembler {

    public RegisterUserDTO toRegisterUserDTO(RegisterRequest request) {
        return RegisterUserDTO.builder()
                .name(request.getName())
                .lastname(request.getLastname())
                .email(request.getEmail())
                .password(request.getPassword())
                .build();
    }

    public AuthResponse toAuthResponse(UserInfoDTO userInfo) {
        return AuthResponse.builder()
                .id(userInfo.getId())
                .name(userInfo.getName())
                .lastname(userInfo.getLastname())
                .email(userInfo.getEmail())
                .build();
    }
}