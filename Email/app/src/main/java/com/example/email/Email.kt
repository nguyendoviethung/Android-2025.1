package com.example.email

data class Email(
    val id: Int,
    val sender: String,
    val subject: String,
    val preview: String,
    val time: String,
    val avatarColor: Int,
    var isStarred: Boolean = false
) {
    // Lấy chữ cái đầu của sender để làm avatar
    fun getAvatarText(): String {
        return sender.firstOrNull()?.uppercase() ?: "?"
    }
}