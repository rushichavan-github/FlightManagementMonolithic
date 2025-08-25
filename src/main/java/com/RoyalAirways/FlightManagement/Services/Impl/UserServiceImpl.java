package com.RoyalAirways.FlightManagement.Services.Impl;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.RoyalAirways.FlightManagement.DTO.UserLogin;
import com.RoyalAirways.FlightManagement.DTO.UserRegister;
import com.RoyalAirways.FlightManagement.Entities.User;
import com.RoyalAirways.FlightManagement.Repository.UserRepository;
import com.RoyalAirways.FlightManagement.Services.UserService;

@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	private ModelMapper modelMapper; 
	
	@Autowired
	private UserRepository userRepository;

	@Override
	public ResponseEntity<String> registerUser(UserRegister userRegister) {
		User user = modelMapper.map(userRegister, User.class);
		user.setPassword(user.getFirstName()+"@"+user.getMobileNumber());
		userRepository.save(user);
		return new ResponseEntity<>("Registered Successfully",HttpStatus.CREATED);
	}

	@Override
	public ResponseEntity<String> loginUser(UserLogin userLogin) {
	    Optional<User> userOpt = userRepository.findByEmail(userLogin.getEmail());

	    if (userOpt.isPresent()) {
	        User user = userOpt.get();
	        if (user.getPassword().equals(userLogin.getPassword())) {
	            return ResponseEntity.ok("Login successful");
	        } 
	    } 
	    return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
	    
	}


}


