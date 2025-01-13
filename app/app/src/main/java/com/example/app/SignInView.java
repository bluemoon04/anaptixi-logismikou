package com.example.app;
public interface SignInView {
    void showSignInSuccess(String username);
    void showSignInError(String message);
    void navigateToRegister();
}