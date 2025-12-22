package com.example.studentmanagement

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import model.Student

class MainActivity : AppCompatActivity() {

    private lateinit var listView: ListView
    private lateinit var adapter: StudentAdapter
    private val studentList = mutableListOf<Student>()

    companion object {
        const val REQUEST_ADD_STUDENT = 1
        const val REQUEST_EDIT_STUDENT = 2
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Khởi tạo dữ liệu mẫu
        initSampleData()

        listView = findViewById(R.id.listViewStudents)
        adapter = StudentAdapter(this, studentList)
        listView.adapter = adapter

        // Xử lý sự kiện click vào item
        listView.setOnItemClickListener { _, _, position, _ ->
            val student = studentList[position]
            val intent = Intent(this, StudentDetailActivity::class.java)
            intent.putExtra("student", student)
            intent.putExtra("position", position)
            startActivityForResult(intent, REQUEST_EDIT_STUDENT)
        }
    }

    private fun initSampleData() {
        studentList.add(Student("SV001", "Nguyễn Văn An", "0901234567", "Hà Nội"))
        studentList.add(Student("SV002", "Trần Thị Bình", "0912345678", "Hồ Chí Minh"))
        studentList.add(Student("SV003", "Lê Văn Cường", "0923456789", "Đà Nẵng"))
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_add_student -> {
                val intent = Intent(this, AddStudentActivity::class.java)
                startActivityForResult(intent, REQUEST_ADD_STUDENT)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (resultCode == RESULT_OK && data != null) {
            when (requestCode) {
                REQUEST_ADD_STUDENT -> {
                    val newStudent = data.getParcelableExtra<Student>("student")
                    newStudent?.let {
                        studentList.add(it)
                        adapter.notifyDataSetChanged()
                    }
                }
                REQUEST_EDIT_STUDENT -> {
                    val updatedStudent = data.getParcelableExtra<Student>("student")
                    val position = data.getIntExtra("position", -1)
                    if (updatedStudent != null && position != -1) {
                        studentList[position] = updatedStudent
                        adapter.notifyDataSetChanged()
                    }
                }
            }
        }
    }
}