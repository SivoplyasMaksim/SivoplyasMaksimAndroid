package com.example.hw_4

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity(), SortBottomSheet.SortListener {

    companion object {
        const val PREFS_NAME = "anime_prefs"
        const val KEY_ONBOARDING_DONE = "onboarding_done"
        const val KEY_SORT_MODE = "sort_mode"
    }

    private lateinit var prefs: SharedPreferences
    private lateinit var adapter: AnimeAdapter
    private lateinit var sortSubtitle: TextView

    private val allItems = AnimeData.create()
    private var currentSort = SortMode.ALPHABET

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        sortSubtitle = findViewById(R.id.sortSubtitle)

        adapter = AnimeAdapter(emptyList())
        val recycler = findViewById<RecyclerView>(R.id.recycler)
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        currentSort = SortMode.fromName(prefs.getString(KEY_SORT_MODE, null))
        applySort(currentSort)

        findViewById<FloatingActionButton>(R.id.fabSort).setOnClickListener {
            SortBottomSheet.newInstance(currentSort).show(supportFragmentManager, "sort")
        }

        if (savedInstanceState == null && !prefs.getBoolean(KEY_ONBOARDING_DONE, false)) {
            OnboardingBottomSheet().show(supportFragmentManager, "onboarding")
        }
    }

    override fun onSortSelected(mode: SortMode) {
        prefs.edit().putString(KEY_SORT_MODE, mode.name).apply() // сохраняем выбор
        applySort(mode)
    }

    private fun applySort(mode: SortMode) {
        currentSort = mode
        val sorted = when (mode) {
            SortMode.ALPHABET -> allItems.sortedBy { it.title }
            SortMode.ID -> allItems.sortedBy { it.id }
            SortMode.DATE_DESC -> allItems.sortedByDescending { it.date.time }
        }
        adapter.updateItems(sorted)
        sortSubtitle.text = "20 тайтлов сортировка ${mode.title}"
    }
}