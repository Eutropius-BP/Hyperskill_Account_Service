package account.domain.exception;

import account.domain.enums.ErrorCode;

public class UserAlreadyExistsException extends ApiException {

    public UserAlreadyExistsException() {
        super(ErrorCode.USER_ALREADY_EXISTS, "User exist!");
    }
}
