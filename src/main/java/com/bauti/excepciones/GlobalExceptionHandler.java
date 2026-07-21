package com.bauti.excepciones;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.bauti.utilities.ApiRespuesta;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiRespuesta<Object>> manejarArgumentosInvalidos(IllegalArgumentException ie) {
        ApiRespuesta<Object> respuestaError = ApiRespuesta.error(ie.getMessage(), null);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(respuestaError);
    }
	
	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<ApiRespuesta<Object>> manejarErroresRuntime(RuntimeException e){	
		ApiRespuesta<Object> respuestaError = ApiRespuesta.error(e.getMessage(), null);
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(respuestaError);
	}
}
