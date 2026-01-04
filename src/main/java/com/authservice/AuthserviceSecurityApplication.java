package com.authservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class AuthserviceSecurityApplication {

	public static void main(String[] args) {
		SpringApplication.run(AuthserviceSecurityApplication.class, args);
	}

}
