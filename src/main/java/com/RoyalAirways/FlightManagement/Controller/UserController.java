package com.RoyalAirways.FlightManagement.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.RoyalAirways.FlightManagement.DTO.UserLogin;
import com.RoyalAirways.FlightManagement.DTO.UserRegister;
import com.RoyalAirways.FlightManagement.Services.UserService;

@RestController
@RequestMapping("/flight/user")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@PostMapping("/register")
	public ResponseEntity<String> registerUser(@RequestBody UserRegister userRegister){
		return userService.registerUser(userRegister);
		
	}

	@PostMapping("/login")
	public ResponseEntity<String> loginUser(@RequestBody UserLogin userLogin){
		return userService.loginUser(userLogin);
	}
}
