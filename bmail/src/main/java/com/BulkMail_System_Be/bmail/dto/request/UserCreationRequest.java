package com.BulkMail_System_Be.bmail.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserCreationRequest {
    @NotNull(message = "họ tên không được để trống")
    private String fullName;

    @Email(message = "email không đúng định dạng")
    private String email;

    @Size(min = 6, message = "mật khẩu phải có ít nhất 6 kí tự")
    private String password;
}
