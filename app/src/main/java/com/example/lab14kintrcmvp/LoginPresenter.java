package com.example.lab14kintrcmvp;

import android.os.Handler;

public class LoginPresenter {
    private LoginView view;

    public LoginPresenter(LoginView view) {
        this.view = view;
    }

    public void onLogin(String username, String password) {
        if (view == null) return;

        view.showLoading();

        // Giả lập gọi API kiểm tra đăng nhập mất 2 giây
        new Handler().postDelayed(() -> {
            view.hideLoading();

            if (username.isEmpty() || password.isEmpty()) {
                view.loginFailure("Tài khoản hoặc mật khẩu không được để trống!");
            } else if (username.equals("admin") && password.equals("123456")) {
                view.loginSuccess("Đăng nhập thành công! Chào mừng Khải.");
            } else {
                view.loginFailure("Sai tài khoản hoặc mật khẩu!");
            }
        }, 2000);
    }
}