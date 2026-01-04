package com.authservice.config;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.authservice.filter.JWTFilter;
import com.authservice.service.CustomUserDetailsService;

@Configuration
@EnableWebSecurity
public class AppSecurityConfig {
	
	@Autowired
	private CustomUserDetailsService customUserDetailsService;
	@Autowired
	private JWTFilter jwtFilter;
	//any url need to n=be open keep here
	private String[]openUrl= {
			"/api/v1/auth/register",
			"/api/v1/auth/login",
    		"/v3/api-docs/**",
            "/swagger-ui/**",
            "/swagger-ui.html",
            "/swagger-resources/**",
            "/webjars/**"};
	
	@Bean
	public PasswordEncoder getPasswordEncoder() {
		return new BCryptPasswordEncoder();
	}
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
		return config.getAuthenticationManager();
	}
	@Bean
	public AuthenticationProvider authenticationProvider() {
		
		DaoAuthenticationProvider authProvider=new DaoAuthenticationProvider();//data coming from user data
		authProvider.setUserDetailsService(customUserDetailsService);//data coming from db//by supplying customUserDetailsService the DaoAuthenticationProvider is able to supply the username to it.
		authProvider.setPasswordEncoder(getPasswordEncoder());// decrypt password is set in to authProvider
		return authProvider;
	}
	
	//we will configure in this class, how to keep open url.2 authenticated url.3.Authorization url
	//this is according to latest version of spring framework
	@Bean
	public SecurityFilterChain securityConfig(HttpSecurity http) throws Exception{
	
		http
        .csrf(csrf -> csrf.disable())  // Disable CSRF
        .authorizeHttpRequests(auth ->{ 
            auth.requestMatchers(openUrl).permitAll()
            .requestMatchers("/api/v1/welcome/message").hasAnyRole("USER","ADMIN")
            .anyRequest().authenticated();
        }).authenticationProvider(authenticationProvider())
        .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);//this means run my jwtFilter before UsernamePasswordAuthenticationFilter.class

return http.csrf().disable().build();

}
}
