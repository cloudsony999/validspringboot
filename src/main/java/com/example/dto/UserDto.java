package com.example.dto;

import com.example.exception.CustomValid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
@Builder
public class UserDto {
    private Integer id;
    @NotEmpty(message = "FIRSTNAME CANT BE EMPTY")
    @CustomValid
    private String firstName;
    @NotEmpty(message = "LASTNAME CANT BE EMPTY")
    private String lastName;
    @NotEmpty(message = "EMAIL CANT BE EMPTY")
    @Email(message = "SUPPLY CORRECT EMAIL FORMAT ADDING @ SYMBOL")
    private String email;
}
