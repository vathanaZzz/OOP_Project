package com.camsen.service;

import com.camsen.model.User;

/** INTERFACE / DEPENDENCY INVERSION: the UI depends on this, not on a concrete class.
 *  Swap InMemoryAuthService for a database or REST implementation later. */
public interface AuthService {
    User authenticate(String email, String password) throws AuthenticationException;
}
