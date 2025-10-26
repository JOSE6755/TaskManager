package com.library.taskmanagerbackend.service.interfaces;
import com.library.taskmanagerbackend.model.dto.UserDTO;
import com.library.taskmanagerbackend.model.entity.User;
import com.library.taskmanagerbackend.util.CustomResponse;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface IUserService {

    ResponseEntity<CustomResponse<List<User>>> getUsers();

    ResponseEntity<CustomResponse<User>> getUser(Long id);

    ResponseEntity<CustomResponse<User>> createUser(UserDTO user);

    ResponseEntity<CustomResponse<User>> updateUser(UserDTO user,Long id);

    ResponseEntity<CustomResponse<Void>> deleteUser(Long id);
}
