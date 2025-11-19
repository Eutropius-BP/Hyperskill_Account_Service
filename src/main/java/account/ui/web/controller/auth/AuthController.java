package account.ui.web.controller.auth;


import account.application.dto.RegisterUserDTO;
import account.application.dto.UserInfoDTO;
import account.application.service.AuthService;
import account.application.service.UserService;
import account.ui.assembler.AuthAssembler;
import account.ui.web.dto.RegisterRequest;
import account.ui.web.vo.AuthResponse;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@Validated
@Slf4j
public class AuthController {


    @Resource
    private AuthService authService;

    @Resource
    private UserService userService;

    @Resource
    private AuthAssembler authAssembler;

    @PostMapping("/auth/signup")
    @PermitAll
    public AuthResponse register(@RequestBody @Valid RegisterRequest reqVO) {
        RegisterUserDTO registerUserDTO = authAssembler.toRegisterUserDTO(reqVO);
        UserInfoDTO userInfo = authService.register(registerUserDTO);

        return authAssembler.toAuthResponse(userInfo);

    }

    @GetMapping("/empl/payment")
    public AuthResponse payment(Authentication authentication) {
        String email = authentication.getName();
        UserInfoDTO userInfo = userService.getUserByEmail(email);

        return authAssembler.toAuthResponse(userInfo);
    }
}
