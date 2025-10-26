package com.library.taskmanagerbackend.service.implementations;

import com.library.taskmanagerbackend.model.dto.UserDTO;
import com.library.taskmanagerbackend.model.entity.Roles;
import com.library.taskmanagerbackend.model.entity.User;
import com.library.taskmanagerbackend.repository.UserRepository;
import com.library.taskmanagerbackend.service.interfaces.IUserService;
import com.library.taskmanagerbackend.util.CustomResponse;
import com.library.taskmanagerbackend.util.ErrorResponse;
import com.library.taskmanagerbackend.util.Pagination;
import com.library.taskmanagerbackend.util.RolesEnum;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService implements IUserService {

    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;
    private RoleService roleService;

    public UserService(UserRepository userRepository ,PasswordEncoder passwordEncoder,RoleService roleService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.roleService = roleService;

    }

    @Override
    public ResponseEntity<CustomResponse<List<User>>> getUsers()
    {
        Page<User> userPage = userRepository.findAll(PageRequest.of(0, 10));
        List<User> users = userPage.getContent();
        Pagination pagination = new Pagination(userPage.getPageable().getPageNumber(),userPage.getSize(),userPage.getNumberOfElements(),userPage.getTotalPages());
        CustomResponse<List<User>> response = new CustomResponse<>(HttpStatus.OK.value(),true,users,"All users retrieved",null,pagination);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @Override
    public ResponseEntity<CustomResponse<User>> getUser(Long id)
    {
        Optional<User> userOptional = userRepository.findById(id);
        if(userOptional.isEmpty()){
            List<ErrorResponse> errors = new ArrayList<>();
            errors.add(new ErrorResponse("This user does not exist"));
            CustomResponse<User> response = new CustomResponse<>(HttpStatus.BAD_REQUEST.value(), false,null,"This user does not exist",errors,null);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
        User user = userOptional.get();
        CustomResponse<User> response = new CustomResponse<>(HttpStatus.OK.value(),true,user,"User retrieved",null,null);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @Override
    @Transactional
    public ResponseEntity<CustomResponse<User>> createUser(UserDTO user)
    {
        Optional<ResponseEntity<CustomResponse<User>>> existsUser = this.existByEmail(user.getEmail(), -1L);
        if (existsUser.isPresent()) {
            return existsUser.get();
        }
        User newUser = new User();
        newUser.setUser_name(user.getUser_name().toUpperCase());
        newUser.setPassword(passwordEncoder.encode(user.getPassword()));
        newUser.setEmail(user.getEmail());
        newUser.setCreation_date(LocalDateTime.now());
        Optional<Roles> role = roleService.existsByName(RolesEnum.USER.toString());
        if (role.isEmpty()) {
            CustomResponse<User> response = new CustomResponse<>(
                    HttpStatus.BAD_REQUEST.value(), false, null, "Role does not exist", null, null);
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
        newUser.setRole(role.get());
        userRepository.save(newUser);
        CustomResponse<User> response = new CustomResponse<>(HttpStatus.CREATED.value(), true, newUser, "User created", null, null);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @Override
    @Transactional
    public ResponseEntity<CustomResponse<User>> updateUser(UserDTO user, Long id)
    {
        Optional<User> userOptional = userRepository.findById(id);
        if(userOptional.isEmpty()){
            List<ErrorResponse> errors = new ArrayList<>();
            errors.add(new ErrorResponse("This user does not exist"));
            CustomResponse<User> response = new CustomResponse<>(HttpStatus.BAD_REQUEST.value(), false,null,"This user does not exist",errors,null);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
        User newUser = userOptional.get();
        Optional<ResponseEntity<CustomResponse<User>>> existsUser= this.existByEmail(newUser.getEmail(),id);
        if(existsUser.isPresent()){
            return existsUser.get();
        }
        newUser.setUser_name(user.getUser_name());
        newUser.setPassword(passwordEncoder.encode(user.getPassword()));
        newUser.setEmail(user.getEmail());
        User updatedUser = userRepository.save(newUser);
        CustomResponse<User> response =  new CustomResponse<>(HttpStatus.OK.value(),true,updatedUser,"User updated",null,null);
        return new ResponseEntity<>(response,HttpStatus.OK);

    }

    @Override
    @Transactional
    public ResponseEntity<CustomResponse<Void>> deleteUser(Long id)
    {
        Optional<User> userOptional = userRepository.findById(id);
        if(userOptional.isEmpty()){
            List<ErrorResponse> errors = new ArrayList<>();
            errors.add(new ErrorResponse("This user does not exist"));
            CustomResponse<Void> response = new CustomResponse<>(HttpStatus.BAD_REQUEST.value(), false,null,"This user does not exist",errors,null);
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }

        userRepository.delete(userOptional.get());
        CustomResponse<Void> response =  new CustomResponse<>(HttpStatus.OK.value(),true,null,"User deleted",null,null);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    private Optional<ResponseEntity<CustomResponse<User>>> existByEmail(String email,Long id ){
        Optional<User> userOptional = userRepository.findByEmail(email);
        if(userOptional.isPresent() && !userOptional.get().getUser_id().equals(id)){
            List<ErrorResponse> errors = new ArrayList<>();
            errors.add(new ErrorResponse("This email address is already in use"));
            CustomResponse<User> response = new CustomResponse<>(HttpStatus.BAD_REQUEST.value(), false,null,"This email already exists",errors,null);
            return Optional.of(new ResponseEntity<>(response,HttpStatus.BAD_REQUEST));
        }
        return Optional.empty();
    }

    private Optional<ResponseEntity<CustomResponse<Void>>> existById(Long id) {
        Optional<User> userOptional = userRepository.findById(id);
        if(userOptional.isEmpty()){
            List<ErrorResponse> errors = new ArrayList<>();
            errors.add(new ErrorResponse("This user does not exist"));
            CustomResponse<Void> response = new CustomResponse<>(HttpStatus.BAD_REQUEST.value(), false,null,"This user does not exist",errors,null);
            return Optional.of(new ResponseEntity<>(response,HttpStatus.BAD_REQUEST));
        }
        return Optional.empty();
    }


}
