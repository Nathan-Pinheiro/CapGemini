package org.example.exceptions;

public class UnexistingObjectException extends Exception
{
    public UnexistingObjectException(String message)
    {
        super(message);
    }
}
