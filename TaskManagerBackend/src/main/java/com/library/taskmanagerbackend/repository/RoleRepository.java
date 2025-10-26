package com.library.taskmanagerbackend.repository;

import com.library.taskmanagerbackend.model.entity.Roles;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface RoleRepository extends CrudRepository<Roles, Long> {

    Optional<Roles> findByRole(String name);
}
