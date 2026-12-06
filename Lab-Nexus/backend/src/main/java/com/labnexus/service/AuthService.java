package com.labnexus.service;

import com.labnexus.dto.AuthDtos;
import com.labnexus.entity.Organization;
import com.labnexus.entity.Role;
import com.labnexus.entity.RoleName;
import com.labnexus.entity.UserAccount;
import com.labnexus.repository.OrganizationRepository;
import com.labnexus.repository.RoleRepository;
import com.labnexus.repository.UserRepository;
import com.labnexus.security.JwtService;
import java.util.Map;
import java.util.Set;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final OrganizationRepository organizationRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, OrganizationRepository organizationRepository,
                       RoleRepository roleRepository, PasswordEncoder passwordEncoder,
                       AuthenticationManager authenticationManager, JwtService jwtService) {
        this.userRepository = userRepository;
        this.organizationRepository = organizationRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public AuthDtos.AuthResponse login(AuthDtos.LoginRequest req) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(req.email(), req.password()));
        UserAccount user = userRepository.findByEmail(req.email()).orElseThrow();
        String token = jwtService.generateToken(user.getEmail(), Map.of("uid", user.getId()));
        return new AuthDtos.AuthResponse(token, user.getEmail(), user.getFullName());
    }

    public AuthDtos.AuthResponse register(AuthDtos.RegisterRequest req) {
        if (userRepository.findByEmail(req.email()).isPresent()) {
            throw new IllegalArgumentException("Email already in use");
        }
        Organization org = organizationRepository.findById(req.organizationId()).orElseThrow();
        Role role = roleRepository.findByName(RoleName.READ_ONLY).orElseThrow();
        UserAccount user = new UserAccount();
        user.setEmail(req.email());
        user.setFullName(req.fullName());
        user.setPasswordHash(passwordEncoder.encode(req.password()));
        user.setOrganization(org);
        user.setRoles(Set.of(role));
        user.setEnabled(true);
        userRepository.save(user);
        String token = jwtService.generateToken(user.getEmail(), Map.of("uid", user.getId()));
        return new AuthDtos.AuthResponse(token, user.getEmail(), user.getFullName());
    }
}
