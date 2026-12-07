package com.example.panchang

import com.example.data.VerifiedCalendarData
import com.example.model.AppLanguage
import com.example.model.ChoghadiyaQuality
import com.example.model.IndianCity
import com.example.model.PanchangDay
import java.util.Calendar
import java.util.concurrent.TimeUnit

data class LiveMuhuratStatus(
    val activeSlotTitle: String,
    val timeRange: String,
    val isAuspicious: Boolean,
    val isRahuKaalNow: Boolean,
    val isAbhijitNow: Boolean,
    val remainingMinutes: Int,
    val progressFraction: Float
)

data class UpcomingMilestone(
    val label: String,
    val dateIso: String,
    val year: Int,
    val month: Int,
    val day: Int,
    val daysRemaining: Int
)

/**
 * Unique real-time Vedic calendar intelligence engine:
 * Computes the currently active Choghadiya / Rahu Kaal / Abhijit Muhurat right now
 * and calculates exact astronomical countdowns to the next Ekadashi and Major Festival.
 */
object LiveMuhuratTracker {

    private fun parseMinutes(hhmm: String): Int? {
        val parts = hhmm.trim().split(":")
        if (parts.size != 2) return null
        val h = parts[0].toIntOrNull() ?: return null
        val m = parts[1].toIntOrNull() ?: return null
        return h * 60 + m
    }

    private fun isInsideWindow(nowMin: Int, startMin: Int, endMin: Int): Boolean {
        return if (endMin >= startMin) {
            nowMin in startMin until endMin
        } else {
            // Crosses midnight
            nowMin >= startMin || nowMin < endMin
        }
    }

    private fun windowProgress(nowMin: Int, startMin: Int, endMin: Int): Pair<Int, Float> {
        val total = if (endMin >= startMin) (endMin - startMin) else (1440 - startMin + endMin)
        if (total <= 0) return 0 to 0f
        val elapsed = if (nowMin >= startMin) (nowMin - startMin) else (1440 - startMin + nowMin)
        val remaining = (total - elapsed).coerceAtLeast(1)
        val frac = (elapsed.toFloat() / total.toFloat()).coerceIn(0f, 1f)
        return remaining to frac
    }

    fun evaluateCurrentMoment(today: PanchangDay, lang: AppLanguage): LiveMuhuratStatus {
        val now = Calendar.getInstance()
        val nowMin = now.get(Calendar.HOUR_OF_DAY) * 60 + now.get(Calendar.MINUTE)

        val rahuStart = parseMinutes(today.rahuKaal.startTime)
        val rahuEnd = parseMinutes(today.rahuKaal.endTime)
        val rahuActive = rahuStart != null && rahuEnd != null && isInsideWindow(nowMin, rahuStart, rahuEnd)

        val abhStart = parseMinutes(today.abhijitMuhurat.startTime)
        val abhEnd = parseMinutes(today.abhijitMuhurat.endTime)
        val abhijitActive = today.abhijitMuhurat.auspicious &&
            abhStart != null && abhEnd != null && isInsideWindow(nowMin, abhStart, abhEnd)

        val allSlots = today.dayChoghadiya + today.nightChoghadiya
        val activeSlot = allSlots.firstOrNull { slot ->
            val s = parseMinutes(slot.startTime) ?: return@firstOrNull false
            val e = parseMinutes(slot.endTime) ?: return@firstOrNull false
            isInsideWindow(nowMin, s, e)
        } ?: today.dayChoghadiya.first()

        val sMin = parseMinutes(activeSlot.startTime) ?: nowMin
        val eMin = parseMinutes(activeSlot.endTime) ?: (nowMin + 90)
        val (remMin, frac) = windowProgress(nowMin, sMin, eMin)

        val goodChoghadiya = activeSlot.quality == ChoghadiyaQuality.BEST || activeSlot.quality == ChoghadiyaQuality.GOOD
        val isAuspicious = !rahuActive && (abhijitActive || goodChoghadiya)

        return LiveMuhuratStatus(
            activeSlotTitle = activeSlot.name.get(lang),
            timeRange = "${activeSlot.startTime} – ${activeSlot.endTime}",
            isAuspicious = isAuspicious,
            isRahuKaalNow = rahuActive,
            isAbhijitNow = abhijitActive,
            remainingMinutes = remMin,
            progressFraction = frac
        )
    }

    private fun daysBetween(fromYear: Int, fromMonth: Int, fromDay: Int, toYear: Int, toMonth: Int, toDay: Int): Int {
        val c1 = Calendar.getInstance().apply {
            set(fromYear, fromMonth - 1, fromDay, 0, 0, 0)
            set(Calendar.MILLISECOND, 0)
        }
        val c2 = Calendar.getInstance().apply {
            set(toYear, toMonth - 1, toDay, 0, 0, 0)
            set(Calendar.MILLISECOND, 0)
        }
        return TimeUnit.MILLISECONDS.toDays(c2.timeInMillis - c1.timeInMillis).toInt().coerceAtLeast(0)
    }

    fun findNextEkadashi(today: PanchangDay, city: IndianCity, lang: AppLanguage): UpcomingMilestone? {
        val cal = Calendar.getInstance().apply {
            set(today.year, today.month - 1, today.day, 0, 0, 0)
            set(Calendar.MILLISECOND, 0)
        }
        for (offset in 0..20) {
            val y = cal.get(Calendar.YEAR)
            val m = cal.get(Calendar.MONTH) + 1
            val d = cal.get(Calendar.DAY_OF_MONTH)
            val dayPanchang = VedicAstronomyEngine.computeDay(y, m, d, city)
            if (dayPanchang.isEkadashi) {
                val ekName = "${dayPanchang.hinduMonthName.get(lang)} ${dayPanchang.tithi.name.get(lang)}"
                return UpcomingMilestone(
                    label = ekName,
                    dateIso = dayPanchang.dateIso,
                    year = y,
                    month = m,
                    day = d,
                    daysRemaining = offset
                )
            }
            cal.add(Calendar.DAY_OF_MONTH, 1)
        }
        return null
    }

    fun findNextFestival(today: PanchangDay, lang: AppLanguage): UpcomingMilestone? {
        val nextFest = VerifiedCalendarData.nextUpcomingFestival(today.dateIso) ?: return null
        val parts = nextFest.dateIso.split("-")
        if (parts.size != 3) return null
        val y = parts[0].toIntOrNull() ?: return null
        val m = parts[1].toIntOrNull() ?: return null
        val d = parts[2].toIntOrNull() ?: return null
        val diff = daysBetween(today.year, today.month, today.day, y, m, d)
        return UpcomingMilestone(
            label = nextFest.name.get(lang),
            dateIso = nextFest.dateIso,
            year = y,
            month = m,
            day = d,
            daysRemaining = diff
        )
    }
}
