package com.example.playstore

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: MainAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Tạo dữ liệu mẫu
        val sections = createSampleData()

        adapter = MainAdapter(sections)
        recyclerView.adapter = adapter
    }

    private fun createSampleData(): List<Section> {
        val sections = mutableListOf<Section>()

        // Sponsored - Suggested for you
        val sponsoredApps = listOf(
            App("Mech Assemble: Zombie Swarm", "Action • Role Playing • Roguelike • Zombie", 4.8f, "624 MB", "🎮"),
            App("MU: Hồng Hoả Đạo", "Role Playing", 4.8f, "339 MB", "⚔️"),
            App("War Inc: Rising", "Strategy • Tower defense", 4.9f, "231 MB", "🛡️")
        )
        sections.add(Section("Sponsored · Suggested for you", sponsoredApps, SectionType.LIST))

        // Recommended for you
        val recommendedApps = listOf(
            App("Suno - AI Music &", "", 0f, "", "🎵"),
            App("Claude by", "", 0f, "", "✨"),
            App("DramaBox -", "", 0f, "", "▶️"),
            App("Pinterest", "", 0f, "", "📌")
        )
        sections.add(Section("Recommended for you", recommendedApps, SectionType.GRID))

        return sections
    }
}

// Data classes
data class Section(
    val title: String,
    val apps: List<App>,
    val type: SectionType
)

data class App(
    val name: String,
    val description: String,
    val rating: Float,
    val size: String,
    val icon: String
)

enum class SectionType {
    LIST, GRID
}