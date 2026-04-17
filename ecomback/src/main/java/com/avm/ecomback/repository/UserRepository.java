package com.avm.ecomback.repository;

import com.avm.ecomback.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}