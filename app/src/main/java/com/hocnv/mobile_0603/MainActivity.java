package com.hocnv.mobile_0603;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnEx1 = findViewById(R.id.btnEx1);
        Button btnEx2 = findViewById(R.id.btnEx2);
        Button btnEx3 = findViewById(R.id.btnEx3);
        Button btnEx4 = findViewById(R.id.btnEx4);
        Button btnEx5 = findViewById(R.id.btnEx5);
        Button btnEx6 = findViewById(R.id.btnEx6);
        Button btnEx7 = findViewById(R.id.btnEx7);

        btnEx1.setOnClickListener(v -> startActivity(new Intent(this, Ex1LoginActivity.class)));
        btnEx2.setOnClickListener(v -> startActivity(new Intent(this, Ex2DialActivity.class)));
        btnEx3.setOnClickListener(v -> startActivity(new Intent(this, Ex3PickImageActivity.class)));
        btnEx4.setOnClickListener(v -> startActivity(new Intent(this, Ex4CameraActivity.class)));
        btnEx5.setOnClickListener(v -> startActivity(new Intent(this, Ex5EmailActivity.class)));
        btnEx6.setOnClickListener(v -> startActivity(new Intent(this, Ex6EmailShareActivity.class)));
        btnEx7.setOnClickListener(v -> startActivity(new Intent(this, Ex7ServiceActivity.class)));
    }
}