package com.example.adrcoban;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    EditText edtName, edtAddress, edtPhone, edtId;
    Button btnAdd, btnView, btnUpdate, btnDelete;
    TextView tvResult;

    DatabaseHandler db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DatabaseHandler(this);

        edtName = findViewById(R.id.edtName);
        edtAddress = findViewById(R.id.edtAddress);
        edtPhone = findViewById(R.id.edtPhone);
        edtId = findViewById(R.id.edtId);

        btnAdd = findViewById(R.id.btnAdd);
        btnView = findViewById(R.id.btnView);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);

        tvResult = findViewById(R.id.tvResult);

        // THÊM
        btnAdd.setOnClickListener(v -> {

            String name = edtName.getText().toString();
            String address = edtAddress.getText().toString();
            String phone = edtPhone.getText().toString();

            Student student = new Student(name, address, phone);
            db.addStudent(student);

            tvResult.setText("Đã thêm sinh viên");
        });

        // XEM
        btnView.setOnClickListener(v -> {

            List<Student> students = db.getAllStudents();

            String data = "";

            for (Student s : students) {
                data += "ID: " + s.getId() +
                        "\nName: " + s.getName() +
                        "\nAddress: " + s.getAddress() +
                        "\nPhone: " + s.getPhone_number() +
                        "\n\n";
            }

            tvResult.setText(data);
        });

        // SỬA
        btnUpdate.setOnClickListener(v -> {

            int id = Integer.parseInt(edtId.getText().toString());
            String name = edtName.getText().toString();
            String address = edtAddress.getText().toString();
            String phone = edtPhone.getText().toString();

            Student student = new Student(id, name, address, phone);

            db.updateStudent(student);

            tvResult.setText("Đã cập nhật sinh viên");
        });

        // XÓA
        btnDelete.setOnClickListener(v -> {

            int id = Integer.parseInt(edtId.getText().toString());

            db.deleteStudent(id);

            tvResult.setText("Đã xóa sinh viên");
        });

    }
}