package com.bauti.exceptions;

import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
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
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiRespuesta<Object>> manejarErroresValidacion(MethodArgumentNotValidException e){
		String mensaje = e.getFieldErrors().stream().map(FieldError::getDefaultMessage).collect(Collectors.joining("; "));
		ApiRespuesta<Object> respuestaError = ApiRespuesta.error(mensaje, null);
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(respuestaError);
	}
	
	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<ApiRespuesta<Object>> manejarErroresRuntime(RuntimeException e){	
		ApiRespuesta<Object> respuestaError = ApiRespuesta.error(e.getMessage(), null);
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(respuestaError);
	}
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiRespuesta<Object>> manejarErroresNotFound(ResourceNotFoundException e){
		ApiRespuesta<Object> respuestaError = ApiRespuesta.error(e.getMessage(), null);
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(respuestaError);
	}
	
	@ExceptionHandler(DuplicatedResourceException.class)
	public ResponseEntity<ApiRespuesta<Object>> manejarErroresDuplicated(DuplicatedResourceException e){
		ApiRespuesta<Object> respuestaError = ApiRespuesta.error(e.getMessage(), null);
		return ResponseEntity.status(HttpStatus.CONFLICT).body(respuestaError);
	}
}
