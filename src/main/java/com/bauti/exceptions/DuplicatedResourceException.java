package com.bauti.exceptions;

public class DuplicatedResourceException extends RuntimeException{
	private static final long serialVersionUID = 1L;
	public DuplicatedResourceException() {
        super();
    }
	
    public DuplicatedResourceException(String message) {
        super(message);
    }
    
    public DuplicatedResourceException(String message, Throwable cause) {
        super(message, cause);
    }

}