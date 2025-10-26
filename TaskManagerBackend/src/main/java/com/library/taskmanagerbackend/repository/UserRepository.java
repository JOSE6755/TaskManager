package com.library.taskmanagerbackend.repository;

import com.library.taskmanagerbackend.model.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

public interface UserRepository extends CrudRepository<User,Long>{

    Page<User> findAll(Pageable pageable);

    Optional<User> findByEmail(String email);

}
