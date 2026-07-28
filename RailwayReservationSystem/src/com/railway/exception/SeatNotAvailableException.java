package com.railway.exception;

//CUSTOM CHECKED EXCEPTION - shows Exception Handling (OOP concept)
public class SeatNotAvailableException extends Exception
     {

	    public SeatNotAvailableException(String message) {
	        super(message);
	    }
	}

