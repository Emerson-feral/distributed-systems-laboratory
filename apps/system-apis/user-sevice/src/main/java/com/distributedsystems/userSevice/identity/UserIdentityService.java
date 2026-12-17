package com.distributedsystems.userSevice.identity;

import com.distributedsystems.userSevice.dto.UserRequestDto;

public interface UserIdentityService {
    String createUser(UserRequestDto request);

    void deleteUser(String userId);
}
