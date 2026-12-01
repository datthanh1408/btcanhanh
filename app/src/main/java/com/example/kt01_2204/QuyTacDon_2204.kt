package com.example.kt01_2204

import java.text.NumberFormat
import java.util.Locale

object QuyTacDon_2204 {

    // Giá cố định mỗi ly
    const val GIA_MOI_LY = 10000
    // Tạo mã đơn D1, D2, D3...
    fun taoMaDon_2204(soThuTu: Int): String {
        return "D$soThuTu"
    }

    // Phân loại theo số lượng ban đầu
    fun phanLoai_2204(soLuong: Int): String {
        return when (soLuong) {
            in 1..3 -> "Đơn nhỏ"
            in 4..6 -> "Đơn vừa"
            in 7..9 -> "Đơn lớn"
            else -> "Không hợp lệ"
        }
    }
    // Tính tiền gốc
    fun tienGoc_2204(soLuong: Int): Int {
        return soLuong * GIA_MOI_LY
    }

    // Định dạng tiền Việt Nam
    fun dinhDangTien_2204(tien: Int): String {
        return NumberFormat
            .getIntegerInstance(Locale.forLanguageTag("vi-VN"))
            .format(tien) + "đ"
    }
    }