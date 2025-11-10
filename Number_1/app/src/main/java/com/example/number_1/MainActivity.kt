package com.example.number_1


import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var editTextNumber: EditText
    private lateinit var radioGroup: RadioGroup
    private lateinit var radioEven: RadioButton
    private lateinit var radioOdd: RadioButton
    private lateinit var radioPerfectSquare: RadioButton
    private lateinit var radioPrime: RadioButton
    private lateinit var radioPerfect: RadioButton
    private lateinit var radioFibonacci: RadioButton
    private lateinit var listView: ListView
    private lateinit var textViewEmpty: TextView

    private var isUpdating = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupListeners()
        updateList()
    }

    private fun initViews() {
        editTextNumber = findViewById(R.id.editTextNumber)
        radioGroup = findViewById(R.id.radioGroup)
        radioEven = findViewById(R.id.radioEven)
        radioOdd = findViewById(R.id.radioOdd)
        radioPerfectSquare = findViewById(R.id.radioPerfectSquare)
        radioPrime = findViewById(R.id.radioPrime)
        radioPerfect = findViewById(R.id.radioPerfect)
        radioFibonacci = findViewById(R.id.radioFibonacci)
        listView = findViewById(R.id.listView)
        textViewEmpty = findViewById(R.id.textViewEmpty)

        // Mặc định chọn số lẻ
        radioEven.isChecked = true
    }

    private fun setupListeners() {
        // Lắng nghe thay đổi số nhập vào
        editTextNumber.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                if (!isUpdating) {
                    updateList()
                }
            }
        })

        // Lắng nghe thay đổi loại số
        radioGroup.setOnCheckedChangeListener { _, _ ->
            updateList()
        }
    }

    private fun updateList() {
        isUpdating = true

        val inputText = editTextNumber.text.toString()

        if (inputText.isEmpty()) {
            showEmptyMessage("Vui lòng nhập số")
            isUpdating = false
            return
        }

        val n = inputText.toIntOrNull()
        if (n == null || n < 1) {
            showEmptyMessage("Vui lòng nhập số nguyên dương")
            isUpdating = false
            return
        }

        val numbers = when {
            radioEven.isChecked -> getEvenNumbers(n)
            radioOdd.isChecked -> getOddNumbers(n)
            radioPerfectSquare.isChecked -> getPerfectSquares(n)
            radioPrime.isChecked -> getPrimeNumbers(n)
            radioPerfect.isChecked -> getPerfectNumbers(n)
            radioFibonacci.isChecked -> getFibonacciNumbers(n)
            else -> emptyList()
        }

        if (numbers.isEmpty()) {
            showEmptyMessage("Không có số nào thỏa mãn")
        } else {
            showList(numbers)
        }

        isUpdating = false
    }

    private fun showList(numbers: List<Int>) {
        textViewEmpty.visibility = View.GONE
        listView.visibility = View.VISIBLE

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            numbers
        )
        listView.adapter = adapter
    }

    private fun showEmptyMessage(message: String) {
        listView.visibility = View.GONE
        textViewEmpty.visibility = View.VISIBLE
        textViewEmpty.text = message
    }

    // Số chẵn
    private fun getEvenNumbers(n: Int): List<Int> {
        return (2 until n step 2).toList()
    }

    // Số lẻ
    private fun getOddNumbers(n: Int): List<Int> {
        return (1 until n step 2).toList()
    }

    // Số hoàn hảo (tổng các ước số thực sự bằng chính nó)
    private fun getPerfectNumbers(n: Int): List<Int> {
        val result = mutableListOf<Int>()
        for (num in 1 until n) {
            if (isPerfectNumber(num)) {
                result.add(num)
            }
        }
        return result
    }

    private fun isPerfectNumber(num: Int): Boolean {
        if (num < 2) return false
        var sum = 1
        for (i in 2..Math.sqrt(num.toDouble()).toInt()) {
            if (num % i == 0) {
                sum += i
                if (i != num / i) {
                    sum += num / i
                }
            }
        }
        return sum == num
    }

    // Số chính phương
    private fun getPerfectSquares(n: Int): List<Int> {
        val result = mutableListOf<Int>()
        var i = 1
        while (i * i < n) {
            result.add(i * i)
            i++
        }
        return result
    }

    // Số nguyên tố
    private fun getPrimeNumbers(n: Int): List<Int> {
        val result = mutableListOf<Int>()
        for (num in 2 until n) {
            if (isPrime(num)) {
                result.add(num)
            }
        }
        return result
    }

    private fun isPrime(num: Int): Boolean {
        if (num < 2) return false
        if (num == 2) return true
        if (num % 2 == 0) return false

        for (i in 3..Math.sqrt(num.toDouble()).toInt() step 2) {
            if (num % i == 0) return false
        }
        return true
    }

    // Số Fibonacci
    private fun getFibonacciNumbers(n: Int): List<Int> {
        val result = mutableListOf<Int>()
        var a = 1
        var b = 1

        while (a < n) {
            result.add(a)
            val temp = a + b
            a = b
            b = temp
        }

        return result
    }
}