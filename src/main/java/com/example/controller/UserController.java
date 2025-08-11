package com.example.controller;


import com.example.dto.UserDto;
import com.example.entity.UserEntity;
import com.example.service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("api")
public class UserController {
    private final UserService userService;

    @PostMapping
    public ResponseEntity<UserDto> createUser(@Valid  @RequestBody UserDto userDto ) {

        return new ResponseEntity<>(userService.createUser(userDto), HttpStatus.CREATED);
    }

    @RequestMapping(method = RequestMethod.GET,value = "koel")
    public String check()
    {
        return "Hello....";
    }

    @GetMapping("{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable int id ) {

        return new ResponseEntity<>(userService.getUserByID(id), HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<UserDto>> getUsers( ) {

        return new ResponseEntity<>(userService.getAllUsers(), HttpStatus.OK);
    }


    @PutMapping("{id}")
    public ResponseEntity<UserDto> updateUser(@RequestBody @Valid  UserDto userDto,@PathVariable int id ) {

        return new ResponseEntity<>(userService.updateUser(userDto), HttpStatus.OK);
    }



//    @ExceptionHandler(ResourceNotFoundException.class)
//    public ResponseEntity<ErrorDetails> handleProperly(ResourceNotFoundException r, WebRequest req)
//    {
//        ErrorDetails errorDetails = new ErrorDetails(
//                LocalDateTime.now(),
//                r.getMessage(),
//                req.getDescription(true),
//                "!!!!!ORACLEUSER_NOT_FOUND_FROM_DB!!!!!!"
//        );
//        return   new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);
//
//    }



}
