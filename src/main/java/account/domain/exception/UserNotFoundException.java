package account.domain.exception;

import account.domain.enums.ErrorCode;

public class UserNotFoundException extends ApiException {

    public UserNotFoundException() {
        super(ErrorCode.USER_NOT_FOUND, "User Not Found!");
    }
}
