package com.BulkMail_System_Be.bmail.controller;

import com.BulkMail_System_Be.bmail.dto.request.UserChangePasswordRequest;
import com.BulkMail_System_Be.bmail.dto.request.UserUpdateRequest;
import com.BulkMail_System_Be.bmail.dto.response.ApiResponse;
import com.BulkMail_System_Be.bmail.dto.response.UserResponse;
import com.BulkMail_System_Be.bmail.service.IUserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/user")
public class UserController {

    private final IUserService iUserService;

    @GetMapping("/getInfo")
    public ApiResponse<UserResponse> getInfo(){
        return ApiResponse.<UserResponse>builder()
                .errorCode(0)
                .errorMessage("")
                .data(iUserService.getInfo())
                .build();
    }

    @PostMapping("/update-profile")
    public ApiResponse<UserResponse> updateProfile(@RequestBody @Valid UserUpdateRequest request){
        return ApiResponse.<UserResponse>builder()
                .errorCode(0)
                .errorMessage("")
                .data(iUserService.updateProfile(request))
                .build();
    }

    @PostMapping("/change-password")
    public String changePassword(@RequestBody @Valid UserChangePasswordRequest request){
        iUserService.changePassword(request);
        return "Password change successful";
    }
}
