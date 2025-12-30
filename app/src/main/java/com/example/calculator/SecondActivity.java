package com.example.calculator;

// ... dòng package giữ nguyên ...
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView txtMessage = findViewById(R.id.txtMessage);
        Button btnBack = findViewById(R.id.btnBack);

        // Nhận dữ liệu từ màn hình 1
        String data = getIntent().getStringExtra("KEY_MESSAGE");
        txtMessage.setText(data);

        // Bấm nút quay lại
        btnBack.setOnClickListener(v -> finish());
    }
}