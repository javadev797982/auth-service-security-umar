package com.authservice.service;

import org.springframework.stereotype.Service;

import java.util.Date;
import org.springframework.stereotype.Service;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

@Service
public class JWTService {

	//made static final bcz will use only in this class.
    private static final String SECRET_KEY = "my-super-secret-key";
    private static final long EXPIRATION_TIME = 86400000; // 1 day

    public String generateToken(String username, String role) {
        return JWT.create()
            .withSubject(username)
            .withClaim("role", role)
            .withIssuedAt(new Date())
            .withExpiresAt(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
            .sign(Algorithm.HMAC256(SECRET_KEY));
    }
    
    //this method validate token and get username
    
    public String validateTokenAndRetriveusername(String token) {
    	
    	return JWT.require(Algorithm.HMAC256(SECRET_KEY))//require()-> takes Algorithm n apply secret key then dcrypt the algorithm.
    	.build()
    	.verify(token)
    	.getSubject();//getSubject()- means extract username
    }

}