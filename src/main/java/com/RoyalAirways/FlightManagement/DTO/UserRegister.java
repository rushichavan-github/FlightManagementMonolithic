package com.RoyalAirways.FlightManagement.DTO;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserRegister {
	
	private String firstName;
	private String lastName;
	private String email;
	private String mobileNumber;
	private String gender;
	private LocalDate dateOfBirth;
	

}
