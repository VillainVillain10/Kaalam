package com.kaalam2027.app.engine

import com.kaalam2027.app.model.TamilDateInfo
import com.kaalam2027.app.model.WeatherAlertLevel
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.temporal.ChronoUnit

object TamilCalendarEngine {

    private val masamTa = listOf(
        "சித்திரை", "வைகாசி", "ஆனி", "ஆடி", "ஆவணி", "புரட்டாசி",
        "ஐப்பசி", "கார்த்திகை", "மார்கழி", "தை", "மாசி", "பங்குனி"
    )
    private val masamEn = listOf(
        "Chithirai", "Vaikasi", "Aani", "Aadi", "Avani", "Purattasi",
        "Aippasi", "Karthigai", "Margazhi", "Thai", "Maasi", "Panguni"
    )
    private val nakshatraTa = listOf(
        "அஸ்வினி", "பரணி", "கார்த்திகை", "ரோகிணி", "மிருகசீரிடம்", "திருவாதிரை",
        "புனர்பூசம்", "பூசம்", "ஆயில்யம்", "மகம்", "பூரம்", "உத்திரம்",
        "அஸ்தம்", "சித்திரை", "சுவாதி", "விசாகம்", "அனுஷம்", "கேட்டை",
        "மூலம்", "பூராடம்", "உத்திராடம்", "திருவோணம்", "அவிட்டம்", "சதயம்",
        "பூரட்டாதி", "உத்திரட்டாதி", "ரேவதி"
    )
    private val tithiTa = listOf(
        "பிரதமை", "துவிதியை", "திருதியை", "சதுர்த்தி", "பஞ்சமி",
        "சஷ்டி", "சப்தமி", "அஷ்டமி", "நவமி", "தசமி",
        "ஏகாதசி", "துவாதசி", "திரயோதசி", "சதுர்த்தசி", "பௌர்ணமி/அமாவாசை"
    )

    fun resolve2027MonthStart(month: Int): LocalDate? {
        val map = mapOf(
            1 to LocalDate.of(2027, 1, 15),   // Thai 1
            2 to LocalDate.of(2027, 2, 13),   // Maasi 1
            3 to LocalDate.of(2027, 3, 15),   // Panguni 1
            4 to LocalDate.of(2027, 4, 14),   // Chithirai 1
            5 to LocalDate.of(2027, 5, 15),   // Vaikasi 1
            6 to LocalDate.of(2027, 6, 16),   // Aani 1
            7 to LocalDate.of(2027, 7, 17),   // Aadi 1
            8 to LocalDate.of(2027, 8, 17),   // Avani 1
            9 to LocalDate.of(2027, 9, 17),   // Purattasi 1
            10 to LocalDate.of(2027, 10, 18), // Aippasi 1
            11 to LocalDate.of(2027, 11, 17), // Karthigai 1
            12 to LocalDate.of(2027, 12, 16)  // Margazhi 1
        )
        return map[month]
    }

    fun calculateTamilDate(date: LocalDate): TamilDateInfo {
        val chithirai2027 = LocalDate.of(2027, 4, 14)
        val isPlavanga = !date.isBefore(chithirai2027)
        val yearTa = if (isPlavanga) "பிலவங்க" else "பராபவ"
        val yearEn = if (isPlavanga) "Plavanga" else "Parabhava"
        val tvYear = date.year + 31

        val anchor = LocalDate.of(2027, 1, 15) // Thai 1
        val daysSinceAnchor = ChronoUnit.DAYS.between(anchor, date)
        val monthIdx = Math.floorMod(9 + (daysSinceAnchor / 30.4375).toInt(), 12)
        val dayInMonth = (Math.floorMod(daysSinceAnchor.toInt(), 30) + 1)

        val lunarAnchor = LocalDate.of(2027, 1, 7) // Amavasai reference
        val lunarDays = Math.floorMod(ChronoUnit.DAYS.between(lunarAnchor, date), 30).toInt()
        val tithi = tithiTa[lunarDays % tithiTa.size]
        val nakshatra = nakshatraTa[Math.floorMod(ChronoUnit.DAYS.between(LocalDate.of(2027, 1, 2), date).toInt(), nakshatraTa.size)]

        val (rahu, yama, kuligai, nalla) = timingsFor(date.dayOfWeek)
        return TamilDateInfo(
            tamilYearTa = yearTa,
            tamilYearEn = yearEn,
            thiruvalluvarYear = tvYear,
            masamTa = masamTa[monthIdx],
            masamEn = masamEn[monthIdx],
            dayOfMonth = dayInMonth,
            tithiTa = tithi,
            nakshatraTa = nakshatra,
            rahuKalam = rahu,
            yamagandam = yama,
            kuligai = kuligai,
            nallaNeram = nalla
        )
    }

    private data class Timings(val rahu: String, val yama: String, val kuligai: String, val nalla: String)

    private fun timingsFor(dow: DayOfWeek): Timings = when (dow) {
        DayOfWeek.SUNDAY -> Timings("04:30–06:00 PM", "12:00–01:30 PM", "03:00–04:30 PM", "07:30–08:30 AM")
        DayOfWeek.MONDAY -> Timings("07:30–09:00 AM", "10:30–12:00 PM", "01:30–03:00 PM", "09:15–10:15 AM")
        DayOfWeek.TUESDAY -> Timings("03:00–04:30 PM", "09:00–10:30 AM", "12:00–01:30 PM", "07:30–08:30 AM")
        DayOfWeek.WEDNESDAY -> Timings("12:00–01:30 PM", "07:30–09:00 AM", "10:30–12:00 PM", "09:15–10:15 AM")
        DayOfWeek.THURSDAY -> Timings("01:30–03:00 PM", "06:00–07:30 AM", "09:00–10:30 AM", "10:30–11:30 AM")
        DayOfWeek.FRIDAY -> Timings("10:30–12:00 PM", "03:00–04:30 PM", "07:30–09:00 AM", "09:15–10:15 AM")
        DayOfWeek.SATURDAY -> Timings("09:00–10:30 AM", "01:30–03:00 PM", "06:00–07:30 AM", "07:30–08:30 AM")
    }

    fun imdAlertFromRainfallMm(rain24hMm: Double): WeatherAlertLevel = when {
        rain24hMm > 204.4 -> WeatherAlertLevel.RED
        rain24hMm > 115.6 -> WeatherAlertLevel.ORANGE
        rain24hMm > 64.5 -> WeatherAlertLevel.YELLOW
        else -> WeatherAlertLevel.NONE
    }
}
