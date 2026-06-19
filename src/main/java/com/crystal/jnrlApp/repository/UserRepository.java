package com.crystal.jnrlApp.repository;

import com.crystal.jnrlApp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.sql.Struct;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User,String> {

Optional<User> findByUserName(String userName);
}
