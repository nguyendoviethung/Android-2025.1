package model

import android.os.Parcelable

@Parcelize
data class Student(
    var mssv: String,
    var hoTen: String,
    var soDienThoai: String,
    var diaChi: String
) : Parcelable