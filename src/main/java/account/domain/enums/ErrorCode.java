package account.domain.enums;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public enum ErrorCode {

    USER_ALREADY_EXISTS(1001),
    INVALID_CREDENTIAL(1002),
    USER_NOT_FOUND(1003);


    private final int code;
}
