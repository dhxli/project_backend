package ru.isu.backend.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.isu.backend.dto.request.LoginRequest;
import ru.isu.backend.dto.request.RegisterRequest;
import ru.isu.backend.dto.request.UpdateProfileRequest;
import ru.isu.backend.dto.response.AuthResponse;
import ru.isu.backend.dto.response.UserResponse;
import ru.isu.backend.entity.User;
import ru.isu.backend.exception.BadRequestException;
import ru.isu.backend.exception.ResourceNotFoundException;
import ru.isu.backend.repository.UserRepository;
import ru.isu.backend.security.JwtTokenProvider;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider tokenProvider;

    @Transactional
    public AuthResponse register(RegisterRequest request) {

        if ((request.getEmail() == null || request.getEmail().trim().isEmpty()) &&
                (request.getPhone() == null || request.getPhone().trim().isEmpty())) {
            throw new BadRequestException("Укажите хотя бы Email или Телефон");
        }

        if (request.getEmail() != null && !request.getEmail().trim().isEmpty() &&
                userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email уже занят");
        }

        if (request.getPhone() != null && !request.getPhone().trim().isEmpty() &&
                userRepository.existsByPhone(request.getPhone())) {
            throw new BadRequestException("Телефон уже занят");
        }

        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail() != null && !request.getEmail().trim().isEmpty() ? request.getEmail() : null);
        user.setPhone(request.getPhone() != null && !request.getPhone().trim().isEmpty() ? request.getPhone() : null);
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setRole("USER");

        User savedUser = userRepository.save(user);

        String login = (request.getEmail() != null && !request.getEmail().trim().isEmpty())
                ? request.getEmail() : request.getPhone();

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(login, request.getPassword())
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = tokenProvider.generateToken(authentication);

        AuthResponse response = new AuthResponse();
        response.setToken(jwt);
        response.setType("Bearer");
        response.setUser(mapToUserResponse(savedUser));

        return response;
    }

    @Transactional
    public AuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getLogin(), request.getPassword())
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = tokenProvider.generateToken(authentication);

        User user = userRepository.findByEmailOrPhone(request.getLogin())
                .orElseThrow(() -> new ResourceNotFoundException("Пользователь не найден"));

        AuthResponse response = new AuthResponse();
        response.setToken(jwt);
        response.setType("Bearer");
        response.setUser(mapToUserResponse(user));

        return response;
    }

    public User getCurrentUser(String login) {
        return userRepository.findByEmailOrPhone(login)
                .orElseThrow(() -> new ResourceNotFoundException("Пользователь не найден"));
    }

    @Transactional
    public UserResponse updateProfile(String login, UpdateProfileRequest request) {
        User user = getCurrentUser(login);

        if (request.getFullName() != null && !request.getFullName().trim().isEmpty()) {
            user.setFullName(request.getFullName());
        }
        if (request.getPhone() != null && !request.getPhone().trim().isEmpty()) {
            if (userRepository.existsByPhone(request.getPhone()) && !request.getPhone().equals(user.getPhone())) {
                throw new BadRequestException("Телефон уже занят");
            }
            user.setPhone(request.getPhone());
        }
        if (request.getEmail() != null && !request.getEmail().trim().isEmpty()) {
            if (userRepository.existsByEmail(request.getEmail()) && !request.getEmail().equals(user.getEmail())) {
                throw new BadRequestException("Email уже занят");
            }
            user.setEmail(request.getEmail());
        }
        if (request.getBio() != null) {
            user.setBio(request.getBio());
        }
        if (request.getCarBrand() != null) {
            user.setCarBrand(request.getCarBrand());
        }
        if (request.getCarModel() != null) {
            user.setCarModel(request.getCarModel());
        }
        if (request.getCarNumber() != null) {
            user.setCarNumber(request.getCarNumber());
        }
        if (request.getCarColor() != null) {
            user.setCarColor(request.getCarColor());
        }
        if (request.getFuelConsumption() != null) {
            user.setFuelConsumption(request.getFuelConsumption());
        }

        User updatedUser = userRepository.save(user);
        return mapToUserResponse(updatedUser);
    }

    public UserResponse getUserResponse(String login) {
        User user = getCurrentUser(login);
        return mapToUserResponse(user);
    }

    private UserResponse mapToUserResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setFullName(user.getFullName());
        response.setEmail(user.getEmail());
        response.setPhone(user.getPhone());
        response.setBio(user.getBio());
        response.setCarBrand(user.getCarBrand());
        response.setCarModel(user.getCarModel());
        response.setCarNumber(user.getCarNumber());
        response.setCarColor(user.getCarColor());
        response.setFuelConsumption(user.getFuelConsumption());
        return response;
    }
}