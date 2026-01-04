package com.authservice.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.authservice.entity.User;
import com.authservice.payload.APIResponse;
import com.authservice.payload.LoginDto;
import com.authservice.payload.UserDto;
import com.authservice.repository.UserRepository;
import com.authservice.service.AuthService;
import com.authservice.service.JWTService;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
	
	@Autowired
	private AuthService authService;
	@Autowired
	private AuthenticationManager authenticationManager;
	@Autowired
	private JWTService jwtService; 
	@Autowired
	private UserRepository userRepository;
	
	
	@PostMapping("/register")
	public ResponseEntity<APIResponse<String>> register(@RequestBody UserDto dto){
		APIResponse<String> response = authService.register(dto);
		return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus()));//valueOf(response.getStatus()- can send status as (500,201,200) 
	}
	@PostMapping("/login")
	public ResponseEntity<APIResponse<String>> login(@RequestBody LoginDto dto){
		
		APIResponse<String> response=new APIResponse<>();
		
		UsernamePasswordAuthenticationToken token= new UsernamePasswordAuthenticationToken(dto.getUsername(),dto.getPassword());
		
		try {
			 Authentication authenticate = authenticationManager.authenticate(token);//automatically un+pwd will go to DaoAuthenticationProvider// everything done internally
			 
			 if(authenticate.isAuthenticated()) {
				 //if it authenticated then only call generate Jwt token
				 String jwtToken=jwtService.generateToken(dto.getUsername(), authenticate.getAuthorities().iterator().next().getAuthority());// here first part will get username and 2nd part will get role 
				 
				 response.setMessage("Login Sucessful");
				 response.setStatus(200);
				 response.setData(jwtToken);//return JWT
				 return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus()));
			 }
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		 response.setMessage("Failed");
		 response.setStatus(401);
		 response.setData("Un-Authorized Access");
		 return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus()));
	 }
	//this url is secured
	@GetMapping("/get-user")
	public User getUserByUserName(@RequestParam String username) {
		User user=userRepository.findByUsername(username);
		return user;
	}
		
	}
	

