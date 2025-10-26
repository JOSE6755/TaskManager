package com.library.taskmanagerbackend.service.implementations;

import com.library.taskmanagerbackend.model.entity.Roles;
import com.library.taskmanagerbackend.repository.RoleRepository;
import com.library.taskmanagerbackend.service.interfaces.IRoleService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RoleService implements IRoleService {
    RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }
    @Override
    public Optional<Roles> existsByName(String name)
    {
        return roleRepository.findByRole(name);
    }
}
