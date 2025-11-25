package com.example.myapplication

/**
 * Data class đại diện cho một Email trong danh sách
 * Lớp này lưu trữ tất cả thông tin cần thiết để hiển thị một email item
 */
data class Email(
    val sender: String,        // Tên người gửi email (hiển thị trên dòng đầu)
    val subject: String,       // Tiêu đề email (hiển thị bằng chữ đậm)
    val snippet: String,       // Đoạn trích nội dung email (hiển thị dưới subject)
    val time: String,          // Thời gian nhận email (hiển thị bên phải)
    val color: Int,            // Màu nền cho avatar (circle chứa chữ cái đầu)
    var isStarred: Boolean = false  // Trạng thái đánh dấu sao (có thể thay đổi khi người dùng click)
)
