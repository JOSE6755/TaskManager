package com.library.taskmanagerbackend.controller.implementations;

import com.library.taskmanagerbackend.model.dto.UserDTO;
import com.library.taskmanagerbackend.model.entity.User;
import com.library.taskmanagerbackend.service.implementations.UserService;
import com.library.taskmanagerbackend.util.CustomResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Validated
@RequestMapping("/users")
public class UserController {

    private final String ID_MESSAGE = "Id must be greater than 0";

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<CustomResponse<List<User>>> getAllUsers()
    {
        return userService.getUsers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomResponse<User>> getUser(@PathVariable @Positive(message = ID_MESSAGE) Long id){
        return userService.getUser(id);
    }

    @PostMapping
    public ResponseEntity<CustomResponse<User>> createUser(@Valid @RequestBody UserDTO user){
        return userService.createUser(user);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CustomResponse<User>> updateUser(@Valid @RequestBody UserDTO user,@PathVariable @Positive(message = ID_MESSAGE) Long id) {
        return userService.updateUser(user, id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<CustomResponse<Void>> deleteUser(@PathVariable @Positive(message = ID_MESSAGE) Long id) {
        return userService.deleteUser(id);
    }
}
