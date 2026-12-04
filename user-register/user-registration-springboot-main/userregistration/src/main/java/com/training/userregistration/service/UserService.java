package com.training.userregistration.service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.training.userregistration.dto.RegisterRequest;
import com.training.userregistration.dto.UpdateUserRequest;
import com.training.userregistration.dto.UserResponse;
import com.training.userregistration.exception.DuplicateEmailException;
import com.training.userregistration.exception.ResourceNotFoundException;
import com.training.userregistration.model.User;

@Service
public class UserService {

    private final List<User> users = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);
    private final PasswordEncoder passwordEncoder;

    public UserService(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse registerUser(RegisterRequest request) {
        boolean emailExists = users.stream()
                .anyMatch(user -> user.getEmail().equalsIgnoreCase(request.getEmail()));

        if (emailExists) {
            throw new DuplicateEmailException("Email already registered");
        }

        User user = new User();
        user.setId(idGenerator.getAndIncrement());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setMobileNumber(request.getMobileNumber());

        users.add(user);
        return convertToResponse(user);
    }

    public List<UserResponse> getAllUsers() {
        return users.stream().map(this::convertToResponse).toList();
    }

    public UserResponse getUserById(Long id) {
        return convertToResponse(findUser(id));
    }

    public UserResponse updateUser(Long id, UpdateUserRequest request) {
        User user = findUser(id);

        boolean emailExists = users.stream()
                .anyMatch(existing ->
                        !existing.getId().equals(id)
                        && existing.getEmail().equalsIgnoreCase(request.getEmail()));

        if (emailExists) {
            throw new DuplicateEmailException("Email already registered");
        }

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setMobileNumber(request.getMobileNumber());

        return convertToResponse(user);
    }

    public String deleteUser(Long id) {
        users.remove(findUser(id));
        return "User deleted successfully";
    }

    private User findUser(Long id) {
        return users.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found with ID: " + id));
    }

    private UserResponse convertToResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getMobileNumber()
        );
    }
}
