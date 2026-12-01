package com.example.kt01_2204

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AlertDialog
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var edtMaQuay: EditText
    private lateinit var edtTenKhach: EditText
    private lateinit var edtSoLuong: EditText
    private lateinit var txtDangChon: TextView
    private lateinit var adapter: DonHangAdapter

    // Danh sách rỗng khi mở ứng dụng
    private val danhSach = mutableListOf<DonHang>()

    // Số thứ tự tạo mã đơn
    private var soThuTu = 1

    // Lưu mã đơn đang chọn
    private var maDangChon: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        // Tránh thanh hệ thống che giao diện
        val root = findViewById<android.view.View>(R.id.main)
        val padding = root.paddingLeft

        ViewCompat.setOnApplyWindowInsetsListener(root) { v, insets ->

            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )
            v.setPadding(
                padding + bars.left,
                padding + bars.top,
                padding + bars.right,
                padding + bars.bottom
            )

            insets
        }
        // Ánh xạ các View
        edtMaQuay = findViewById(R.id.edtMaQuay)
        edtTenKhach = findViewById(R.id.edtTenKhach)
        edtSoLuong = findViewById(R.id.edtSoLuong)
        txtDangChon = findViewById(R.id.txtDangChon)

        edtMaQuay.setSingleLine(true)

        val btnThem =
            findViewById<Button>(R.id.btnThem)

        val rvDon =
            findViewById<RecyclerView>(R.id.rvDon)
        // Khởi tạo RecyclerView
        rvDon.layoutManager =
            LinearLayoutManager(this)

        adapter = DonHangAdapter(danhSach) { ma ->
            chonDon_2204(ma)
        }

        rvDon.adapter = adapter
        // Sự kiện nút thêm
        btnThem.setOnClickListener {
            themDon_2204()
        }
    }

    // HÀM THÊM ĐƠN HÀNG
    private fun themDon_2204() {

        // Gọi Extension chuẩn hóa tên
        val ten = edtTenKhach.text.toString()
            .chuanHoaTen_2204()
        // Đọc số lượng an toàn
        val sl = edtSoLuong.text.toString()
            .trim().toIntOrNull()

        // Xóa lỗi cũ
        edtTenKhach.error = null
        edtSoLuong.error = null

        // Kiểm tra tên
        if (ten.length !in 2..40) {
            edtTenKhach.error =
                "Tên phải từ 2 đến 40 ký tự"
            edtTenKhach.requestFocus()
            return
        }

        // Kiểm tra số ly
        if (sl == null || sl !in 1..9) {
            edtSoLuong.error =
                "Số ly phải là số nguyên từ 1 đến 9"

            edtSoLuong.requestFocus()
            return
        }
        // Gọi Helper tạo mã
        val ma = QuyTacDon_2204
            .taoMaDon_2204(soThuTu)

        // Gọi Extension viết tắt
        val vietTat = ten.vietTatTen_2204()

        // Gọi Helper phân loại
        val nhom = QuyTacDon_2204
            .phanLoai_2204(sl)
        // Lưu toàn bộ dữ liệu vào Model
        val don = DonHang(
            maDon_2204 = ma,
            tenKhach_2204 = ten,
            soLuong_2204 = sl,
            tenVietTat_2204 = vietTat,
            nhomDon_2204 = nhom
        )

        // Thêm đơn vào danh sách
        danhSach.add(don)

        // Tăng số thứ tự khi thêm thành công
        soThuTu++

        // Cập nhật RecyclerView
        adapter.notifyItemInserted(
            danhSach.lastIndex
        )

        // Chỉ xóa hai ô nhập nghiệp vụ
        edtTenKhach.text.clear()
        edtSoLuong.text.clear()
        edtTenKhach.error = null
        edtSoLuong.error = null

        // Không xóa edtMaQuay
        // Không thay đổi đơn đang chọn
    }
    private fun chonDon_2204(ma: String) {

        // Tìm đúng đơn theo mã
        val don = danhSach.firstOrNull {
            it.maDon_2204 == ma
        } ?: return

        // Lưu mã đang chọn
        maDangChon = don.maDon_2204
        // Cập nhật TextView
        txtDangChon.text =
            "Đang chọn: ${don.maDon_2204} - " +
                    "${don.tenKhach_2204} - " +
                    "${don.soLuong_2204} ly"

        // Mở Dialog chi tiết
        hienDialog_2204(ma)
    }
    private fun hienDialog_2204(ma: String) {

        // Đọc dữ liệu hiện tại theo mã
        val don = danhSach.firstOrNull {
            it.maDon_2204 == ma
        } ?: return

        // Tính tiền gốc
        val tien = QuyTacDon_2204.tienGoc_2204(
            don.soLuong_2204
        )

        val tienHienThi =
            QuyTacDon_2204.dinhDangTien_2204(tien)

        // Nội dung Dialog
        val noiDung = """
        Mã đơn: ${don.maDon_2204}
        Tên khách: ${don.tenKhach_2204}
        Số ly ban đầu: ${don.soLuong_2204}
        Tên viết tắt: ${don.tenVietTat_2204}
        Phân loại: ${don.nhomDon_2204}
        Tiền gốc: $tienHienThi
    """.trimIndent()

        // Hiển thị Dialog
        AlertDialog.Builder(this)
            .setTitle("Chi tiết đơn hàng")
            .setMessage(noiDung)
            .setPositiveButton("Đóng", null)
            .show()
    }


    }