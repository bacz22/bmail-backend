package com.BulkMail_System_Be.bmail.service;

import com.BulkMail_System_Be.bmail.dto.request.UserChangePasswordRequest;
import com.BulkMail_System_Be.bmail.dto.request.UserUpdateRequest;
import com.BulkMail_System_Be.bmail.dto.response.UserResponse;

public interface IUserService {
    UserResponse getInfo();
    UserResponse updateProfile(UserUpdateRequest request);
    void changePassword(UserChangePasswordRequest request);
}
