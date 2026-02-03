package com.codedecode.userinfo.controller;

import com.codedecode.userinfo.dto.UserDTO;
import com.codedecode.userinfo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value="/user" ,produces = MediaType.APPLICATION_JSON_VALUE)
public class UserController {

    @Autowired
    UserService userService;

    @PostMapping(value ="/addUser", consumes=MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<UserDTO> addUser(@RequestBody UserDTO userDTO)
    {
       UserDTO user= userService.addUser(userDTO);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

    @GetMapping("/fetchUserById/{userID}")
    public ResponseEntity<UserDTO> getUserById(@PathVariable int userID)
    {
        UserDTO userDetails= userService.getUserById(userID);
        if(userDetails !=null)
        {
            return new ResponseEntity<>(userDetails, HttpStatus.OK);
        }else
        return new ResponseEntity<>(null,HttpStatus.NOT_FOUND);
    }
}
