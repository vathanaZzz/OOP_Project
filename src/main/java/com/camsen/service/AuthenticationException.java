package com.camsen.service;

/** Custom checked exception for failed logins. */
public class AuthenticationException extends Exception {
    public AuthenticationException(String message) { super(message); }
}
