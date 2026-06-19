package com.crystal.jnrlApp.Service;

import com.crystal.jnrlApp.entity.User;
import com.crystal.jnrlApp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<User> getAll(){

        return userRepository.findAll();
    }

    public void  saveEntry(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        if (user.getRoles().isEmpty()){
            user.getRoles().add("USER");
        }
        userRepository.save(user);
    }


     public User findByUserName(String userName){
        return userRepository.findByUserName(userName).orElse(null);
     }


    public boolean login(String userName, String password) {

        Optional<User> userOptional = userRepository.findByUserName(userName);

        if (userOptional.isEmpty()) {
            return false;   // user not found
        }
        User dbuser = userOptional.get();

        // check password
        return passwordEncoder.matches(password, dbuser.getPassword());
    }
    public String getLoggedInUserName(){
        Authentication auth = SecurityContextHolder
                .getContext()
                .getAuthentication();
        return auth.getName();
    }

    public  List<User>  getAllUsers(){
        return userRepository.findAll();
    }



}
