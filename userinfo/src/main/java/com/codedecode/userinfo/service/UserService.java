package com.codedecode.userinfo.service;

import com.codedecode.userinfo.dto.UserDTO;
import com.codedecode.userinfo.entity.User;
import com.codedecode.userinfo.mapper.UserMapper;
import com.codedecode.userinfo.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    public UserDTO addUser(UserDTO userDTO) {

        User savedUser = userRepo.save(UserMapper.INSTANCE.mapUserDTOtoUser(userDTO));
        return UserMapper.INSTANCE.mapUsertoUserDTO(savedUser);
    }


    public UserDTO getUserById(int userID) {
        Optional<User> userDetails =userRepo.findById(userID);
        return UserMapper.INSTANCE.mapUsertoUserDTO(userDetails.get());

    }
}
