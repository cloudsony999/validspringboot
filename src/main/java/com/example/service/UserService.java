package com.example.service;


import com.example.dto.UserDto;
import org.apache.catalina.User;

import java.util.List;

public interface UserService {
    UserDto createUser(UserDto u);
   UserDto getUserByID(int id);
   List<UserDto> getAllUsers();
   UserDto updateUser(UserDto userDto);
   String deleteUser(int id);
}
