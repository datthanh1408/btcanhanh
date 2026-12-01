package com.example.kt01_2204

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DonHangAdapter(
    private val danhSach: MutableList<DonHang>,
    private val onClick: (String) -> Unit
) : RecyclerView.Adapter<DonHangAdapter.ViewHolder>() {

    class ViewHolder(view: View) :
        RecyclerView.ViewHolder(view) {

        val txtMaDon: TextView =
            view.findViewById(R.id.txtMaDon)

        val txtTenKhach: TextView =
            view.findViewById(R.id.txtTenKhach)

        val txtSoLuong: TextView =
            view.findViewById(R.id.txtSoLuong)

        val txtTienGoc: TextView =
            view.findViewById(R.id.txtTienGoc)

        val txtVietTat: TextView =
            view.findViewById(R.id.txtVietTat)

        val txtPhanLoai: TextView =
            view.findViewById(R.id.txtPhanLoai)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_don, parent, false)

        return ViewHolder(view)
    }
    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val don = danhSach[position]

        val tien = QuyTacDon_2204.tienGoc_2204(
            don.soLuong_2204
        )

        holder.txtMaDon.text = don.maDon_2204

        holder.txtTenKhach.text =
            "Khách: ${don.tenKhach_2204}"

        holder.txtSoLuong.text =
            "Số ly: ${don.soLuong_2204}"

        holder.txtTienGoc.text =
            "Tiền gốc: " +
                    QuyTacDon_2204.dinhDangTien_2204(tien)

        holder.txtVietTat.text =
            "Viết tắt: ${don.tenVietTat_2204}"

        holder.txtPhanLoai.text =
            "Nhóm: ${don.nhomDon_2204}"
        // Trả về mã đơn đang được bấm
        holder.itemView.setOnClickListener {

            val viTri = holder.bindingAdapterPosition

            if (viTri != RecyclerView.NO_POSITION) {
                onClick(danhSach[viTri].maDon_2204)
            }
        }
    }

    override fun getItemCount(): Int {
        return danhSach.size
    }
    }