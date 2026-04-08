package com.BulkMail_System_Be.bmail.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public enum ErrorCode {
    UNAUTHORIZED(9999, "bạn không có quyền thực hiện chức năng này", HttpStatus.UNAUTHORIZED),
    EMAIL_EXISTED(1, "Email đã tồn tại", HttpStatus.BAD_REQUEST),
    EMAIL_NOTFOUND(2, "Không tìm thấy địa chỉ email", HttpStatus.BAD_REQUEST),
    INVALID_TOKEN(3, "token không hợp lệ", HttpStatus.BAD_REQUEST),
    USER_NOTFOUND(4, "không tìm thấy người dùng", HttpStatus.BAD_REQUEST),
    REFRESH_TOKEN_EXPIRED(5, "refresh token hết hạn", HttpStatus.UNAUTHORIZED),
    PASSWORD_NOT_MATCHES(6, "Mật khẩu cũ không chính xác", HttpStatus.BAD_REQUEST),
    ;
    private int errorCode;
    private String errorMessage;
    private HttpStatusCode statusCode;
}
