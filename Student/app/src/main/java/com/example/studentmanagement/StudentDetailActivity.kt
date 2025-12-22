package com.example.studentmanagement

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import model.Student

class StudentDetailActivity : AppCompatActivity() {

    private lateinit var etMssv: EditText
    private lateinit var etHoTen: EditText
    private lateinit var etSoDienThoai: EditText
    private lateinit var etDiaChi: EditText
    private lateinit var btnUpdate: Button
    private lateinit var btnCancel: Button

    private var student: Student? = null
    private var position: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_detail)

        supportActionBar?.title = "Chi tiết sinh viên"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        initViews()
        loadStudentData()
        setupListeners()
    }

    private fun initViews() {
        etMssv = findViewById(R.id.etMssv)
        etHoTen = findViewById(R.id.etHoTen)
        etSoDienThoai = findViewById(R.id.etSoDienThoai)
        etDiaChi = findViewById(R.id.etDiaChi)
        btnUpdate = findViewById(R.id.btnUpdate)
        btnCancel = findViewById(R.id.btnCancel)
    }

    private fun loadStudentData() {
        student = intent.getParcelableExtra("student")
        position = intent.getIntExtra("position", -1)

        student?.let {
            etMssv.setText(it.mssv)
            etHoTen.setText(it.hoTen)
            etSoDienThoai.setText(it.soDienThoai)
            etDiaChi.setText(it.diaChi)
        }
    }

    private fun setupListeners() {
        btnUpdate.setOnClickListener {
            if (validateInput()) {
                val updatedStudent = Student(
                    mssv = etMssv.text.toString().trim(),
                    hoTen = etHoTen.text.toString().trim(),
                    soDienThoai = etSoDienThoai.text.toString().trim(),
                    diaChi = etDiaChi.text.toString().trim()
                )

                val intent = Intent()
                intent.putExtra("student", updatedStudent)
                intent.putExtra("position", position)
                setResult(RESULT_OK, intent)
                Toast.makeText(this, "Cập nhật thành công", Toast.LENGTH_SHORT).show()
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