package com.ecommers.demo.ecommers.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommers.demo.ecommers.entity.LoginRequest;
import com.ecommers.demo.ecommers.entity.LoginResponse;
import com.ecommers.demo.ecommers.repository.UserRepository;
@Service
public class AuthServiceLoginservice {
	@Autowired
    private UserRepository userRepository;

	public LoginResponse login(LoginRequest request) {
        return userRepository.findByUsername(request.getUsername(),request.getPassword())
                .map(user -> {
                    if (user.getPassword().equals(request.getPassword()) && user.getPassword().equals(request.getPassword())) {
                        return new LoginResponse("success", "Login successful!", "Login in sucess",user.getId());
                    } else {
                        return new LoginResponse("error", "Invalid password", "",user.getId());
                    }
                })
                .orElse(new LoginResponse("error", "User not found", "", null));
    }

}
