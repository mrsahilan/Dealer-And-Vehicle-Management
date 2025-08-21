package com.dealership.exception;

public class InvalidDealerDataException extends RuntimeException 
{
    public InvalidDealerDataException(String message) 
    {
        super(message);
    }
}
