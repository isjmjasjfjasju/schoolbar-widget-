package com.example.schoolbar
import java.util.Calendar
object Schedule {
    data class Lesson(val start: String, val end: String, val subject: String, val room: String)
    private val times = listOf(
        "11:30" to "12:00", "12:15" to "12:45", "12:50" to "13:20",
        "13:35" to "14:05", "14:10" to "14:40", "14:45" to "15:15", "15:20" to "15:50"
    )
    private val subjects = mapOf(
        0 to listOf(
            "Физра" to "Зал", "Укр мова" to "328", "Зарубежная лит" to "228",
            "География" to "227", "Алгебра" to "225", "Анг мова" to "303", "Физика" to "223"
        ),
        1 to listOf(
            "Мистецтво" to "309", "Биология" to "128", "Информатика" to "331",
            "Громодянска освита" to "230", "Химия" to "324", "Геометрия" to "225", "Физра" to "Зал"
        ),
        2 to listOf(
            "Укр лит" to "329", "Анг мова" to "303", "Алгебра" to "225",
            "Технологии" to "230", "Здоровье" to "135", "Укр мова" to "328", "Биология" to "128"
        ),
        3 to listOf(
            "История Украины" to "230", "Всемирная история" to "230", "Информатика" to "311",
            "Геометрия" to "225", "Анг мова" to "303", "География" to "225", "Физика" to "233"
        ),
        4 to listOf(
            "Укр лит" to "329", "Физра" to "Зал", "Укр мова" to "328",
            "Зарубежная лит" to "228", "Алгебра" to "225", "Анг мова" to "303"
        )
    )
    private val daysNames = listOf(
        "Понедельник","Вторник","Среда","Четверг","Пятница","Суббота","Воскресенье"
    )
    fun toMin(t: String): Int {
        val p = t.split(":")
        return p[0].toInt() * 60 + p[1].toInt()
    }
    fun getDayIndex(): Int {
        val c = Calendar.getInstance()
        val wd = c.get(Calendar.DAY_OF_WEEK)
        return if (wd == 1) 6 else wd - 2
    }
    fun getDayName(idx: Int): String = daysNames[idx]
    fun getLessonsForDay(idx: Int): List<Lesson> {
        val subs = subjects[idx] ?: return emptyList()
        return subs.mapIndexed { i, (subj, room) ->
            Lesson(times[i].first, times[i].second, subj, room)
        }
    }
    fun currentInfo(): String {
        val now = Calendar.getInstance()
        val cur = now.get(Calendar.HOUR_OF_DAY) * 60 + now.get(Calendar.MINUTE)
        val wd = getDayIndex()
        val lessons = getLessonsForDay(wd)
        if (lessons.isEmpty()) return "Выходной"
        for (l in lessons) {
            val s = toMin(l.start); val e = toMin(l.end)
            if (cur in s until e) {
                return "${l.subject} · каб. ${l.room}\nдо конца: ${e - cur} мин"
            }
            if (cur < s) {
                return "Перемена\n${l.subject} · каб. ${l.room} через ${s - cur} мин"
            }
        }
        return "Уроки закончились"
    }
}