package org.icollectthing.repository;

import org.icollectthing.model.entity.Role;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.ListCrudRepository;

import java.util.List;

public interface RoleRepository extends ListCrudRepository<Role, Long> {
    public Role findByName(String name);

    public List<Role> findAllByName(Iterable<String> names);
}
