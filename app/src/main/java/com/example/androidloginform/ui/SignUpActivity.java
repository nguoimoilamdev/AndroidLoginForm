package com.example.androidloginform.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.androidloginform.FullScreen;
import com.example.androidloginform.R;
import com.example.androidloginform.animation;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.google.android.material.textfield.TextInputEditText;

public class SignUpActivity extends FullScreen {

    ImageButton btnClose;
    TextView txtTitleCreateAccount, txtSubTitleRegistration, btnSignUp;
    LinearLayout lytRegisterContainer, lytRegisterForm;
    TextInputEditText edtFirstName, edtLastName, edtEmail, edtUsername, edtPassword, edtConfirmPassword;
    MaterialCheckBox chkAgreeTerms;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        btnClose = findViewById(R.id.btnClose);
        txtTitleCreateAccount = findViewById(R.id.txtTitleCreateAccount);
        txtSubTitleRegistration = findViewById(R.id.txtSubTitleRegistration);
        btnSignUp = findViewById(R.id.btnSignUp);

        lytRegisterContainer = findViewById(R.id.lytRegisterContainer);
        lytRegisterForm = findViewById(R.id.lytRegisterForm);

        edtFirstName = findViewById(R.id.edtFirstName);
        edtLastName = findViewById(R.id.edtLastName);
        edtEmail = findViewById(R.id.edtEmail);
        edtUsername = findViewById(R.id.edtUsername);
        edtPassword = findViewById(R.id.edtPassword);
        edtConfirmPassword = findViewById(R.id.edtConfirmPassword);

        chkAgreeTerms = findViewById(R.id.chkAgreeTerms);

        animation.slideUpFadeIn(btnClose, 0);
        animation.slideUpFadeIn(txtTitleCreateAccount, 100);
        animation.slideUpFadeIn(txtSubTitleRegistration, 200);
        animation.slideUpFadeIn(lytRegisterContainer, 300);

        btnClose.setOnClickListener(v -> {
            animation.btnClick(btnClose);
            // add logic
            startActivity(new Intent(SignUpActivity.this, SignInActivity.class));
            finish();
        });
        btnSignUp.setOnClickListener(v -> {
            animation.btnClick(btnSignUp);
            // add logic
        });

    }
}