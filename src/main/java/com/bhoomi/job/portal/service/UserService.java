package com.bhoomi.job.portal.service;

import com.bhoomi.job.portal.repository.UserRepository;
import com.bhoomi.job.portal.model.User;
import com.bhoomi.job.portal.dto.RegisterRequest;
import com.bhoomi.job.portal.dto.UserResponse;
import com.bhoomi.job.portal.exception.EmailAlreadyExistsException;
import com.bhoomi.job.portal.dto.LoginRequest;
import com.bhoomi.job.portal.exception.InvalidCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository , PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
    public UserResponse register(RegisterRequest request){
        String email = request.email().toLowerCase();
        if (userRepository.existsByEmail(email)) {
            throw new EmailAlreadyExistsException(email);
        }

        String hashedPassword = passwordEncoder.encode(request.password());

        User user = new User(null, request.name(), email, hashedPassword, request.role());

        User saved = userRepository.save(user);

        return new UserResponse(saved.getId(), saved.getName(), saved.getEmail(), saved.getRole());
    }

    public UserResponse login(LoginRequest request){
        String email = request.email().toLowerCase();
        User user = userRepository.findByEmail(email)
        .orElseThrow(() -> new InvalidCredentialsException() );

        if(!passwordEncoder.matches(request.password(),user.getPassword())){
            throw new InvalidCredentialsException();
        }
        return new UserResponse(user.getId() , user.getName(), user.getEmail(), user.getRole());
    }
}

