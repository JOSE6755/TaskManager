package com.library.taskmanagerbackend.model.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class UserDTO {

    @NotBlank(message = "user_name cannot be blank")
    @NotNull(message = "user_name cannot be null")
    @Size(min = 5, max = 200,message = "user_name must be at least 10 characters and no more than 200")
    private String user_name;

    @NotBlank(message = "email cannot be blank")
    @NotNull(message = "email cannot be null")
    @Size(max = 500,message = "email cannot be more than 500 characters")
    @Email(message = "email must be a valid email address")
    private String email;

    @NotNull(message = "password cannot be null")
    @NotBlank(message = "password cannot be blank")
    private String password;


}
