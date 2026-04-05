package com.mayur.service;

import com.mayur.exception.UserException;
import com.mayur.payload.dto.UserDTO;
import com.mayur.payload.response.AuthResponse;

public interface AuthService {
    AuthResponse login(String username, String password) throws UserException;
    AuthResponse signup(UserDTO req) throws UserException;
    void verifyEmailToken(String token, String email) throws UserException;
    void resendVerificationEmail(String email) throws UserException;
    void createPasswordResetToken(String email) throws UserException;
    void resetPassword(String token, String newPassword);
}
