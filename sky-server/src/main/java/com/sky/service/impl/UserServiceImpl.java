package com.sky.service.impl;

import com.sky.constant.MessageConstant;

import com.sky.dto.UserLoginDTO;

import com.sky.entity.Users;
import com.sky.exception.AccountNotFoundException;
import com.sky.exception.PasswordErrorException;
import com.sky.mapper.UserMapper;
import com.sky.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    UserMapper userMapper;
    @Override
    public Users regiter(Users user) {
        String username = user.getUsername();
        Users user1= userMapper.selectByUserName(username);
        if(user1==null) {
            //注册用户
            user.setPassword( DigestUtils.md5DigestAsHex(user.getPassword().getBytes()));
            userMapper.save(user);
        }
        return user1;
    }

    @Override
    public Users login(UserLoginDTO userLoginDTO) {
        String username = userLoginDTO.getUsername();
        String password = userLoginDTO.getPassword();

        //1、根据用户名查询数据库中的数据
        Users user = userMapper.selectByUserName(username);

        //2、处理各种异常情况（用户名不存在、密码不对、账号被锁定）
        if (user == null) {
            //账号不存在
            throw new AccountNotFoundException(MessageConstant.ACCOUNT_NOT_FOUND);
        }

        //密码比对
        password = DigestUtils.md5DigestAsHex(password.getBytes());
        if (!password.equals(user.getPassword())) {
            //密码错误
            throw new PasswordErrorException(MessageConstant.PASSWORD_ERROR);
        }

        //3、返回实体对象
        return user;
    }




}
