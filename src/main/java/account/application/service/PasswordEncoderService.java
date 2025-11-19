package account.application.service;

public interface PasswordEncoderService {
    String encode(String rawPassword);
}
