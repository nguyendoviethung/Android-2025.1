package com.example.playstore

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainAdapter(private val sections: List<Section>) :
    RecyclerView.Adapter<MainAdapter.SectionViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SectionViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_section, parent, false)
        return SectionViewHolder(view)
    }

    override fun onBindViewHolder(holder: SectionViewHolder, position: Int) {
        holder.bind(sections[position])
    }

    override fun getItemCount() = sections.size

    class SectionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val titleTextView: TextView = itemView.findViewById(R.id.sectionTitle)
        private val appsRecyclerView: RecyclerView = itemView.findViewById(R.id.appsRecyclerView)

        fun bind(section: Section) {
            titleTextView.text = section.title

            when (section.type) {
                SectionType.LIST -> {
                    appsRecyclerView.layoutManager = LinearLayoutManager(itemView.context)
                    appsRecyclerView.adapter = AppListAdapter(section.apps)
                }
                SectionType.GRID -> {
                    appsRecyclerView.layoutManager = GridLayoutManager(
                        itemView.context, 3, GridLayoutManager.HORIZONTAL, false
                    )
                    appsRecyclerView.adapter = AppGridAdapter(section.apps)
                }
            }
        }
    }
}

// Adapter cho danh sach dang list (doc)
class AppListAdapter(private val apps: List<App>) :
    RecyclerView.Adapter<AppListAdapter.AppViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AppViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_app_list, parent, false)
        return AppViewHolder(view)
    }

    override fun onBindViewHolder(holder: AppViewHolder, position: Int) {
        holder.bind(apps[position])
    }

    override fun getItemCount() = apps.size

    class AppViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val iconTextView: TextView = itemView.findViewById(R.id.appIcon)
        private val nameTextView: TextView = itemView.findViewById(R.id.appName)
        private val descriptionTextView: TextView = itemView.findViewById(R.id.appDescription)
        private val ratingTextView: TextView = itemView.findViewById(R.id.appRating)
        private val sizeTextView: TextView = itemView.findViewById(R.id.appSize)

        fun bind(app: App) {
            iconTextView.text = app.icon
            nameTextView.text = app.name
            descriptionTextView.text = app.description

            if (app.rating > 0) {
                ratingTextView.text = "${app.rating}"
                ratingTextView.visibility = View.VISIBLE
            } else {
                ratingTextView.visibility = View.GONE
            }

            sizeTextView.text = app.size
        }
    }
}

// Adapter cho danh sach dang grid (ngang)
class AppGridAdapter(private val apps: List<App>) :
    RecyclerView.Adapter<AppGridAdapter.AppViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AppViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_app_grid, parent, false)
        return AppViewHolder(view)
    }

    override fun onBindViewHolder(holder: AppViewHolder, position: Int) {
        holder.bind(apps[position])
    }

    override fun getItemCount() = apps.size

    class AppViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val iconTextView: TextView = itemView.findViewById(R.id.appIcon)
        private val nameTextView: TextView = itemView.findViewById(R.id.appName)

        fun bind(app: App) {
            iconTextView.text = app.icon
            nameTextView.text = app.name
        }
    }
}