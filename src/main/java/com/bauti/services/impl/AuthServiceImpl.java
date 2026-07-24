package com.bauti.services.impl;

import java.util.HashMap;
import java.util.Map;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.bauti.entities.Rol;
import com.bauti.entities.Usuario;
import com.bauti.jwt.JwtService;
import com.bauti.repositories.UsuarioRepository;
import com.bauti.services.AuthService;



@Service
public class AuthServiceImpl implements AuthService{
	private final UsuarioRepository usuarioRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public AuthServiceImpl(UsuarioRepository usuarioRepository, JwtService jwtService, 
                       PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager) {
        this.usuarioRepository = usuarioRepository;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
    }

    public String register(String username, String password, String rol) {
        
        Usuario user = new Usuario();
        user.setUsername(username);
        
        user.setPassword(passwordEncoder.encode(password));

        user.setRol(Rol.USER);

        user = usuarioRepository.save(user);
        
        Map<String, Object> extraClaims = new HashMap<>();
        extraClaims.put("rol", user.getRol().name());
        extraClaims.put("userId", user.getId());
        
        String jwtToken = jwtService.createToken(extraClaims, username);
        return jwtToken;
    }

    public String login(String username, String password) { 
        // Si la contraseña es incorrecta, esto lanzará una excepción (BadCredentialsException)
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        username,
                        password
                )
        );


        Usuario user = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado")); 

        Map<String, Object> extraClaims = new HashMap<>();
        extraClaims.put("rol", user.getRol().name());
        extraClaims.put("userId", user.getId());
        String jwtToken = jwtService.createToken(extraClaims, username);
        return jwtToken;
    }
}