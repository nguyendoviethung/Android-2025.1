package com.example.qlsv

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    private lateinit var etStudentId: TextInputEditText
    private lateinit var etStudentName: TextInputEditText
    private lateinit var btnAdd: Button
    private lateinit var btnUpdate: Button
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: StudentAdapter

    private val studentList = mutableListOf<Student>()
    private var selectedStudent: Student? = null
    private var selectedPosition: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupRecyclerView()
        setupListeners()
        addSampleData()
    }

    private fun initViews() {
        etStudentId = findViewById(R.id.etStudentId)
        etStudentName = findViewById(R.id.etStudentName)
        btnAdd = findViewById(R.id.btnAdd)
        btnUpdate = findViewById(R.id.btnUpdate)
        recyclerView = findViewById(R.id.recyclerViewStudents)
    }

    private fun setupRecyclerView() {
        adapter = StudentAdapter(
            students = studentList,
            onItemClick = { student ->
                onStudentSelected(student)
            },
            onDeleteClick = { student, position ->
                showDeleteConfirmation(student, position)
            }
        )
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }

    private fun setupListeners() {
        btnAdd.setOnClickListener {
            addStudent()
        }

        btnUpdate.setOnClickListener {
            updateStudent()
        }
    }

    private fun addStudent() {
        val id = etStudentId.text.toString().trim()
        val name = etStudentName.text.toString().trim()

        if (id.isEmpty()) {
            showToast("Vui lòng nhập mã số sinh viên!")
            return
        }

        if (name.isEmpty()) {
            showToast("Vui lòng nhập họ tên!")
            return
        }

        // Check duplicate ID
        if (studentList.any { it.id == id }) {
            showToast("Mã số sinh viên đã tồn tại!")
            return
        }

        val newStudent = Student(id, name)
        adapter.addStudent(newStudent)
        clearInputs()
        showToast("Thêm sinh viên thành công!")

        // Scroll to new item
        recyclerView.smoothScrollToPosition(studentList.size - 1)
    }

    private fun updateStudent() {
        if (selectedStudent == null || selectedPosition == -1) {
            showToast("Vui lòng chọn sinh viên cần cập nhật!")
            return
        }

        val id = etStudentId.text.toString().trim()
        val name = etStudentName.text.toString().trim()

        if (id.isEmpty()) {
            showToast("Vui lòng nhập mã số sinh viên!")
            return
        }

        if (name.isEmpty()) {
            showToast("Vui lòng nhập họ tên!")
            return
        }

        // Check if ID changed and if new ID already exists
        if (id != selectedStudent!!.id && studentList.any { it.id == id }) {
            showToast("Mã số sinh viên đã tồn tại!")
            return
        }

        val updatedStudent = Student(id, name)
        adapter.updateStudent(selectedPosition, updatedStudent)
        showToast("Cập nhật sinh viên thành công!")
        clearInputs()
    }

    private fun onStudentSelected(student: Student) {
        selectedStudent = student
        selectedPosition = studentList.indexOf(student)

        etStudentId.setText(student.id)
        etStudentName.setText(student.name)

        btnUpdate.isEnabled = true
        btnAdd.isEnabled = false
    }

    private fun showDeleteConfirmation(student: Student, position: Int) {
        AlertDialog.Builder(this)
            .setTitle("Xác nhận xóa")
            .setMessage("Bạn có chắc chắn muốn xóa sinh viên ${student.name}?")
            .setPositiveButton("Xóa") { dialog, _ ->
                adapter.removeStudent(position)
                showToast("Đã xóa sinh viên!")

                // Clear selection if deleted student was selected
                if (selectedPosition == position) {
                    clearInputs()
                }
                dialog.dismiss()
            }
            .setNegativeButton("Hủy") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }

    private fun clearInputs() {
        etStudentId.text?.clear()
        etStudentName.text?.clear()
        etStudentId.clearFocus()
        etStudentName.clearFocus()

        selectedStudent = null
        selectedPosition = -1

        btnUpdate.isEnabled = false
        btnAdd.isEnabled = true

        adapter.clearSelection()
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    private fun addSampleData() {
        val sampleStudents = listOf(
            Student("20200001", "Nguyễn Văn A"),
            Student("20200002", "Trần Thị B"),
            Student("20200003", "Lê Văn C"),
            Student("20200004", "Phạm Thị D"),
            Student("20200005", "Hoàng Văn E")
        )

        studentList.addAll(sampleStudents)
        adapter.notifyDataSetChanged()
    }
}