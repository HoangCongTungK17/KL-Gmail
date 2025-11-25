package com.example.myapplication

import android.graphics.drawable.GradientDrawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

/**
 * Adapter cho RecyclerView hiển thị danh sách email
 * Kế thừa từ RecyclerView.Adapter và sử dụng EmailViewHolder để giữ các View
 * 
 * @property emailList Danh sách các Email object cần hiển thị
 */
class EmailAdapter(private val emailList: List<Email>) :
    RecyclerView.Adapter<EmailAdapter.EmailViewHolder>() {

    /**
     * ViewHolder giữ reference đến các View trong mỗi item
     * Pattern ViewHolder giúp tối ưu hiệu suất bằng cách tái sử dụng View
     */
    class EmailViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvAvatar: TextView = itemView.findViewById(R.id.tvAvatar)    // TextView hiển thị chữ cái đầu của người gửi
        val tvSender: TextView = itemView.findViewById(R.id.tvSender)    // TextView hiển thị tên người gửi
        val tvSubject: TextView = itemView.findViewById(R.id.tvSubject)  // TextView hiển thị tiêu đề email
        val tvSnippet: TextView = itemView.findViewById(R.id.tvSnippet)  // TextView hiển thị đoạn trích email
        val tvTime: TextView = itemView.findViewById(R.id.tvTime)        // TextView hiển thị thời gian
        val ivStar: ImageView = itemView.findViewById(R.id.ivStar)       // ImageView hiển thị icon ngôi sao
    }

    /**
     * Tạo ViewHolder mới khi RecyclerView cần
     * Gọi khi không có ViewHolder nào có sẵn để tái sử dụng
     * 
     * @param parent ViewGroup chứa View mới
     * @param viewType Loại view (không sử dụng trong trường hợp này)
     * @return EmailViewHolder mới được tạo
     */
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EmailViewHolder {
        // Inflate layout item_email.xml thành View
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_email, parent, false)
        return EmailViewHolder(view)
    }

    /**
     * Gắn dữ liệu vào ViewHolder tại vị trí cụ thể
     * Được gọi khi RecyclerView cần hiển thị một item
     * 
     * @param holder ViewHolder cần cập nhật
     * @param position Vị trí của item trong danh sách
     */
    override fun onBindViewHolder(holder: EmailViewHolder, position: Int) {
        // Lấy Email object tại vị trí hiện tại
        val email = emailList[position]
        
        // Gán dữ liệu text vào các TextView
        holder.tvSender.text = email.sender
        holder.tvSubject.text = email.subject
        holder.tvSnippet.text = email.snippet
        holder.tvTime.text = email.time

        // Thiết lập Avatar circle
        // Lấy ký tự đầu tiên của tên người gửi, nếu không có thì dùng "?"
        holder.tvAvatar.text = email.sender.firstOrNull()?.toString() ?: "?"
        // Đổi màu nền của avatar thành màu ngẫu nhiên đã được tạo cho email này
        val background = holder.tvAvatar.background as GradientDrawable
        background.setColor(email.color)

        // Thiết lập icon ngôi sao dựa trên trạng thái isStarred
        if (email.isStarred) {
            // Nếu đã đánh dấu sao: hiển thị icon sao đầy và màu vàng
            holder.ivStar.setImageResource(R.drawable.ic_star_filled)
            holder.ivStar.setColorFilter(ContextCompat.getColor(holder.itemView.context, R.color.colorStar))
        } else {
            // Nếu chưa đánh dấu: hiển thị icon sao viền và màu xám
            holder.ivStar.setImageResource(R.drawable.ic_star_border)
            holder.ivStar.setColorFilter(ContextCompat.getColor(holder.itemView.context, R.color.colorTextSecondary))
        }
        
        // Xử lý sự kiện click vào icon ngôi sao
        holder.ivStar.setOnClickListener {
            // Đảo ngược trạng thái starred
            email.isStarred = !email.isStarred
            // Thông báo cho adapter cập nhật lại item này để hiển thị icon mới
            notifyItemChanged(position)
        }
    }

    /**
     * Trả về tổng số item trong danh sách
     * @return Số lượng email trong emailList
     */
    override fun getItemCount() = emailList.size
}
