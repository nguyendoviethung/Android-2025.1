package com.example.studentmanagement

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import model.Student

class AddStudentActivity : AppCompatActivity() {

    private lateinit var etMssv: EditText
    private lateinit var etHoTen: EditText
    private lateinit var etSoDienThoai: EditText
    private lateinit var etDiaChi: EditText
    private lateinit var btnSave: Button
    private lateinit var btnCancel: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_student)

        supportActionBar?.title = "Thêm sinh viên mới"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        initViews()
        setupListeners()
    }

    private fun initViews() {
        etMssv = findViewById(R.id.etMssv)
        etHoTen = findViewById(R.id.etHoTen)
        etSoDienThoai = findViewById(R.id.etSoDienThoai)
        etDiaChi = findViewById(R.id.etDiaChi)
        btnSave = findViewById(R.id.btnSave)
        btnCancel = findViewById(R.id.btnCancel)
    }

    private fun setupListeners() {
        btnSave.setOnClickListener {
            if (validateInput()) {
                val student = Student(
                    mssv = etMssv.text.toString().trim(),
                    hoTen = etHoTen.text.toString().trim(),
                    soDienThoai = etSoDienThoai.text.toString().trim(),
                    diaChi = etDiaChi.text.toString().trim()
                )

                val intent = Intent()
                intent.putExtra("student", student)
                setResult(RESULT_OK, intent)
                finish()
            }
        }

        btnCancel.setOnClickListener {
            setResult(RESULT_CANCELED)
            finish()
        }
    }

    private fun validateInput(): Boolean {
        if (etMssv.text.toString().trim().isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập MSSV", Toast.LENGTH_SHORT).show()
            etMssv.requestFocus()
            return false
        }

        if (etHoTen.text.toString().trim().isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập họ tên", Toast.LENGTH_SHORT).show()
            etHoTen.requestFocus()
            return false
        }

        if (etSoDienThoai.text.toString().trim().isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập số điện thoại", Toast.LENGTH_SHORT).show()
            etSoDienThoai.requestFocus()
            return false
        }

        if (etDiaChi.text.toString().trim().isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập địa chỉ", Toast.LENGTH_SHORT).show()
            etDiaChi.requestFocus()
            return false
        }

        return true
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}