package com.example.springbootjwt.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {
	 private String username;
	    private String phoneNumber;
	    private String email;
	    private String password;
}
