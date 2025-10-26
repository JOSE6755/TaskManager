package com.library.taskmanagerbackend.service.interfaces;

import com.library.taskmanagerbackend.model.entity.Roles;

import java.util.Optional;

public interface IRoleService {

    Optional<Roles> existsByName(String name);
}
