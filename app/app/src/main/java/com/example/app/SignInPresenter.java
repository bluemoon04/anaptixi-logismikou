package com.example.app;

import com.example.app.domain.*;

public class SignInPresenter {
    private final SignInView view;

    public SignInPresenter(SignInView view) {
        this.view = view;
    }

    public void handleSignIn(String username, String password) {
        if (username.isEmpty() || password.isEmpty()) {
            view.showSignInError("Please fill in all fields");
            return;
        }

        GeneralAccount account = GeneralAccount.getAccount(username);
        if (account != null && account.getPassword().equals(password)) {
            view.showSignInSuccess(username);
        } else {
            view.showSignInError("Invalid username or password");
        }
    }

    public void navigateToRegister() {
        view.navigateToRegister();
    }
}
