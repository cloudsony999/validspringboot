package com.example.service.impl;


import com.example.dto.UserDto;
import com.example.entity.UserEntity;
import com.example.exception.EmailException;
import com.example.exception.ResourceNotFoundException;
import com.example.repository.UserRepository;
import com.example.service.UserService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Service
public class UserServiceImpl implements UserService {

    private UserRepository userRepository;
    private ModelMapper mapper;
    @Override
    public UserDto createUser(UserDto u) {
        Optional<UserEntity> o=userRepository.findByEmail(u.getEmail());
        if(o.isPresent()){
            throw new EmailException("dupilcate/TMC email....");
        }
         UserEntity ue=mapper.map(u, UserEntity.class );
        return mapper.map( userRepository.save(ue), UserDto.class );

    }

    @Override
    public UserDto getUserByID(int id) {
      userRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("User","id",id));
      return mapper.map( userRepository.findById(id).get(), UserDto.class );
    }

    @Override
    public List<UserDto> getAllUsers() {
        return userRepository.findAll().stream().map((s)->mapper.map(s,UserDto.class)).toList();
    }

    @Override
    public UserDto updateUser(UserDto userDto) {
        return null;
    }

    @Override
    public String deleteUser(int id) {
        return "";
    }
}
