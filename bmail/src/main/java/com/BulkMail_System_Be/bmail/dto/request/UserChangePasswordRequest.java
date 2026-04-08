package com.BulkMail_System_Be.bmail.dto.request;

import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserChangePasswordRequest {
    @Size(min = 6, message = "mật khẩu phải có ít nhất 6 kí tự")
    private String oldPassword;

    @Size(min = 6, message = "mật khẩu phải có ít nhất 6 kí tự")
    private String newPassword;
}
