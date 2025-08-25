package com.RoyalAirways.FlightManagement.Services;

import org.springframework.http.ResponseEntity;

import com.RoyalAirways.FlightManagement.DTO.UserLogin;
import com.RoyalAirways.FlightManagement.DTO.UserRegister;

public interface UserService {
	
	public ResponseEntity<String> registerUser(UserRegister userRegister);
	
	public ResponseEntity<String> loginUser(UserLogin userLogin);

}
