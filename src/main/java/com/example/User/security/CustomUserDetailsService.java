package com.example.User.security;
import com.example.User.Controller.UserRestController;
import com.example.User.Model.User;
import com.example.User.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Service
public class CustomUserDetailsService implements UserDetailsService {
	
	@Autowired
	UserRepository userRepository;

	public UserDetails loadUserByUsername(String firstName) throws UsernameNotFoundException {
		User dbUser = userRepository.findByfirstName(firstName);

		if (dbUser != null) {
			Collection<GrantedAuthority> grantedAuthorities = new ArrayList<>();

				GrantedAuthority authority = new SimpleGrantedAuthority(dbUser.getRoles());
				grantedAuthorities.add(authority);
			org.springframework.security.core.userdetails.User user = new org.springframework.security.core.userdetails.User(
					dbUser.getFirstName(), dbUser.getPassword(), grantedAuthorities);
			Map<String, Object> response = new HashMap<>();
			response.put("User Details : \n",dbUser.getFirstName()+dbUser.getLastName()+dbUser.getPhoneNumber() );
			System.out.println("User Details : \n"+dbUser.getFirstName()+" | "+dbUser.getLastName()+" | "+dbUser.getPhoneNumber()+" | "+
			dbUser.getAccount());
			return user;

		} else {
			throw new UsernameNotFoundException(String.format("User '%s' not found", firstName));
		}
	}


}
