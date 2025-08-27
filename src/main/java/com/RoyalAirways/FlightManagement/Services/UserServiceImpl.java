package com.RoyalAirways.FlightManagement.Services;

import java.security.SecureRandom;
import java.util.Optional;

import org.apache.commons.lang3.RandomStringUtils;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.RoyalAirways.FlightManagement.DTO.UserLogin;
import com.RoyalAirways.FlightManagement.DTO.UserRegister;
import com.RoyalAirways.FlightManagement.Entities.User;
import com.RoyalAirways.FlightManagement.Repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private ModelMapper modelMapper;
	
	@Autowired
	private EmailService emailService;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private UserRepository userRepository;

	@Override
	public ResponseEntity<String> registerUser(UserRegister userRegister) {
		Optional<User> userOpt = userRepository.findByEmail(userRegister.getEmail());
		if(userOpt.isPresent()) {
			return new ResponseEntity<>("Email Already Exsist",HttpStatus.CONFLICT);
		}
		User user = modelMapper.map(userRegister,User.class);
		SecureRandom secureRandom = new SecureRandom();
		String generatedPassword = RandomStringUtils.random(10, 0, 0, true, true, null, secureRandom);
		user.setPassword(passwordEncoder.encode(generatedPassword));
		try {
	        User savedUser = userRepository.save(user);  

	        emailService.sendRegistrationEmail(
	            savedUser.getEmail(),
	            savedUser.getFirstName(),
	            generatedPassword
	        );

	        return new ResponseEntity<>("Registered successfully", HttpStatus.CREATED);

	    } catch (Exception e) {
	        return new ResponseEntity<>("Registration failed. Please try again.", HttpStatus.INTERNAL_SERVER_ERROR);
	    }
	}

	@Override
	public ResponseEntity<String> loginUser(UserLogin userLogin) {
		Optional<User> userOpt = userRepository.findByEmail(userLogin.getEmail());

	    if (userOpt.isPresent()) {
	        User user = userOpt.get();
	        if (passwordEncoder.matches(userLogin.getPassword(), user.getPassword())) {
	            return ResponseEntity.ok("Login successful");
	        } 
	    } 
	    return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
	}
	
}




