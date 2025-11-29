package com.upiiz.deportes.controllers;

import com.upiiz.deportes.config.JwtService;
import com.upiiz.deportes.dtos.AuthModels.*;
import com.upiiz.deportes.entities.Role;
import com.upiiz.deportes.entities.Usuario;
import com.upiiz.deportes.services.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UsuarioService usuarioService;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthController(UsuarioService usuarioService, JwtService jwtService, AuthenticationManager authenticationManager) {
        this.usuarioService = usuarioService;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {

        Usuario usuario = new Usuario();
        usuario.setUsername(request.getUsername());
        usuario.setPassword(request.getPassword());


        try {
            usuario.setRole(Role.valueOf(request.getRole()));
        } catch (Exception e) {
            usuario.setRole(Role.USER);
        }

        usuarioService.save(usuario);


        String token = jwtService.generateToken(usuario);
        return ResponseEntity.ok(new AuthResponse(token));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );


        Usuario usuario = (Usuario) usuarioService.loadUserByUsername(request.getUsername());
        String token = jwtService.generateToken(usuario);

        return ResponseEntity.ok(new AuthResponse(token));
    }
}