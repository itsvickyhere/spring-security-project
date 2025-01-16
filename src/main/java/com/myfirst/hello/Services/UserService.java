package com.myfirst.hello.Services;

import com.myfirst.hello.Repository.UserRepository;
import com.myfirst.hello.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public String addUser(User user) {
        // Encode the password before saving
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return "User added successfully";
    }

    public String deleteUser(String name) {
        User u = userRepository.findByName(name);
        userRepository.delete(u);
        return "User deleted successfully";
    }

    public void deleteAllUsers() {
        userRepository.deleteAll();
    }
}