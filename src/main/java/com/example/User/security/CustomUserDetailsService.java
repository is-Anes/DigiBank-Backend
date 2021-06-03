package com.example.User.security;
import com.example.User.Controller.UserRestController;
import com.example.User.Model.User;
import com.example.User.Repository.UserRepository;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
@CrossOrigin
@Service
public class CustomUserDetailsService implements UserDetailsService {
	
	@Autowired
	UserRepository userRepository;

	// Get User By PHONE NUMBER //
	@ApiOperation(value = "Get User By Phone number", response = User.class)
	@GetMapping(value = "getUserByPhone/{phoneNumber}")
	public ResponseEntity<User> TestUserExistanceByphoneNumber(@PathVariable(value = "phoneNumber") String phoneNumber){
		User dbUser = userRepository.findByphoneNumber(phoneNumber);
		Map<String, Object> response = new HashMap<>();
		response.put("user: ",dbUser);
		return new ResponseEntity(response, HttpStatus.OK);
	}

	public UserDetails loadUserByUsername(String phoneNumber) throws UsernameNotFoundException {
		User dbUser = userRepository.findByphoneNumber(phoneNumber);
		if (dbUser != null) {
			//TestUserExistanceByphoneNumber(phoneNumber);
			Collection<GrantedAuthority> grantedAuthorities = new ArrayList<>();
				GrantedAuthority authority = new SimpleGrantedAuthority(dbUser.getRoles());
				grantedAuthorities.add(authority);
			org.springframework.security.core.userdetails.User user = new org.springframework.security.core.userdetails.User(
					dbUser.getFirstName(), dbUser.getCodePIN(), grantedAuthorities);
			Map<String, Object> response = new HashMap<>();
			return user;

		} else {
			throw new UsernameNotFoundException(String.format("User '%s' not found", phoneNumber));
		}
	}


}
