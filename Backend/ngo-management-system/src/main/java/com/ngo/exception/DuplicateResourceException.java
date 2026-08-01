package com.ngo.exception;


public class DuplicateResourceException extends RuntimeException {

	// serialVersionUID is a unique version identifier for a Java class that implements Serializable.
	   private static final long serialVersionUID = 1L;
	   
	 public DuplicateResourceException(String message) {
	        super(message);
	    }
}
