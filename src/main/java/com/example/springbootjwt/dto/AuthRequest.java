package com.example.springbootjwt.dto;

import lombok.Data;

@Data
public class AuthRequest {
	private String identifier; //  either phone number or email
    private String password;
}
