package com.example.lab14kintrcmvp;

public interface LoginView {
    void showLoading();
    void hideLoading();
    void loginSuccess(String message);
    void loginFailure(String error);
}