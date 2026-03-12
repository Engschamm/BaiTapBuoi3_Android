package org.coolstytes.simplecalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // 1. Khai báo các thành phần giao diện
    EditText edtA, edtB;
    Button btnC, btnT, btnN, btnCh;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 2. Ánh xạ (Mapping)
        edtA = findViewById(R.id.edtSoA);
        edtB = findViewById(R.id.edtSoB);
        btnC = findViewById(R.id.btnCong);
        btnT = findViewById(R.id.btnTru);
        btnN = findViewById(R.id.btnNhan);
        btnCh = findViewById(R.id.btnChia);
        tvResult = findViewById(R.id.txtKetQua);

        // 3. Xử lý sự kiện cho từng nút
        btnC.setOnClickListener(v -> tinhToan('+'));
        btnT.setOnClickListener(v -> tinhToan('-'));
        btnN.setOnClickListener(v -> tinhToan('*'));
        btnCh.setOnClickListener(v -> tinhToan('/'));
    }

    private void tinhToan(char phepTinh) {
        // Lấy dữ liệu từ EditText
        String sA = edtA.getText().toString();
        String sB = edtB.getText().toString();

        // Kiểm tra nếu người dùng để trống
        if (sA.isEmpty() || sB.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đủ 2 số", Toast.LENGTH_SHORT).show();
            return;
        }

        double a = Double.parseDouble(sA);
        double b = Double.parseDouble(sB);
        double kq = 0;

        switch (phepTinh) {
            case '+': kq = a + b; break;
            case '-': kq = a - b; break;
            case '*': kq = a * b; break;
            case '/':
                if (b == 0) {
                    tvResult.setText("Lỗi: Chia cho 0!");
                    return;
                }
                kq = a / b;
                break;
        }

        tvResult.setText("Kết quả: " + kq);
    }
}