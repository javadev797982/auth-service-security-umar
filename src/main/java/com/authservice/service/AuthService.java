package com.authservice.service;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.authservice.entity.User;
import com.authservice.payload.APIResponse;
import com.authservice.payload.UserDto;
import com.authservice.repository.UserRepository;

@Service
public class AuthService {
	
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	public APIResponse<String> register(UserDto userDto){
		//creating Api response object
		APIResponse<String> response=new APIResponse<>();
		//check wheather username exist
		if(userRepository.existsByUsername(userDto.getUsername())) {
			response.setMessage("Failed");
			response.setStatus(500);
			response.setData("User with this username already exist");
			return response;
		}
		//check wheather email exist,
				if(userRepository.existsByEmail(userDto.getEmail())) {
					response.setMessage(" Registration Failed");
					response.setStatus(500);
					response.setData("User with this email id already exist");
					return response;
				}
		//then Encode the password before saving that to the db
			String encryptedPassword = passwordEncoder.encode(userDto.getPassword());
			User user=new User();
			//now password is encrypted // we have to take the dto content and copy that to user entity
			BeanUtils.copyProperties(userDto, user);//beanUtils act as model mapper//all dto content will copy to user object
			user.setPassword(encryptedPassword);//encrypting row password 
			user.setRole("ROLE_ADMIN");
			
			 User savedUser = userRepository.save(user);
			
			if(savedUser==null) {
				//throw custom excetion
			}
			response.setMessage("Registration completed");
			response.setStatus(201);
			response.setData("User has been registered...");
			return response;
				
		// finally save user and return response as APIResponse.
		
	}

}
