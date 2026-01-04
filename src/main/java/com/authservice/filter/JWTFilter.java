package com.authservice.filter;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.authservice.service.CustomUserDetailsService;
import com.authservice.service.JWTService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@Component
public class JWTFilter extends OncePerRequestFilter {
	
	@Autowired
	private JWTService jwtService;
	@Autowired
	private CustomUserDetailsService customUserDetailsService;

	//OncePerRequestFilter-> is abstract class has incomplete method doFilterInternal(
//the urls r coming to request object automatically
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		String authHeader = request.getHeader("Authorization");//under the header there is bearer first remove bearer
		//System.out.println(authHeader); 
		if(authHeader!=null && authHeader.startsWith("Bearer ")) {
			String jwt = authHeader.substring(7);//subString()- will skip the first 7 character//only token will be extracted
		//System.out.println(jwt);
			String username = jwtService.validateTokenAndRetriveusername(jwt);//getting username from token
			//System.out.println(username);
// now if we have valid jwt token, username then only can send response back
			if(username!=null && SecurityContextHolder.getContext().getAuthentication()==null) {//after validating token set the user details into SecurityContextHolder thats where the spring security grant u permission
				var userDetails = customUserDetailsService.loadUserByUsername(username);//user details coming from db as we haveloadByusername()
			//java 10//var ->"Automatically detect the variable type from the right-hand side."
				var authToken=new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities()); //keeping user details and roles in this object(new UsernamePasswordAuthenticationToken())
			//now finally set toekn into contextholder
				authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));//this has userdetails and url also
			SecurityContextHolder.getContext().setAuthentication(authToken);//now grant permission bcz authToken has user details+role+url
			}
		}
		filterChain.doFilter(request, response);
	}

}
