package org.icollectthing.repository;

import org.icollectthing.model.entity.Role;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.ListCrudRepository;

public interface RoleRepository extends ListCrudRepository<Role, Long> {

}
