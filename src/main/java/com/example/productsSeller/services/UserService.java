package com.example.productsSeller.services;

import com.example.productsSeller.dto.LoginRequest;
import com.example.productsSeller.dto.RegisterRequest;
import com.example.productsSeller.entity.User;
import com.example.productsSeller.repository.UserRepo;
import com.example.productsSeller.security.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepo userRepo;

    private final JwtUtils jwtUtils;

    public String register(RegisterRequest request){
        if (userRepo.findByEmail(request.getEmail()).isPresent()){
            return "Email already exist";
        }

        User user = User.builder().name(request.getName())
                .email(request.getEmail())
                .password(request.getPassword())
                .city(request.getCity())
                .build();
        userRepo.save(user);

        return "User registered sucessfully";

    }

    public String login(LoginRequest request){

        User user = userRepo.findByEmail(request.getEmail()).orElse(null);

        if (user==null){
            return "User not found";
        }

        if(!user.getPassword().matches(request.getPassword())){
            return "Invalid password";
        }

        return jwtUtils.generateToken(user.getEmail());

    }

}
