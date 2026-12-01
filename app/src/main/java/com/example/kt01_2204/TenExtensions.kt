package com.example.kt01_2204

// Chuẩn hóa tên khách
fun String.chuanHoaTen_2204(): String {
    return trim()
}
// Lấy chữ cái đầu của mỗi từ
fun String.vietTatTen_2204(): String {

    val ten = trim()

    if (ten.isEmpty()) return ""

    return ten
        .split(Regex("(?U)\\s+"))
        .joinToString("") {
            it.first().uppercaseChar().toString()
        }
}