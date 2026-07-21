package com.bauti.Controladores;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bauti.Servicios.AuthService;
import com.bauti.utilities.ApiRespuesta;

@RestController
@RequestMapping("api/v1/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiRespuesta<String>> register(@RequestBody RegisterRequest request) {

        String tokenData = authService.register(request.getUsername(), request.getPassword(), request.getRol());
        

        return ResponseEntity.status(HttpStatus.CREATED).body(ApiRespuesta.success("Usuario registrado exitosamente", tokenData, null));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiRespuesta<String>> login(@RequestBody LoginRequest request) {

        String tokenData = authService.login(request.getUsername(), request.getPassword());
        

        return ResponseEntity.ok(ApiRespuesta.success("Login exitoso", tokenData, null));
    }
    
    public static class RegisterRequest {
    	String username;
    	String password;
    	String rol;
    	
		public String getUsername() {
			return username;
		}
		public void setUsername(String username) {
			this.username = username;
		}
		public String getPassword() {
			return password;
		}
		public void setPassword(String password) {
			this.password = password;
		}
		public String getRol() {
			return rol;
		}
		public void setRol(String rol) {
			this.rol = rol;
		}
		public RegisterRequest() {
			super();
		}
		
    }
    
    public static class LoginRequest {
    	String username;
    	String password;
		public String getUsername() {
			return username;
		}
		public void setUsername(String username) {
			this.username = username;
		}
		public String getPassword() {
			return password;
		}
		public void setPassword(String password) {
			this.password = password;
		}
		public LoginRequest() {
			super();
		}
    	
		
    }
}
