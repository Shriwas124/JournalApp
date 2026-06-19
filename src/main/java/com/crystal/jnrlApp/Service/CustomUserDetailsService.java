package com.crystal.jnrlApp.Service;

import com.crystal.jnrlApp.repository.UserRepository;
import com.crystal.jnrlApp.security.MyUserDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
  @Autowired
   private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return  userRepository.findByUserName(username).map(MyUserDetails::new)

                .orElseThrow(()-> new UsernameNotFoundException ("user not found"));
    }
}
