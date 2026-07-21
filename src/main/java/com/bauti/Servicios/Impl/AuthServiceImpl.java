package com.bauti.Servicios.Impl;

import java.util.HashMap;
import java.util.Map;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.bauti.Jwt.JwtService;
import com.bauti.Entidades.Rol;
import com.bauti.Entidades.Usuario;
import com.bauti.Repositorios.UsuarioRepository;
import com.bauti.Servicios.AuthService;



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
        //Ta mal
        user.setRol(rol == Rol.ADMIN.toString() ? Rol.ADMIN : Rol.USER); 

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
                .orElseThrow(); // ya sabemos que existe porque el manager lo validó

        Map<String, Object> extraClaims = new HashMap<>();
        extraClaims.put("rol", user.getRol().name());
        extraClaims.put("userId", user.getId());
        String jwtToken = jwtService.createToken(extraClaims, username);
        return jwtToken;
    }
}