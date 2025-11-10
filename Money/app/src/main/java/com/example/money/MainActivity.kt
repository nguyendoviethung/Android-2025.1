package com.example.money

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var spinnerFrom: Spinner
    private lateinit var spinnerTo: Spinner
    private lateinit var editTextFrom: EditText
    private lateinit var editTextTo: EditText

    private var isUpdating = false

    // Tỷ giá cố định so với USD (1 USD = x đơn vị tiền tệ)
    private val exchangeRates = mapOf(
        "USD - US Dollar" to 1.0,
        "EUR - Euro" to 0.92,
        "GBP - British Pound" to 0.79,
        "JPY - Japanese Yen" to 149.50,
        "CNY - Chinese Yuan" to 7.24,
        "VND - Vietnamese Dong" to 24500.0,
        "KRW - South Korean Won" to 1320.0,
        "THB - Thai Baht" to 35.20,
        "SGD - Singapore Dollar" to 1.35,
        "AUD - Australian Dollar" to 1.53,
        "CAD - Canadian Dollar" to 1.38,
        "CHF - Swiss Franc" to 0.88
    )

    private val currencies = exchangeRates.keys.toList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupSpinners()
        setupTextWatchers()
    }

    private fun initViews() {
        spinnerFrom = findViewById(R.id.spinnerFrom)
        spinnerTo = findViewById(R.id.spinnerTo)
        editTextFrom = findViewById(R.id.editTextFrom)
        editTextTo = findViewById(R.id.editTextTo)
    }

    private fun setupSpinners() {
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            currencies
        ).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }

        spinnerFrom.adapter = adapter
        spinnerTo.adapter = adapter

        // Mặc định: USD -> VND
        spinnerFrom.setSelection(0) // USD
        spinnerTo.setSelection(5)   // VND

        // Lắng nghe sự kiện thay đổi spinner
        spinnerFrom.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                convertCurrency(true)
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        spinnerTo.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                convertCurrency(true)
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    private fun setupTextWatchers() {
        // TextWatcher cho ô nhập tiền nguồn
        editTextFrom.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                if (!isUpdating) {
                    convertCurrency(true)
                }
            }
        })

        // TextWatcher cho ô nhập tiền đích
        editTextTo.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                if (!isUpdating) {
                    convertCurrency(false)
                }
            }
        })
    }

    private fun convertCurrency(fromSource: Boolean) {
        isUpdating = true

        try {
            val fromCurrency = spinnerFrom.selectedItem.toString()
            val toCurrency = spinnerTo.selectedItem.toString()

            val fromRate = exchangeRates[fromCurrency] ?: 1.0
            val toRate = exchangeRates[toCurrency] ?: 1.0

            if (fromSource) {
                // Chuyển đổi từ editTextFrom sang editTextTo
                val amountText = editTextFrom.text.toString()
                if (amountText.isNotEmpty() && amountText != ".") {
                    val amount = amountText.toDoubleOrNull() ?: 0.0

                    // Chuyển về USD rồi chuyển sang đơn vị đích
                    val amountInUSD = amount / fromRate
                    val convertedAmount = amountInUSD * toRate

                    editTextTo.setText(formatNumber(convertedAmount))
                } else {
                    editTextTo.setText("")
                }
            } else {
                // Chuyển đổi từ editTextTo sang editTextFrom
                val amountText = editTextTo.text.toString()
                if (amountText.isNotEmpty() && amountText != ".") {
                    val amount = amountText.toDoubleOrNull() ?: 0.0

                    // Chuyển về USD rồi chuyển sang đơn vị nguồn
                    val amountInUSD = amount / toRate
                    val convertedAmount = amountInUSD * fromRate

                    editTextFrom.setText(formatNumber(convertedAmount))
                } else {
                    editTextFrom.setText("")
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }

        isUpdating = false
    }

    private fun formatNumber(number: Double): String {
        return if (number == 0.0) {
            "0"
        } else if (number >= 1) {
            // Làm tròn 2 chữ số thập phân cho số lớn
            String.format(Locale.US, "%.2f", number).replace(Regex("\\.?0+$"), "")
        } else {
            // Giữ nhiều chữ số thập phân hơn cho số nhỏ
            String.format(Locale.US, "%.6f", number).replace(Regex("\\.?0+$"), "")
        }
    }
}