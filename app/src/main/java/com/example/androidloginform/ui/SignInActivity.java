package com.example.androidloginform.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.androidloginform.FullScreen;
import com.example.androidloginform.R;
import com.example.androidloginform.animation;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Objects;

public class SignInActivity extends FullScreen {
    ImageView ivLogo;
    LinearLayout llLoginContainer, llLoginForm;
    TextInputEditText tietUsername, tietPassword;
    TextView tvSignIn, tvForgotPassword, tvSignUp;
    View viewDivider;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);

        ivLogo = findViewById(R.id.iv_logo);
        llLoginContainer = findViewById(R.id.ll_login_container);
        llLoginForm = findViewById(R.id.ll_login_form);
        viewDivider = findViewById(R.id.view_divider);

        tietUsername = findViewById(R.id.tiet_username);
        tietPassword = findViewById(R.id.tiet_password);

        tvSignIn = findViewById(R.id.tv_sign_in);
        tvForgotPassword = findViewById(R.id.tv_forgot_password);
        tvSignUp = findViewById(R.id.tv_sign_up);

        animation.slideUpFadeIn(ivLogo, 0);
        animation.slideUpFadeIn(llLoginContainer, 150);

        tvSignIn.setOnClickListener(v -> {
            animation.btnClick(tvSignIn);
            String user = Objects.requireNonNull(tietUsername.getText()).toString().trim();
            String pass = Objects.requireNonNull(tietPassword.getText()).toString().trim();

            if(user.isEmpty() || pass.isEmpty()){
                Toast.makeText(this, "Please fill in all the information.", Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(this, "User: " + user + " - Pass: " + pass, Toast.LENGTH_SHORT).show();
            // Logic login
        });

        tvForgotPassword.setOnClickListener(v -> {
            animation.btnClick(tvForgotPassword);
            // Logic Forgot Password
        });

        tvSignUp.setOnClickListener(v -> {
            animation.btnClick(tvSignUp);
            startActivity(new Intent(SignInActivity.this, SignUpActivity.class));
        });
    }
}