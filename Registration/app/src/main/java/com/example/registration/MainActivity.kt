package com.example.registration

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : AppCompatActivity() {
    private lateinit var edtFirstName: EditText
    private lateinit var edtLastName: EditText
    private lateinit var radioMale: RadioButton
    private lateinit var radioFemale: RadioButton
    private lateinit var radioGroupGender: RadioGroup
    private lateinit var edtBirthday: EditText
    private lateinit var btnSelect: Button
    private lateinit var datePickerContainer: LinearLayout
    private lateinit var datePicker: DatePicker
    private lateinit var btnConfirmDate: Button
    private lateinit var edtAddress: EditText
    private lateinit var edtEmail: EditText
    private lateinit var chkAgree: CheckBox
    private lateinit var btnRegister: Button

    private var isDatePickerVisible = false
    private val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    private val calendar = Calendar.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Khởi tạo views
        initViews()

        // Thiết lập sự kiện
        setupEvents()
    }

    private fun initViews() {
        edtFirstName = findViewById(R.id.edtFirstName)
        edtLastName = findViewById(R.id.edtLastName)
        radioMale = findViewById(R.id.radioMale)
        radioFemale = findViewById(R.id.radioFemale)
        radioGroupGender = findViewById(R.id.radioGroupGender)
        edtBirthday = findViewById(R.id.edtBirthday)
        btnSelect = findViewById(R.id.btnSelect)
        datePickerContainer = findViewById(R.id.datePickerContainer)
        datePicker = findViewById(R.id.datePicker)
        btnConfirmDate = findViewById(R.id.btnConfirmDate)
        edtAddress = findViewById(R.id.edtAddress)
        edtEmail = findViewById(R.id.edtEmail)
        chkAgree = findViewById(R.id.chkAgree)
        btnRegister = findViewById(R.id.btnRegister)

        // Ẩn date picker ban đầu
        datePickerContainer.visibility = View.GONE

        // Ngăn người dùng nhập trực tiếp vào birthday
        edtBirthday.isFocusable = false
        edtBirthday.isClickable = true
        edtBirthday.isCursorVisible = false

        // Thiết lập ngày hiện tại cho DatePicker
        val today = Calendar.getInstance()
        datePicker.init(
            today.get(Calendar.YEAR),
            today.get(Calendar.MONTH),
            today.get(Calendar.DAY_OF_MONTH),
            null
        )

        // Giới hạn chỉ chọn ngày trong quá khứ
        datePicker.maxDate = System.currentTimeMillis()
    }

    private fun setupEvents() {
        // Sự kiện nút Select - Hiện/Ẩn DatePicker
        btnSelect.setOnClickListener {
            toggleDatePicker()
        }

        // Sự kiện khi click vào EditText Birthday
        edtBirthday.setOnClickListener {
            if (!isDatePickerVisible) {
                showDatePicker()
            }
            resetBackgroundColor(edtBirthday)
        }

        // Sự kiện nút Confirm Date
        btnConfirmDate.setOnClickListener {
            confirmDate()
        }

        // Sự kiện nút Register
        btnRegister.setOnClickListener {
            validateAndRegister()
        }

        // Reset màu nền khi người dùng nhập
        edtFirstName.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) resetBackgroundColor(edtFirstName)
        }
        edtLastName.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) resetBackgroundColor(edtLastName)
        }
        edtAddress.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) resetBackgroundColor(edtAddress)
        }
        edtEmail.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) resetBackgroundColor(edtEmail)
        }
    }

    private fun toggleDatePicker() {
        if (isDatePickerVisible) {
            hideDatePicker()
        } else {
            showDatePicker()
        }
    }

    private fun showDatePicker() {
        datePickerContainer.visibility = View.VISIBLE
        isDatePickerVisible = true
        btnSelect.text = "Hide"

        Toast.makeText(this, "📅 Chọn ngày và nhấn Confirm", Toast.LENGTH_SHORT).show()
    }

    private fun hideDatePicker() {
        datePickerContainer.visibility = View.GONE
        isDatePickerVisible = false
        btnSelect.text = "Select"
    }

    private fun confirmDate() {
        // Lấy ngày từ DatePicker
        val day = datePicker.dayOfMonth
        val month = datePicker.month
        val year = datePicker.year

        // Tạo Calendar và format ngày
        calendar.set(year, month, day)
        val selectedDate = dateFormat.format(calendar.time)

        // Điền vào EditText
        edtBirthday.setText(selectedDate)

        // Hiện thông báo
        Toast.makeText(this, "✅ Đã chọn: $selectedDate", Toast.LENGTH_SHORT).show()

        // Ẩn DatePicker
        hideDatePicker()
    }

    private fun validateAndRegister() {
        var isValid = true

        // Reset tất cả màu nền
        resetAllBackgrounds()

        // Kiểm tra First Name
        if (edtFirstName.text.toString().trim().isEmpty()) {
            edtFirstName.setBackgroundColor(Color.parseColor("#FFCDD2"))
            isValid = false
        }

        // Kiểm tra Last Name
        if (edtLastName.text.toString().trim().isEmpty()) {
            edtLastName.setBackgroundColor(Color.parseColor("#FFCDD2"))
            isValid = false
        }

        // Kiểm tra Gender
        if (radioGroupGender.checkedRadioButtonId == -1) {
            Toast.makeText(this, "⚠️ Vui lòng chọn giới tính!", Toast.LENGTH_SHORT).show()
            isValid = false
        }

        // Kiểm tra Birthday
        if (edtBirthday.text.toString().trim().isEmpty()) {
            edtBirthday.setBackgroundColor(Color.parseColor("#FFCDD2"))
            isValid = false
        }

        // Kiểm tra Address
        if (edtAddress.text.toString().trim().isEmpty()) {
            edtAddress.setBackgroundColor(Color.parseColor("#FFCDD2"))
            isValid = false
        }

        // Kiểm tra Email
        if (edtEmail.text.toString().trim().isEmpty()) {
            edtEmail.setBackgroundColor(Color.parseColor("#FFCDD2"))
            isValid = false
        } else if (!isValidEmail(edtEmail.text.toString())) {
            edtEmail.setBackgroundColor(Color.parseColor("#FFCDD2"))
            Toast.makeText(this, "⚠️ Email không hợp lệ!", Toast.LENGTH_SHORT).show()
            isValid = false
        }

        // Kiểm tra Terms of Use
        if (!chkAgree.isChecked) {
            Toast.makeText(this, "⚠️ Vui lòng đồng ý với điều khoản!", Toast.LENGTH_SHORT).show()
            isValid = false
        }

        // Nếu tất cả hợp lệ
        if (isValid) {
            val gender = if (radioMale.isChecked) "Male" else "Female"

            // Hiện dialog thông báo thành công
            val builder = android.app.AlertDialog.Builder(this)
            builder.setTitle("✅ ĐĂNG KÝ THÀNH CÔNG!")
            builder.setMessage("""
                Họ: ${edtFirstName.text}
                Tên: ${edtLastName.text}
                Giới tính: $gender
                Ngày sinh: ${edtBirthday.text}
                Địa chỉ: ${edtAddress.text}
                Email: ${edtEmail.text}
            """.trimIndent())
            builder.setPositiveButton("OK") { dialog, _ ->
                dialog.dismiss()
                // Có thể reset form
                // resetForm()
            }
            builder.show()
        } else {
            Toast.makeText(this, "❌ Vui lòng điền đầy đủ thông tin!", Toast.LENGTH_LONG).show()
        }
    }

    private fun resetAllBackgrounds() {
        resetBackgroundColor(edtFirstName)
        resetBackgroundColor(edtLastName)
        resetBackgroundColor(edtBirthday)
        resetBackgroundColor(edtAddress)
        resetBackgroundColor(edtEmail)
    }

    private fun resetBackgroundColor(editText: EditText) {
        editText.setBackgroundColor(Color.parseColor("#EEEEEE"))
    }

    private fun isValidEmail(email: String): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    private fun resetForm() {
        edtFirstName.text.clear()
        edtLastName.text.clear()
        radioGroupGender.clearCheck()
        edtBirthday.text.clear()
        edtAddress.text.clear()
        edtEmail.text.clear()
        chkAgree.isChecked = false
        resetAllBackgrounds()
        hideDatePicker()
    }
}