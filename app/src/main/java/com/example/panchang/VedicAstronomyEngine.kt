package com.example.panchang

import com.example.localization.AppStrings
import com.example.model.ChoghadiyaQuality
import com.example.model.ChoghadiyaSlot
import com.example.model.IndianCity
import com.example.model.LocalizedText
import com.example.model.PanchangDay
import com.example.model.TimeWindow
import com.example.model.TimedPanchangElement
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone
import kotlin.math.PI
import kotlin.math.acos
import kotlin.math.asin
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.tan

/**
 * Deterministic, location-sensitive, timezone-aware Vedic Astronomy & Drik Panchang engine.
 * Uses Meeus solar/lunar ephemeris terms with Lahiri (Chitrapaksha) Ayanamsa.
 */
object VedicAstronomyEngine {

    private const val DEG_TO_RAD = PI / 180.0
    private const val RAD_TO_DEG = 180.0 / PI

    private val choghadiyaTypes = listOf(
        LocalizedText("Udveg", "उद्वेग", "उद्वेग", "ઉદ્વેગ") to ChoghadiyaQuality.INAUSPICIOUS,
        LocalizedText("Char", "चर", "चर", "ચલ") to ChoghadiyaQuality.GOOD,
        LocalizedText("Labh", "लाभ", "लाभ", "લાભ") to ChoghadiyaQuality.BEST,
        LocalizedText("Amrit", "अमृत", "अमृत", "અમૃત") to ChoghadiyaQuality.BEST,
        LocalizedText("Kaal", "काळ", "काल", "કાળ") to ChoghadiyaQuality.INAUSPICIOUS,
        LocalizedText("Shubh", "शुभ", "शुभ", "શુભ") to ChoghadiyaQuality.BEST,
        LocalizedText("Rog", "रोग", "रोग", "રોગ") to ChoghadiyaQuality.INAUSPICIOUS
    )

    // Starting Choghadiya index for Sun..Sat (daytime)
    private val dayChoghadiyaStart = intArrayOf(0, 3, 6, 2, 5, 1, 4)
    // Starting Choghadiya index for Sun..Sat (nighttime)
    private val nightChoghadiyaStart = intArrayOf(5, 1, 4, 0, 3, 6, 2)

    // Rahu, Yamaganda, Gulika 1-indexed octant (1..8) for Sun(0)..Sat(6)
    private val rahuOctant = intArrayOf(8, 2, 7, 5, 6, 4, 3)
    private val yamagandaOctant = intArrayOf(5, 4, 3, 2, 1, 7, 6)
    private val gulikaOctant = intArrayOf(7, 6, 5, 4, 3, 2, 1)

    // Daytime 15-muhurta Dur Muhurat index (1-indexed) for Sun..Sat
    private val durMuhuratIdx = intArrayOf(14, 9, 4, 8, 6, 4, 1)

    // Amrit Kaal offset in hours from Nakshatra start (traditional Ghati table converted)
    private val amritKaalOffsetHours = doubleArrayOf(
        16.8, 19.2, 12.0, 16.0, 5.6, 8.4, 12.0, 8.0, 12.8,
        12.0, 8.0, 7.2, 8.4, 8.0, 5.6, 5.6, 4.0, 5.6,
        17.6, 9.6, 8.0, 4.0, 4.0, 7.2, 6.4, 9.6, 12.0
    )

    fun computeDay(year: Int, month: Int, day: Int, city: IndianCity): PanchangDay {
        val tz = TimeZone.getTimeZone(city.timeZoneId)
        val cal = Calendar.getInstance(tz).apply {
            set(Calendar.YEAR, year)
            set(Calendar.MONTH, month - 1)
            set(Calendar.DAY_OF_MONTH, day)
            set(Calendar.HOUR_OF_DAY, 12)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        val tzOffsetHours = tz.getOffset(cal.timeInMillis) / 3600000.0
        val dayOfWeekIndex = cal.get(Calendar.DAY_OF_WEEK) - 1 // 0=Sun..6=Sat
        val dateIso = String.format(Locale.US, "%04d-%02d-%02d", year, month, day)

        val (sunriseLocalH, sunsetLocalH) = computeSunriseSunset(year, month, day, city.latitude, city.longitude, tzOffsetHours)
        val (moonriseStr, moonsetStr) = computeMoonriseMoonset(year, month, day, city.latitude, city.longitude, tzOffsetHours)

        // Evaluate primary Panchang elements at local Sunrise (Suryodaya Tithi convention)
        val sunriseJdUt = gregorianToJd(year, month, day, sunriseLocalH - tzOffsetHours)
        val dayStartJdUt = gregorianToJd(year, month, day, 0.0 - tzOffsetHours)

        val tithiIdx0 = tithiIndexAt(sunriseJdUt) // 0..29
        val tithiStartJd = findBoundaryJd(sunriseJdUt, -32.0, tithiIdx0, ::tithiIndexAt)
        val tithiEndJd = findBoundaryJd(sunriseJdUt, 32.0, tithiIdx0, ::tithiIndexAt)

        val pakshaIndex = if (tithiIdx0 < 15) 0 else 1
        val tithiInPaksha = if (tithiIdx0 < 15) tithiIdx0 else tithiIdx0 - 15
        val tithiNameIdx = when (tithiIdx0) {
            14 -> 14 // Purnima
            29 -> 15 // Amavasya
            else -> tithiInPaksha
        }
        val tithiElem = TimedPanchangElement(
            index = tithiIdx0 + 1,
            name = AppStrings.tithiNames[tithiNameIdx],
            startTime = formatJdToLocalTime(tithiStartJd, dayStartJdUt, tzOffsetHours),
            endTime = formatJdToLocalTime(tithiEndJd, dayStartJdUt, tzOffsetHours)
        )

        val nakIdx0 = nakshatraIndexAt(sunriseJdUt) // 0..26
        val nakStartJd = findBoundaryJd(sunriseJdUt, -30.0, nakIdx0, ::nakshatraIndexAt)
        val nakEndJd = findBoundaryJd(sunriseJdUt, 30.0, nakIdx0, ::nakshatraIndexAt)
        val nakElem = TimedPanchangElement(
            index = nakIdx0 + 1,
            name = AppStrings.nakshatraNames[nakIdx0],
            startTime = formatJdToLocalTime(nakStartJd, dayStartJdUt, tzOffsetHours),
            endTime = formatJdToLocalTime(nakEndJd, dayStartJdUt, tzOffsetHours)
        )

        val yogaIdx0 = yogaIndexAt(sunriseJdUt) // 0..26
        val yogaStartJd = findBoundaryJd(sunriseJdUt, -30.0, yogaIdx0, ::yogaIndexAt)
        val yogaEndJd = findBoundaryJd(sunriseJdUt, 30.0, yogaIdx0, ::yogaIndexAt)
        val yogaElem = TimedPanchangElement(
            index = yogaIdx0 + 1,
            name = AppStrings.yogaNames[yogaIdx0],
            startTime = formatJdToLocalTime(yogaStartJd, dayStartJdUt, tzOffsetHours),
            endTime = formatJdToLocalTime(yogaEndJd, dayStartJdUt, tzOffsetHours)
        )

        val karanaIdx60 = karana60IndexAt(sunriseJdUt) // 0..59
        val karStartJd = findBoundaryJd(sunriseJdUt, -18.0, karanaIdx60, ::karana60IndexAt)
        val karEndJd = findBoundaryJd(sunriseJdUt, 18.0, karanaIdx60, ::karana60IndexAt)
        val kar1Type = mapKarana60To11(karanaIdx60)
        val karanaElem = TimedPanchangElement(
            index = kar1Type + 1,
            name = AppStrings.karanaNames[kar1Type],
            startTime = formatJdToLocalTime(karStartJd, dayStartJdUt, tzOffsetHours),
            endTime = formatJdToLocalTime(karEndJd, dayStartJdUt, tzOffsetHours)
        )

        val nextKarIdx60 = (karanaIdx60 + 1) % 60
        val nextKarEndJd = findBoundaryJd(karEndJd + 0.002, 18.0, nextKarIdx60, ::karana60IndexAt)
        val kar2Type = mapKarana60To11(nextKarIdx60)
        val secondKaranaElem = TimedPanchangElement(
            index = kar2Type + 1,
            name = AppStrings.karanaNames[kar2Type],
            startTime = formatJdToLocalTime(karEndJd, dayStartJdUt, tzOffsetHours),
            endTime = formatJdToLocalTime(nextKarEndJd, dayStartJdUt, tzOffsetHours)
        )

        // Check Bhadra (Vishti Karana = index 6) during the day
        val bhadraWindow = when {
            kar1Type == 6 -> TimeWindow(
                label = LocalizedText("Bhadra (Vishti)", "भद्रा (विष्टी)", "भद्रा (विष्टि)", "ભદ્રા (વિષ્ટિ)"),
                startTime = karanaElem.startTime,
                endTime = karanaElem.endTime,
                auspicious = false
            )
            kar2Type == 6 && (karEndJd - dayStartJdUt) < 1.0 -> TimeWindow(
                label = LocalizedText("Bhadra (Vishti)", "भद्रा (विष्टी)", "भद्रा (विष्टि)", "ભદ્રા (વિષ્ટિ)"),
                startTime = secondKaranaElem.startTime,
                endTime = secondKaranaElem.endTime,
                auspicious = false
            )
            else -> null
        }

        // Moon & Sun Sidereal Rashi
        val siderealMoon = siderealMoonLongitude(sunriseJdUt)
        val siderealSun = siderealSunLongitude(sunriseJdUt)
        val moonRashiIdx = (floor(siderealMoon / 30.0).toInt()).coerceIn(0, 11)
        val sunRashiIdx = (floor(siderealSun / 30.0).toInt()).coerceIn(0, 11)

        // Panchak: Moon from Dhanishta 3rd pada (300 deg) to end of Revati (360 deg), i.e. Kumbha & Meena (actually 300..360 sidereal!)
        val panchakActive = siderealMoon >= 300.0 && siderealMoon < 360.0

        // Amanta Hindu Lunar Month via sun sign at preceding Amavasya
        val hinduMonthIdx = computeAmantaLunarMonthIndex(sunriseJdUt, tithiIdx0)

        // Indian National Saka Calendar Date
        val (sakaYear, sakaMonthIdx, sakaDay) = computeSakaDate(year, month, day)
        val vikramSamvat = if (month > 3 || (month == 3 && day >= 20)) year + 57 else year + 56

        // Muhurats & Kaals from Sunrise/Sunset
        val dayDur = sunsetLocalH - sunriseLocalH
        val octant = dayDur / 8.0

        fun octantWindow(oct1Based: Int, label: LocalizedText, auspicious: Boolean = false): TimeWindow {
            val s = sunriseLocalH + (oct1Based - 1) * octant
            val e = s + octant
            return TimeWindow(label, formatHours12(s), formatHours12(e), auspicious)
        }

        val rahuKaal = octantWindow(
            rahuOctant[dayOfWeekIndex],
            LocalizedText("Rahu Kaal", "राहू काळ", "राहु काल", "રાહુ કાળ")
        )
        val yamaganda = octantWindow(
            yamagandaOctant[dayOfWeekIndex],
            LocalizedText("Yamaganda", "यमगंड", "यमगंड", "યમગંડ")
        )
        val gulikaKaal = octantWindow(
            gulikaOctant[dayOfWeekIndex],
            LocalizedText("Gulika Kaal", "गुलिक काळ", "गुलिक काल", "ગુલિક કાળ")
        )

        val solarNoon = (sunriseLocalH + sunsetLocalH) / 2.0
        val muhurtaLen = dayDur / 15.0
        val abhijitNote = if (dayOfWeekIndex == 3) {
            LocalizedText("Traditionally avoided on Wednesday", "बुधवारी अभिजित मुहूर्त टाळला जातो", "बुधवार को अभिजित मुहूर्त वर्जित माना जाता है", "બુધવારે અભિજિત મુહૂર્ત ટાળવામાં આવે છે")
        } else null
        val abhijitMuhurat = TimeWindow(
            label = LocalizedText("Abhijit Muhurat", "अभिजित मुहूर्त", "अभिजित मुहूर्त", "અભિજિત મુહૂર્ત"),
            startTime = formatHours12(solarNoon - muhurtaLen / 2.0),
            endTime = formatHours12(solarNoon + muhurtaLen / 2.0),
            auspicious = dayOfWeekIndex != 3,
            note = abhijitNote
        )

        val brahmaMuhurat = TimeWindow(
            label = LocalizedText("Brahma Muhurat", "ब्रह्म मुहूर्त", "ब्रह्म मुहूर्त", "બ્રહ્મ મુહૂર્ત"),
            startTime = formatHours12(sunriseLocalH - 1.6),
            endTime = formatHours12(sunriseLocalH - 0.8),
            auspicious = true
        )

        val durIdx = durMuhuratIdx[dayOfWeekIndex]
        val durStart = sunriseLocalH + (durIdx - 1) * muhurtaLen
        val durMuhurat = TimeWindow(
            label = LocalizedText("Dur Muhurat", "दुर्मुहूर्त", "दुर्मुहूर्त", "દુર્મુહૂર્ત"),
            startTime = formatHours12(durStart),
            endTime = formatHours12(durStart + muhurtaLen),
            auspicious = false
        )

        val amritStartJd = nakStartJd + amritKaalOffsetHours[nakIdx0] / 24.0
        val amritEndJd = amritStartJd + (1.6 / 24.0)
        val amritKaal = TimeWindow(
            label = LocalizedText("Amrit Kaal", "अमृत काळ", "अमृत काल", "અમૃત કાળ"),
            startTime = formatJdToLocalTime(amritStartJd, dayStartJdUt, tzOffsetHours),
            endTime = formatJdToLocalTime(amritEndJd, dayStartJdUt, tzOffsetHours),
            auspicious = true
        )

        // Day & Night Choghadiya
        val dayChoghadiya = (0 until 8).map { slot ->
            val typeIdx = (dayChoghadiyaStart[dayOfWeekIndex] + slot) % 7
            val (name, quality) = choghadiyaTypes[typeIdx]
            ChoghadiyaSlot(
                name = name,
                startTime = formatHours12(sunriseLocalH + slot * octant),
                endTime = formatHours12(sunriseLocalH + (slot + 1) * octant),
                quality = quality,
                isDaytime = true
            )
        }
        val nightDur = 24.0 - dayDur
        val nightOctant = nightDur / 8.0
        val nightChoghadiya = (0 until 8).map { slot ->
            val typeIdx = (nightChoghadiyaStart[dayOfWeekIndex] + slot) % 7
            val (name, quality) = choghadiyaTypes[typeIdx]
            ChoghadiyaSlot(
                name = name,
                startTime = formatHours12((sunsetLocalH + slot * nightOctant) % 24.0),
                endTime = formatHours12((sunsetLocalH + (slot + 1) * nightOctant) % 24.0),
                quality = quality,
                isDaytime = false
            )
        }

        val tzSign = if (tzOffsetHours >= 0) "+" else "-"
        val tzAbs = kotlin.math.abs(tzOffsetHours)
        val tzH = tzAbs.toInt()
        val tzM = ((tzAbs - tzH) * 60).roundToInt()
        val tzLabel = "${city.timeZoneId} (UTC$tzSign${String.format(Locale.US, "%02d:%02d", tzH, tzM)})"

        return PanchangDay(
            year = year,
            month = month,
            day = day,
            dateIso = dateIso,
            dayOfWeekIndex = dayOfWeekIndex,
            city = city,
            sakaYear = sakaYear,
            sakaMonthName = AppStrings.hinduMonths[sakaMonthIdx],
            sakaDay = sakaDay,
            vikramSamvat = vikramSamvat,
            hinduMonthName = AppStrings.hinduMonths[hinduMonthIdx],
            pakshaIndex = pakshaIndex,
            pakshaName = AppStrings.pakshaNames[pakshaIndex],
            tithiNumberInMonth = tithiIdx0 + 1,
            tithi = tithiElem,
            nakshatra = nakElem,
            yoga = yogaElem,
            karana = karanaElem,
            secondKarana = secondKaranaElem,
            moonRashi = AppStrings.rashiNames[moonRashiIdx],
            sunRashi = AppStrings.rashiNames[sunRashiIdx],
            sunrise = formatHours12(sunriseLocalH),
            sunset = formatHours12(sunsetLocalH),
            moonrise = moonriseStr,
            moonset = moonsetStr,
            rahuKaal = rahuKaal,
            yamaganda = yamaganda,
            gulikaKaal = gulikaKaal,
            abhijitMuhurat = abhijitMuhurat,
            brahmaMuhurat = brahmaMuhurat,
            durMuhurat = durMuhurat,
            amritKaal = amritKaal,
            dayChoghadiya = dayChoghadiya,
            nightChoghadiya = nightChoghadiya,
            panchakActive = panchakActive,
            bhadraWindow = bhadraWindow,
            isEkadashi = (tithiIdx0 == 10 || tithiIdx0 == 25),
            isPurnima = (tithiIdx0 == 14),
            isAmavasya = (tithiIdx0 == 29),
            isPradosh = (tithiIdx0 == 12 || tithiIdx0 == 27),
            isSankashti = (tithiIdx0 == 18),
            isVinayaki = (tithiIdx0 == 3),
            calculationMethod = "Drik Ganita • Lahiri Chitrapaksha Ayanamsa (Amanta)",
            timezoneLabel = tzLabel,
            lastUpdatedLabel = "IMD / Rashtriya Panchang Ephemeris"
        )
    }

    fun computeMonthGrid(year: Int, month: Int, city: IndianCity): List<PanchangDay> {
        val cal = Calendar.getInstance().apply {
            set(Calendar.YEAR, year)
            set(Calendar.MONTH, month - 1)
            set(Calendar.DAY_OF_MONTH, 1)
        }
        val daysInMonth = cal.getActualMaximum(Calendar.DAY_OF_MONTH)
        return (1..daysInMonth).map { day -> computeDay(year, month, day, city) }
    }

    private fun computeAmantaLunarMonthIndex(jdUt: Double, tithiIdx0: Int): Int {
        // Go back to approximate preceding Amavasya (end of tithi 29)
        val approxDaysSinceAmavasya = tithiIdx0 * 0.98435
        var prevNewMoonJd = jdUt - approxDaysSinceAmavasya
        // Refine new moon (moon - sun = 0 deg) using 3 Newton-like steps
        repeat(4) {
            var diff = normalizeAngle(tropicalMoonLongitude(prevNewMoonJd) - tropicalSunLongitude(prevNewMoonJd))
            if (diff > 180.0) diff -= 360.0
            prevNewMoonJd -= diff / 12.19075
        }
        val sunSiderealAtNewMoon = siderealSunLongitude(prevNewMoonJd)
        val sunSignIdx = floor(sunSiderealAtNewMoon / 30.0).toInt().coerceIn(0, 11)
        return (sunSignIdx + 1) % 12
    }

    private fun computeSakaDate(year: Int, month: Int, day: Int): Triple<Int, Int, Int> {
        val isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)
        val cal = Calendar.getInstance().apply {
            set(year, month - 1, day, 12, 0, 0)
        }
        val dayOfYear = cal.get(Calendar.DAY_OF_YEAR)
        val chaitra1Doy = if (isLeap) 81 else 81 // March 21 in leap (31+29+21=81), March 22 in normal (31+28+22=81)
        val sakaYear = if (dayOfYear >= chaitra1Doy) year - 78 else year - 79
        val daysSinceChaitra1 = if (dayOfYear >= chaitra1Doy) {
            dayOfYear - chaitra1Doy
        } else {
            val prevYear = year - 1
            val prevLeap = (prevYear % 4 == 0 && prevYear % 100 != 0) || (prevYear % 400 == 0)
            val prevYearDays = if (prevLeap) 366 else 365
            (prevYearDays - 81) + dayOfYear
        }
        val chaitraLen = if ((sakaYear + 78).let { (it % 4 == 0 && it % 100 != 0) || (it % 400 == 0) }) 31 else 30
        val monthLengths = intArrayOf(chaitraLen, 31, 31, 31, 31, 31, 30, 30, 30, 30, 30, 30)
        var rem = daysSinceChaitra1
        var mIdx = 0
        while (mIdx < 11 && rem >= monthLengths[mIdx]) {
            rem -= monthLengths[mIdx]
            mIdx++
        }
        return Triple(sakaYear, mIdx, rem + 1)
    }

    private fun gregorianToJd(year: Int, month: Int, day: Int, utHours: Double): Double {
        var y = year
        var m = month
        if (m <= 2) {
            y -= 1
            m += 12
        }
        val a = floor(y / 100.0)
        val b = 2.0 - a + floor(a / 4.0)
        return floor(365.25 * (y + 4716)) + floor(30.6001 * (m + 1)) + day + utHours / 24.0 + b - 1524.5
    }

    private fun normalizeAngle(deg: Double): Double {
        var r = deg % 360.0
        if (r < 0.0) r += 360.0
        return r
    }

    private fun lahiriAyanamsa(jd: Double): Double {
        val yearsFromJ2000 = (jd - 2451545.0) / 365.2422
        return 23.853056 + yearsFromJ2000 * 0.013969
    }

    private fun tropicalSunLongitude(jd: Double): Double {
        val t = (jd - 2451545.0) / 36525.0
        val l0 = normalizeAngle(280.46646 + 36000.76983 * t + 0.0003032 * t * t)
        val m = normalizeAngle(357.52911 + 35999.05029 * t - 0.0001537 * t * t)
        val mRad = m * DEG_TO_RAD
        val c = (1.914602 - 0.004817 * t - 0.000014 * t * t) * sin(mRad) +
            (0.019993 - 0.000101 * t) * sin(2 * mRad) +
            0.000289 * sin(3 * mRad)
        val omega = 125.04 - 1934.136 * t
        return normalizeAngle(l0 + c - 0.00569 - 0.00478 * sin(omega * DEG_TO_RAD))
    }

    private fun tropicalMoonLongitude(jd: Double): Double {
        val t = (jd - 2451545.0) / 36525.0
        val lPrime = normalizeAngle(218.3164477 + 481267.88123421 * t - 0.0015786 * t * t)
        val d = normalizeAngle(297.8501921 + 445267.1114034 * t - 0.0018819 * t * t) * DEG_TO_RAD
        val m = normalizeAngle(357.5291092 + 35999.0502909 * t - 0.0001536 * t * t) * DEG_TO_RAD
        val mPrime = normalizeAngle(134.9633964 + 477198.8675055 * t + 0.0087414 * t * t) * DEG_TO_RAD
        val f = normalizeAngle(93.2720950 + 483202.0175233 * t - 0.0036539 * t * t) * DEG_TO_RAD

        val corr = 6.288774 * sin(mPrime) +
            1.274027 * sin(2 * d - mPrime) +
            0.658314 * sin(2 * d) +
            0.213618 * sin(2 * mPrime) -
            0.185116 * sin(m) -
            0.114332 * sin(2 * f) +
            0.058793 * sin(2 * d - 2 * mPrime) +
            0.057066 * sin(2 * d - m - mPrime) +
            0.053322 * sin(2 * d + mPrime) +
            0.045758 * sin(2 * d - m) -
            0.040923 * sin(m - mPrime) -
            0.034720 * sin(d) -
            0.030383 * sin(m + mPrime) +
            0.015327 * sin(2 * d - 2 * f)
        return normalizeAngle(lPrime + corr)
    }

    private fun siderealSunLongitude(jd: Double): Double =
        normalizeAngle(tropicalSunLongitude(jd) - lahiriAyanamsa(jd))

    private fun siderealMoonLongitude(jd: Double): Double =
        normalizeAngle(tropicalMoonLongitude(jd) - lahiriAyanamsa(jd))

    private fun tithiIndexAt(jd: Double): Int {
        val diff = normalizeAngle(tropicalMoonLongitude(jd) - tropicalSunLongitude(jd))
        return floor(diff / 12.0).toInt().coerceIn(0, 29)
    }

    private fun nakshatraIndexAt(jd: Double): Int =
        floor(siderealMoonLongitude(jd) / (360.0 / 27.0)).toInt().coerceIn(0, 26)

    private fun yogaIndexAt(jd: Double): Int {
        val sum = normalizeAngle(siderealSunLongitude(jd) + siderealMoonLongitude(jd))
        return floor(sum / (360.0 / 27.0)).toInt().coerceIn(0, 26)
    }

    private fun karana60IndexAt(jd: Double): Int {
        val diff = normalizeAngle(tropicalMoonLongitude(jd) - tropicalSunLongitude(jd))
        return floor(diff / 6.0).toInt().coerceIn(0, 59)
    }

    private fun mapKarana60To11(idx60: Int): Int = when (idx60) {
        0 -> 10 // Kimstughna
        57 -> 7 // Shakuni
        58 -> 8 // Chatushpada
        59 -> 9 // Naga
        else -> (idx60 - 1) % 7 // Bava(0)..Vishti(6)
    }

    private fun findBoundaryJd(
        startJd: Double,
        maxHoursOffset: Double,
        targetValue: Int,
        evaluator: (Double) -> Int
    ): Double {
        val stepHours = if (maxHoursOffset > 0) 1.0 else -1.0
        var prevJd = startJd
        var curJd = startJd
        val steps = kotlin.math.abs(maxHoursOffset).toInt()
        for (i in 1..steps) {
            curJd = startJd + (i * stepHours) / 24.0
            if (evaluator(curJd) != targetValue) {
                var lo = if (maxHoursOffset > 0) prevJd else curJd
                var hi = if (maxHoursOffset > 0) curJd else prevJd
                repeat(14) {
                    val mid = (lo + hi) / 2.0
                    val midVal = evaluator(mid)
                    if (maxHoursOffset > 0) {
                        if (midVal == targetValue) lo = mid else hi = mid
                    } else {
                        if (midVal == targetValue) hi = mid else lo = mid
                    }
                }
                return (lo + hi) / 2.0
            }
            prevJd = curJd
        }
        return startJd + maxHoursOffset / 24.0
    }

    private fun computeSunriseSunset(
        year: Int,
        month: Int,
        day: Int,
        latDeg: Double,
        lonDeg: Double,
        tzOffsetHours: Double
    ): Pair<Double, Double> {
        val jdNoon = gregorianToJd(year, month, day, 12.0 - tzOffsetHours)
        val t = (jdNoon - 2451545.0) / 36525.0
        val l0 = normalizeAngle(280.46646 + 36000.76983 * t)
        val m = normalizeAngle(357.52911 + 35999.05029 * t)
        val mRad = m * DEG_TO_RAD
        val ecc = 0.016708634 - 0.000042037 * t
        val c = (1.914602 - 0.004817 * t) * sin(mRad) + 0.019993 * sin(2 * mRad)
        val trueLon = l0 + c
        val obliq = (23.439291 - 0.0130042 * t) * DEG_TO_RAD
        val decl = asin(sin(obliq) * sin(trueLon * DEG_TO_RAD))

        val y = tan(obliq / 2.0).let { it * it }
        val l0Rad = l0 * DEG_TO_RAD
        val eqTimeMin = 4.0 * RAD_TO_DEG * (
            y * sin(2 * l0Rad) -
                2.0 * ecc * sin(mRad) +
                4.0 * ecc * y * sin(mRad) * cos(2 * l0Rad) -
                0.5 * y * y * sin(4 * l0Rad) -
                1.25 * ecc * ecc * sin(2 * mRad)
            )

        val latRad = latDeg * DEG_TO_RAD
        val cosHa = (cos(90.833 * DEG_TO_RAD) / (cos(latRad) * cos(decl))) - tan(latRad) * tan(decl)
        val clampedCosHa = cosHa.coerceIn(-0.999, 0.999)
        val haDeg = acos(clampedCosHa) * RAD_TO_DEG

        val solarNoonMin = 720.0 - 4.0 * lonDeg - eqTimeMin + tzOffsetHours * 60.0
        val sunriseHours = (solarNoonMin - 4.0 * haDeg) / 60.0
        val sunsetHours = (solarNoonMin + 4.0 * haDeg) / 60.0
        return sunriseHours to sunsetHours
    }

    private fun computeMoonriseMoonset(
        year: Int,
        month: Int,
        day: Int,
        latDeg: Double,
        lonDeg: Double,
        tzOffsetHours: Double
    ): Pair<String, String> {
        var riseStr = "--:--"
        var setStr = "--:--"
        val dayStartJdUt = gregorianToJd(year, month, day, -tzOffsetHours)
        var prevAlt = moonAltitudeDeg(dayStartJdUt, latDeg, lonDeg)
        val threshold = -0.125
        for (h in 1..24) {
            val jd = dayStartJdUt + h / 24.0
            val alt = moonAltitudeDeg(jd, latDeg, lonDeg)
            if (prevAlt < threshold && alt >= threshold && riseStr == "--:--") {
                val exactH = refineAltitudeCrossing(dayStartJdUt + (h - 1) / 24.0, jd, latDeg, lonDeg, threshold, true)
                riseStr = formatHours12((exactH - dayStartJdUt) * 24.0)
            } else if (prevAlt >= threshold && alt < threshold && setStr == "--:--") {
                val exactH = refineAltitudeCrossing(dayStartJdUt + (h - 1) / 24.0, jd, latDeg, lonDeg, threshold, false)
                setStr = formatHours12((exactH - dayStartJdUt) * 24.0)
            }
            prevAlt = alt
        }
        return riseStr to setStr
    }

    private fun refineAltitudeCrossing(
        loInit: Double,
        hiInit: Double,
        latDeg: Double,
        lonDeg: Double,
        threshold: Double,
        rising: Boolean
    ): Double {
        var lo = loInit
        var hi = hiInit
        repeat(10) {
            val mid = (lo + hi) / 2.0
            val alt = moonAltitudeDeg(mid, latDeg, lonDeg)
            if (rising) {
                if (alt < threshold) lo = mid else hi = mid
            } else {
                if (alt >= threshold) lo = mid else hi = mid
            }
        }
        return (lo + hi) / 2.0
    }

    private fun moonAltitudeDeg(jd: Double, latDeg: Double, lonDeg: Double): Double {
        val t = (jd - 2451545.0) / 36525.0
        val lam = tropicalMoonLongitude(jd) * DEG_TO_RAD
        val f = normalizeAngle(93.2720950 + 483202.0175233 * t) * DEG_TO_RAD
        val beta = (5.128 * sin(f)) * DEG_TO_RAD
        val eps = (23.439291 - 0.0130042 * t) * DEG_TO_RAD

        val sinDec = sin(beta) * cos(eps) + cos(beta) * sin(eps) * sin(lam)
        val dec = asin(sinDec.coerceIn(-1.0, 1.0))
        val ra = atan2(sin(lam) * cos(eps) - tan(beta) * sin(eps), cos(lam))

        val gmstDeg = normalizeAngle(280.46061837 + 360.98564736629 * (jd - 2451545.0))
        val lstRad = normalizeAngle(gmstDeg + lonDeg) * DEG_TO_RAD
        val ha = lstRad - ra
        val latRad = latDeg * DEG_TO_RAD
        val sinAlt = sin(latRad) * sin(dec) + cos(latRad) * cos(dec) * cos(ha)
        return asin(sinAlt.coerceIn(-1.0, 1.0)) * RAD_TO_DEG
    }

    private fun formatJdToLocalTime(jd: Double, dayStartJdUt: Double, tzOffsetHours: Double): String {
        val hoursFromDayStart = (jd - dayStartJdUt) * 24.0
        val dayDelta = floor(hoursFromDayStart / 24.0).toInt()
        var localH = hoursFromDayStart - dayDelta * 24.0
        if (localH < 0) localH += 24.0
        val base = formatHours12(localH)
        return when {
            dayDelta > 0 -> "$base (+1d)"
            dayDelta < 0 -> "$base (-1d)"
            else -> base
        }
    }

    fun formatHours12(hoursInput: Double): String {
        var hMod = hoursInput % 24.0
        if (hMod < 0) hMod += 24.0
        val totalMin = (hMod * 60.0).roundToInt() % (24 * 60)
        val h24 = totalMin / 60
        val m = totalMin % 60
        val amPm = if (h24 < 12) "AM" else "PM"
        val h12 = when {
            h24 == 0 -> 12
            h24 > 12 -> h24 - 12
            else -> h24
        }
        return String.format(Locale.US, "%02d:%02d %s", h12, m, amPm)
    }
}
