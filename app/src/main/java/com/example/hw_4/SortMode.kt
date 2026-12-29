package com.example.hw_4

enum class SortMode(val title: String) {
    ALPHABET("по алфавиту"),
    ID("по ID"),
    DATE_DESC("по дате (сначала новые)");

    companion object {
        fun fromName(name: String?): SortMode {
            return values().firstOrNull { it.name == name } ?: ALPHABET
        }
    }
}