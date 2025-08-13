package com.example.springbootjwt.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.springbootjwt.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
	Optional<User> findByPhoneNumberOrEmail(String phoneNumber, String email);

	boolean existsByPhoneNumber(String phoneNumber);

	boolean existsByEmail(String email);
	
	//Optional<User> findByEmail(String email);
}
