package com.hocnv.mobile_0603;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Ex6EmailShareActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ex6_email_share);

        TextView tvHint = findViewById(R.id.tvHint);
        EditText edtTo = findViewById(R.id.edtTo);
        EditText edtSubject = findViewById(R.id.edtSubject);
        EditText edtBody = findViewById(R.id.edtBody);
        Button btnSend = findViewById(R.id.btnSend);

        Intent incoming = getIntent();
        if (incoming != null && Intent.ACTION_SEND.equals(incoming.getAction()) && "text/plain".equals(incoming.getType())) {
            String sharedText = incoming.getStringExtra(Intent.EXTRA_TEXT);
            if (!TextUtils.isEmpty(sharedText)) {
                edtBody.setText(sharedText);
                tvHint.setText("Bạn đang mở từ SHARE (ACTION_SEND, text/plain). Nội dung đã được điền sẵn.");
            }
        }

        btnSend.setOnClickListener(v -> {
            String to = edtTo.getText().toString().trim();
            if (TextUtils.isEmpty(to)) {
                Toast.makeText(this, "Vui lòng nhập email người nhận", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_EMAIL, new String[]{to});
            send.putExtra(Intent.EXTRA_SUBJECT, edtSubject.getText().toString());
            send.putExtra(Intent.EXTRA_TEXT, edtBody.getText().toString());

            try {
                startActivity(Intent.createChooser(send, "Chọn ứng dụng Email"));
            } catch (Exception e) {
                Toast.makeText(this, "Không có ứng dụng phù hợp để gửi email", Toast.LENGTH_SHORT).show();
            }
        });
    }
}

