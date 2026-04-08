package com.BulkMail_System_Be.bmail.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserUpdateRequest {
    @NotNull(message = "họ tên không được để trống")
    private String fullName;

    @Email(message = "email không đúng định dạng")
    private String email;
}
