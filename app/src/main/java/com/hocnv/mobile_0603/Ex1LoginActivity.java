package com.hocnv.mobile_0603;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class Ex1LoginActivity extends AppCompatActivity {
    private static final int REQ_REGISTER = 1001;

    private EditText edtUsername;
    private EditText edtPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ex1_login);

        edtUsername = findViewById(R.id.edtUsername);
        edtPassword = findViewById(R.id.edtPassword);
        Button btnLogin = findViewById(R.id.btnLogin);
        Button btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> {
            Intent i = new Intent(this, Ex1RegisterActivity.class);
            startActivityForResult(i, REQ_REGISTER);
        });

        btnLogin.setOnClickListener(v -> {
            String u = edtUsername.getText().toString().trim();
            String p = edtPassword.getText().toString();
            if (TextUtils.isEmpty(u) || TextUtils.isEmpty(p)) {
                Toast.makeText(this, "Vui lòng nhập username và password", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent i = new Intent(this, Ex1MainActivity.class);
            i.putExtra("username", u);
            startActivity(i);
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQ_REGISTER && resultCode == RESULT_OK && data != null) {
            String u = data.getStringExtra("username");
            String p = data.getStringExtra("password");
            if (u != null) edtUsername.setText(u);
            if (p != null) edtPassword.setText(p);
            Toast.makeText(this, "Đăng ký thành công, hãy đăng nhập", Toast.LENGTH_SHORT).show();
        }
    }
}

