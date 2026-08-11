package org.icollectthing.service;

import org.icollectthing.model.entity.Role;
import org.icollectthing.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Service
public class RoleService {

    @Autowired
    RoleRepository roleRepository;

    public List<String> findAllById(List<Long> roleIds) {
        return roleRepository.findAllById(roleIds).stream()
                .map(Role::getName)
                .toList();
    }

    public List<Long> findAllByName(List<String> roleNames) {
        return roleRepository.findAllByName(roleNames).stream()
                .map(Role::getId)
                .toList();
    }

    public boolean existsById(Long roleId) {
        return roleRepository.existsById(roleId);
    }


}
