package com.tcs.Employee_ms.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tcs.Employee_ms.entity.User;

public interface UserRepository extends JpaRepository<User, Integer>{
	Optional<User>findByEmail(String email);

}
