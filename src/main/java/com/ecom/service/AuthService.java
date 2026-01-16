package com.ecom.service;

import com.ecom.dto.AuthResponse;
import com.ecom.dto.LoginRequest;
import com.ecom.dto.RegisterRequest;
import com.ecom.model.RoleName;
import com.ecom.model.User;
import com.ecom.repository.RoleRepository;
import com.ecom.repository.UserRepository;
import com.ecom.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtil;
    private final RefreshTokenService refreshTokenService;

    public void register(RegisterRequest registerRequest) throws BadRequestException {
        if (userRepository.existsByEmail(registerRequest.email())){
            throw new BadRequestException("Email already exists");
        }

        User user=new User();
        user.setEmail(registerRequest.email());
        user.setFullName(registerRequest.fullName());
        user.setPassword(encoder.encode(registerRequest.password()));
        user.setRole(Set.of(roleRepository.findByName(RoleName.ROLE_CUSTOMER)));

        userRepository.save(user);

    }

    public AuthResponse login(LoginRequest request){
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new UnauthorizedException("Invalid credentials"));

        if (!encoder.matches(request.password(), user.getPassword()))
            throw new UnauthorizedException("Invalid credentials");

        String access = jwtUtil.generateToken(user.getEmail());
        String refresh = refreshTokenService.create(user);

        return new AuthResponse(access, refresh);
    }



}
