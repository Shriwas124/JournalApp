package com.crystal.jnrlApp.controller;

import com.crystal.jnrlApp.Service.UserService;
import com.crystal.jnrlApp.entity.User;
import com.crystal.jnrlApp.jwt.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return new ResponseEntity<>(userService.getAll(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        userService.saveEntry(user);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

    @PutMapping("/{userName}")
    public ResponseEntity<Void> updateUser(
            @PathVariable String userName,
            @RequestBody User user) {

        User userInDb = userService.findByUserName(userName);

        if (userInDb != null) {
            userInDb.setUserName(user.getUserName());
            userInDb.setPassword(user.getPassword());
            userService.saveEntry(userInDb);
            return new ResponseEntity<>(HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // ONLY LOGIN ADDED (NO OTHER CHANGE)
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User userRequest) {

        // Step 1: find user by username
        User dbUser = userService.findByUserName(userRequest.getUserName());

        if (dbUser == null) {
            return new ResponseEntity<>("User not found", HttpStatus.OK);
        }

        // Step 2: check password
        if (!passwordEncoder.matches(userRequest.getPassword(), dbUser.getPassword())) {
            return new ResponseEntity<>("Invalid username or password", HttpStatus.OK);
        }

        // Step 3: generate token
        String token = jwtUtil.generateToken(dbUser.getUserName());

        return new ResponseEntity<>(token, HttpStatus.OK);
    }

    @PostMapping("/create-admin")
    public ResponseEntity<?> createAdmin(@RequestBody User user){

        user.setRoles(List.of("ADMIN"));

        userService.saveEntry(user);
        return new ResponseEntity<>("admin created sucesfully",HttpStatus.CREATED);
    }
}