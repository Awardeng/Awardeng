package com.sky.service;


import com.sky.dto.UserLoginDTO;

import com.sky.entity.Users;


import java.util.List;

public interface UserService {
    Users regiter(Users user);

    Users login(UserLoginDTO userLoginDTO);

}
