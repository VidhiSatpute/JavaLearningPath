package com.example.demo.controller;

import com.example.demo.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtUtil jwtUtil;
    private final UserDetailsService userDetailsService;
    private final AuthenticationManager authenticationManager;

    public AuthController(JwtUtil jwtUtil, UserDetailsService userDetailsService,
            AuthenticationManager authenticationManager) {
        this.jwtUtil = jwtUtil;
        this.userDetailsService = userDetailsService;
        this.authenticationManager = authenticationManager;
    }

    public static record AuthRequest(String username, String password) {
    }

    @PostMapping("/token")
    public ResponseEntity<?> token(@RequestBody AuthRequest request) {
        try {
            var auth = new UsernamePasswordAuthenticationToken(request.username(), request.password());
            authenticationManager.authenticate(auth);
            UserDetails userDetails = userDetailsService.loadUserByUsername(request.username());
            List<String> roles = userDetails.getAuthorities().stream().map(a -> a.getAuthority()).toList();
            String token = jwtUtil.generateToken(userDetails.getUsername(), roles);
            return ResponseEntity.ok(Map.of("token", token));
        } catch (Exception ex) {
            return ResponseEntity.status(401).body(Map.of("error", "invalid credentials"));
        }
    }
}
