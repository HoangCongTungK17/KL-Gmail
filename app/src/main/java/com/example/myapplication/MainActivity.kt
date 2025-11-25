package com.example.myapplication

import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import java.util.Random

/**
 * MainActivity - Màn hình chính của ứng dụng
 * Hiển thị danh sách email giống giao diện Gmail
 */
class MainActivity : AppCompatActivity() {
    
    /**
     * Hàm onCreate được gọi khi Activity được tạo
     * Thiết lập giao diện và khởi tạo các thành phần UI
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Thiết lập layout cho Activity từ file activity_main.xml
        setContentView(R.layout.activity_main)

        // Tìm các View từ layout
        val recyclerView: RecyclerView = findViewById(R.id.recyclerView)
        val fab: FloatingActionButton = findViewById(R.id.fab)

        // Thiết lập LayoutManager cho RecyclerView
        // LinearLayoutManager hiển thị items theo chiều dọc (vertical list)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Tạo dữ liệu email giả
        val emails = generateDummyEmails()
        // Tạo adapter và truyền danh sách email vào
        val adapter = EmailAdapter(emails)
        // Gắn adapter vào RecyclerView để hiển thị dữ liệu
        recyclerView.adapter = adapter

        // Xử lý sự kiện click vào nút FAB (Floating Action Button)
        // Trong ứng dụng email thật, nút này sẽ mở màn hình soạn email mới
        fab.setOnClickListener {
            Toast.makeText(this, "Compose Email", Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * Tạo danh sách email giả để demo
     * Trong ứng dụng thật, dữ liệu này sẽ được lấy từ server hoặc database
     * 
     * @return List<Email> Danh sách các email object
     */
    private fun generateDummyEmails(): List<Email> {
        val emails = mutableListOf<Email>()
        
        // Danh sách tên người gửi
        val senders = listOf("Edurila.com", "Chris Abad", "Tuto.com", "support", "Matt from Ionic", "Google", "Facebook", "Twitter", "LinkedIn", "Amazon")
        
        // Danh sách tiêu đề email
        val subjects = listOf(
            "$19 Only (First 10 spots) - Bestselling...",
            "Help make Campaign Monitor better",
            "8h de formation gratuite et les nouvea...",
            "Société Ovh : suivi de vos services - hp...",
            "The New Ionic Creator Is Here!",
            "Security Alert",
            "Friend Request",
            "New follower",
            "Job Alert",
            "Your order has shipped"
        )
        
        // Danh sách đoạn trích nội dung email
        val snippets = listOf(
            "Are you looking to Learn Web Designin...",
            "Let us know your thoughts! No Images...",
            "Photoshop, SEO, Blender, CSS, WordPre...",
            "SAS OVH - http://www.ovh.com 2 rue K...",
            "Announcing the all-new Creator, build...",
            "New sign-in from unknown device...",
            "You have a new friend request...",
            "Someone started following you...",
            "New jobs matching your profile...",
            "Your package is on the way..."
        )
        
        // Danh sách thời gian nhận email
        val times = listOf("12:34 PM", "11:22 AM", "11:04 AM", "10:26 AM", "10:00 AM", "9:45 AM", "9:30 AM", "9:00 AM", "8:30 AM", "8:00 AM")
        
        // Khởi tạo Random để tạo màu ngẫu nhiên cho avatar
        val random = Random()

        // Tạo các Email object từ dữ liệu trên
        for (i in senders.indices) {
            // Tạo màu ngẫu nhiên cho avatar circle
            // Color.argb(alpha, red, green, blue)
            // alpha=255 (không trong suốt), các màu từ 0-255
            val color = Color.argb(255, random.nextInt(256), random.nextInt(256), random.nextInt(256))
            
            emails.add(
                Email(
                    sender = senders[i],
                    subject = subjects[i],
                    snippet = snippets[i],
                    time = times[i],
                    color = color,
                    isStarred = i % 3 == 0 // Mỗi email thứ 3 sẽ được đánh dấu sao (vị trí 0, 3, 6, 9...)
                )
            )
        }
        return emails
    }
}