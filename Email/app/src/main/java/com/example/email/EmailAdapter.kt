package com.example.email

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView

class EmailAdapter(
    private val emails: List<Email>,
    private val onEmailClick: (Email) -> Unit,
    private val onStarClick: (Email) -> Unit
) : RecyclerView.Adapter<EmailAdapter.EmailViewHolder>() {

    inner class EmailViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val avatarCard: MaterialCardView = itemView.findViewById(R.id.avatarCard)
        val tvAvatar: TextView = itemView.findViewById(R.id.tvAvatar)
        val tvStar: TextView = itemView.findViewById(R.id.tvStar)
        val tvSender: TextView = itemView.findViewById(R.id.tvSender)
        val tvTime: TextView = itemView.findViewById(R.id.tvTime)
        val tvSubject: TextView = itemView.findViewById(R.id.tvSubject)
        val tvPreview: TextView = itemView.findViewById(R.id.tvPreview)
        val btnStar: ImageButton = itemView.findViewById(R.id.btnStar)

        fun bind(email: Email) {
            // Set avatar
            tvAvatar.text = email.getAvatarText()
            avatarCard.setCardBackgroundColor(email.avatarColor)

            // Set star visibility
            if (email.isStarred) {
                tvStar.visibility = View.VISIBLE
            } else {
                tvStar.visibility = View.GONE
            }

            // Set email details
            tvSender.text = email.sender
            tvTime.text = email.time
            tvSubject.text = email.subject
            tvPreview.text = email.preview

            // Update star button icon
            if (email.isStarred) {
                btnStar.setImageResource(R.drawable.ic_star_filled)
                btnStar.setColorFilter(Color.parseColor("#F4B400"))
            } else {
                btnStar.setImageResource(R.drawable.ic_star_border)
                btnStar.setColorFilter(Color.parseColor("#757575"))
            }

            // Click listeners
            itemView.setOnClickListener {
                onEmailClick(email)
            }

            btnStar.setOnClickListener {
                email.isStarred = !email.isStarred
                notifyItemChanged(adapterPosition)
                onStarClick(email)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EmailViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_email, parent, false)
        return EmailViewHolder(view)
    }

    override fun onBindViewHolder(holder: EmailViewHolder, position: Int) {
        holder.bind(emails[position])
    }

    override fun getItemCount(): Int = emails.size
}