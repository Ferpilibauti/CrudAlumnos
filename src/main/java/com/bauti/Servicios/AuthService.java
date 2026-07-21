package com.bauti.Servicios;


public interface AuthService {

	public String register(String username, String password, String rol);
	
	public String login(String username, String password);
}
