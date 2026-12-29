package com.example.hw_4

import java.text.SimpleDateFormat
import java.util.Locale

object AnimeData {

    private val format = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())

    fun create(): List<Anime> = listOf(
        anime(1, "Атака титанов", "07.04.2013"),
        anime(2, "Гуррен-Лаганн", "1.04.2007"),
        anime(3, "Стальной алхимик: Братство", "05.04.2009"),
        anime(4, "Ван-Пис", "20.10.1999"),
        anime(5, "Наруто", "03.10.2002"),
        anime(6, "Клинок, рассекающий демонов", "06.04.2019"),
        anime(7, "Магическая битва", "03.10.2020"),
        anime(8, "Человек-бензопила", "12.10.2022"),
        anime(9, "Ванпанчмен", "05.10.2015"),
        anime(10, "Сага о Винланде", "07.07.2019"),
        anime(11, "Хантер х Хантер", "02.10.2011"),
        anime(12, "Врата Штейна", "6.04.2011"),
        anime(13, "Ковбой Бибоп", "03.04.1998"),
        anime(14, "Евангелион", "04.10.1995"),
        anime(15, "Необъятный океан", "14.07.2018"),
        anime(16, "Доктор Стоун", "05.07.2019"),
        anime(17, "Семья шпиона", "09.04.2022"),
        anime(18, "Невероятные приключения ДжоДжо", "05.10.2012"),
        anime(19, "Реинкарнация безработного", "11.01.2021"),
        anime(20, "Фрирен, провожающая в последний путь", "29.09.2023")
    )

    fun formatDate(date: java.util.Date): String = format.format(date)

    private fun anime(id: Int, title: String, date: String): Anime {
        return Anime(id, title, format.parse(date)!!)
    }
}