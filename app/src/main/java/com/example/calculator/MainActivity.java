package com.example.calculator; // Đảm bảo đúng tên package của bạn

// ... Giữ lại dòng package của bạn ở đây ...

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edtA, edtB;
    Button bCong, bTru, bNhan, bChia, bNext;
    TextView tvKq;
    double ketQua = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Ánh xạ chính xác theo ID trong XML xịn
        edtA = findViewById(R.id.edt_soA);
        edtB = findViewById(R.id.edt_soB);
        bCong = findViewById(R.id.btn_cong);
        bTru = findViewById(R.id.btn_tru);
        bNhan = findViewById(R.id.btn_nhan);
        bChia = findViewById(R.id.btn_chia);
        bNext = findViewById(R.id.btn_chuyen_man_hinh);
        tvKq = findViewById(R.id.txt_ketqua);

        // 2. Thiết lập sự kiện cho TẤT CẢ các nút phép tính
        bCong.setOnClickListener(v -> thucHienTinh('+'));
        bTru.setOnClickListener(v -> thucHienTinh('-'));
        bNhan.setOnClickListener(v -> thucHienTinh('*'));
        bChia.setOnClickListener(v -> thucHienTinh('/'));

        // 3. Chuyển màn hình mang theo kết quả
        bNext.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("KEY_MESSAGE", "Kết quả tính được là: " + ketQua);
            startActivity(intent);
        });
    }

    // Hàm thực hiện tính toán đã fix đầy đủ 4 phép tính
    private void thucHienTinh(char phep) {
        String sA = edtA.getText().toString();
        String sB = edtB.getText().toString();

        // Kiểm tra nếu người dùng chưa nhập số
        if (sA.isEmpty() || sB.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đủ 2 số", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double a = Double.parseDouble(sA);
            double b = Double.parseDouble(sB);

            switch (phep) {
                case '+': ketQua = a + b; break;
                case '-': ketQua = a - b; break;
                case '*': ketQua = a * b; break;
                case '/':
                    if (b == 0) {
                        tvKq.setText("Lỗi: Chia cho 0");
                        ketQua = 0;
                        return;
                    }
                    ketQua = a / b;
                    break;
            }

            // Hiển thị kết quả lên màn hình
            tvKq.setText(String.valueOf(ketQua));

        } catch (Exception e) {
            Toast.makeText(this, "Số nhập vào không hợp lệ", Toast.LENGTH_SHORT).show();
        }
    }
}