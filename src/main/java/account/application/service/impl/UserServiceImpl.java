package account.application.service.impl;


import account.application.dto.RegisterUserDTO;
import account.application.dto.UserInfoDTO;
import account.application.service.PasswordEncoderService;
import account.domain.exception.UserAlreadyExistsException;
import account.domain.exception.UserNotFoundException;
import account.domain.model.user.User;
import account.domain.repository.UserRepository;
import account.application.service.UserService;
import jakarta.annotation.Resource;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class UserServiceImpl implements UserService {

    @Resource
    private UserRepository userRepo;

    @Resource
    private PasswordEncoderService passwordEncoderService;
    
    public UserServiceImpl() {

    }

    @Override
    @Transactional
    public Long registerUser(RegisterUserDTO reqVO) {

        String emailLower = reqVO.getEmail().toLowerCase();


        //Validate user before saving to db
        if (userRepo.existsByEmailIgnoreCase(emailLower)) {
            throw new UserAlreadyExistsException();
        }

        //insert into db
        User user = User.builder()
                .name(reqVO.getName())
                .lastname(reqVO.getLastname())
                .email(emailLower) // Store email in lowercase
                .username(emailLower) // username = email
                .password(passwordEncoderService.encode(reqVO.getPassword())) // Encrypt password
                .build();

        User savedUser = userRepo.save(user);

        //return user id
        return savedUser.getId();

    }

    @Override
    public UserInfoDTO getUserByEmail(String email) {
        User user = userRepo.findByEmailIgnoreCase(email)
                .orElseThrow(UserNotFoundException::new);

        return UserInfoDTO.builder()
                .id(user.getId())
                .name(user.getName())
                .lastname(user.getLastname())
                .email(user.getEmail())
                .build();
    }
}
