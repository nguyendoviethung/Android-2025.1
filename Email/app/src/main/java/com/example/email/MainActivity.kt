package com.example.email

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.CheckBox
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: EmailAdapter
    private lateinit var infoBanner: LinearLayout
    private lateinit var btnCloseBanner: ImageButton
    private lateinit var btnMenu: ImageButton
    private lateinit var btnSearch: ImageButton
    private lateinit var fabCompose: FloatingActionButton
    private lateinit var checkboxSelectAll: CheckBox

    private val emailList = mutableListOf<Email>()

    // Màu sắc cho avatar (giống Gmail)
    private val avatarColors = listOf(
        Color.parseColor("#4285F4"), // Blue
        Color.parseColor("#EA4335"), // Red
        Color.parseColor("#34A853"), // Green
        Color.parseColor("#FBBC04"), // Yellow
        Color.parseColor("#9C27B0"), // Purple
        Color.parseColor("#FF6D00"), // Orange
        Color.parseColor("#00897B"), // Teal
        Color.parseColor("#7CB342")  // Light Green
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupRecyclerView()
        setupListeners()
        loadSampleEmails()
    }

    private fun initViews() {
        recyclerView = findViewById(R.id.recyclerViewEmails)
        infoBanner = findViewById(R.id.infoBanner)
        btnCloseBanner = findViewById(R.id.btnCloseBanner)
        btnMenu = findViewById(R.id.btnMenu)
        btnSearch = findViewById(R.id.btnSearch)
        fabCompose = findViewById(R.id.fabCompose)
        checkboxSelectAll = findViewById(R.id.checkboxSelectAll)
    }

    private fun setupRecyclerView() {
        adapter = EmailAdapter(
            emails = emailList,
            onEmailClick = { email ->
                showToast("Clicked: ${email.sender}")
            },
            onStarClick = { email ->
                val message = if (email.isStarred) {
                    "Added star to ${email.sender}"
                } else {
                    "Removed star from ${email.sender}"
                }
                showToast(message)
            }
        )
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }

    private fun setupListeners() {
        // Close info banner
        btnCloseBanner.setOnClickListener {
            infoBanner.visibility = View.GONE
        }

        // Menu button
        btnMenu.setOnClickListener {
            showToast("Menu clicked")
        }

        // Search button
        btnSearch.setOnClickListener {
            showToast("Search clicked")
        }

        // Compose FAB
        fabCompose.setOnClickListener {
            showToast("Compose new email")
        }

        // Select all checkbox
        checkboxSelectAll.setOnCheckedChangeListener { _, isChecked ->
            showToast(if (isChecked) "All selected" else "Selection cleared")
        }
    }

    private fun loadSampleEmails() {
        emailList.clear()

        emailList.add(
            Email(
                id = 1,
                sender = "Edurila.com",
                subject = "\$19 Only (First 10 spots) - Bestselling...",
                preview = "Are you looking to Learn Web Designing...",
                time = "12:34 PM",
                avatarColor = avatarColors[0]
            )
        )

        emailList.add(
            Email(
                id = 2,
                sender = "Chris Abad",
                subject = "Help make Campaign Monitor better",
                preview = "Let us know your thoughts! No Images...",
                time = "11:22 AM",
                avatarColor = avatarColors[1]
            )
        )

        emailList.add(
            Email(
                id = 3,
                sender = "Tuto.com",
                subject = "8h de formation gratuite et les nouvea...",
                preview = "Photoshop, SEO, Blender, CSS, WordPre...",
                time = "11:04 AM",
                avatarColor = avatarColors[2]
            )
        )

        emailList.add(
            Email(
                id = 4,
                sender = "support",
                subject = "Société Ovh : suivi de vos services - hp...",
                preview = "SAS OVH - http://www.ovh.com 2 rue K...",
                time = "10:26 AM",
                avatarColor = avatarColors[3]
            )
        )

        emailList.add(
            Email(
                id = 5,
                sender = "Matt from Ionic",
                subject = "The New Ionic Creator Is Here!",
                preview = "Announcing the all-new Creator, build...",
                time = "9:45 AM",
                avatarColor = avatarColors[4]
            )
        )

        emailList.add(
            Email(
                id = 6,
                sender = "GitHub",
                subject = "[GitHub] Your security alert",
                preview = "We found a potential security vulnerability...",
                time = "9:12 AM",
                avatarColor = avatarColors[5]
            )
        )

        emailList.add(
            Email(
                id = 7,
                sender = "Stack Overflow",
                subject = "Your weekly Stack Overflow newsletter",
                preview = "Top questions this week: How to...",
                time = "Yesterday",
                avatarColor = avatarColors[6]
            )
        )

        emailList.add(
            Email(
                id = 8,
                sender = "LinkedIn",
                subject = "You have 5 new connections",
                preview = "See who's joined your network this week...",
                time = "Yesterday",
                avatarColor = avatarColors[7],
                isStarred = true
            )
        )

        emailList.add(
            Email(
                id = 9,
                sender = "Google Play",
                subject = "Your weekly app recommendations",
                preview = "Check out these trending apps...",
                time = "2 days ago",
                avatarColor = avatarColors[0]
            )
        )

        emailList.add(
            Email(
                id = 10,
                sender = "Medium",
                subject = "Top stories for you",
                preview = "Based on your reading history...",
                time = "3 days ago",
                avatarColor = avatarColors[1],
                isStarred = true
            )
        )

        adapter.notifyDataSetChanged()
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}