package com.example.studentmanagement.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.studentmanagement.databinding.FragmentAddStudentBinding
import com.example.studentmanagement.model.Student
import com.example.studentmanagement.viewmodel.StudentViewModel

class AddStudentFragment : Fragment() {

    private var _binding: FragmentAddStudentBinding? = null
    private val binding get() = _binding!!

    private val viewModel: StudentViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddStudentBinding.inflate(inflater, container, false)

        // Khởi tạo student object rỗng cho data binding
        binding.student = Student()

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupClickListeners()
    }

    private fun setupClickListeners() {
        binding.btnSave.setOnClickListener {
            if (validateInput()) {
                val student = Student(
                    mssv = binding.etMssv.text.toString().trim(),
                    hoTen = binding.etHoTen.text.toString().trim(),
                    soDienThoai = binding.etSoDienThoai.text.toString().trim(),
                    diaChi = binding.etDiaChi.text.toString().trim()
                )

                viewModel.addStudent(student)
                Toast.makeText(requireContext(), "Thêm sinh viên thành công", Toast.LENGTH_SHORT).show()
                findNavController().navigateUp()
            }
        }

        binding.btnCancel.setOnClickListener {
            findNavController().navigateUp()
        }
    }

    private fun validateInput(): Boolean {
        with(binding) {
            if (etMssv.text.toString().trim().isEmpty()) {
                etMssv.error = "Vui lòng nhập MSSV"
                etMssv.requestFocus()
                return false
            }

            if (etHoTen.text.toString().trim().isEmpty()) {
                etHoTen.error = "Vui lòng nhập họ tên"
                etHoTen.requestFocus()
                return false
            }

            if (etSoDienThoai.text.toString().trim().isEmpty()) {
                etSoDienThoai.error = "Vui lòng nhập số điện thoại"
                etSoDienThoai.requestFocus()
                return false
            }

            if (etDiaChi.text.toString().trim().isEmpty()) {
                etDiaChi.error = "Vui lòng nhập địa chỉ"
                etDiaChi.requestFocus()
                return false
            }
        }

        return true
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}