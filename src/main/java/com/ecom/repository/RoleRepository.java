package com.ecom.repository;

import com.ecom.model.Role;
import com.ecom.model.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role,Long> {
    Role findByName(RoleName roleName);
}
