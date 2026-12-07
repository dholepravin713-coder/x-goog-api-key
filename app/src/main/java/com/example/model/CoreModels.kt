package com.example.model

enum class AppLanguage(
    val code: String,
    val nativeLabel: String,
    val englishLabel: String,
    val badge: String
) {
    MARATHI("mr", "मराठी", "Marathi", "म"),
    HINDI("hi", "हिन्दी", "Hindi", "हि"),
    GUJARATI("gu", "ગુજરાતી", "Gujarati", "ગુ"),
    ENGLISH("en", "English", "English", "EN");

    companion object {
        fun fromCode(code: String?): AppLanguage =
            entries.firstOrNull { it.code == code } ?: MARATHI
    }
}

data class LocalizedText(
    val en: String,
    val mr: String,
    val hi: String,
    val gu: String
) {
    fun get(language: AppLanguage): String = when (language) {
        AppLanguage.MARATHI -> mr.ifBlank { en }
        AppLanguage.HINDI -> hi.ifBlank { en }
        AppLanguage.GUJARATI -> gu.ifBlank { en }
        AppLanguage.ENGLISH -> en
    }
}

enum class CalendarViewStyle {
    TRADITIONAL,
    MODERN,
    COMPACT;

    companion object {
        fun fromName(raw: String?): CalendarViewStyle =
            entries.firstOrNull { it.name == raw } ?: TRADITIONAL
    }
}

data class IndianCity(
    val id: String,
    val name: LocalizedText,
    val stateCode: String,
    val stateName: LocalizedText,
    val latitude: Double,
    val longitude: Double,
    val timeZoneId: String = "Asia/Kolkata"
)

data class IndianState(
    val code: String,
    val name: LocalizedText
)

data class TimedPanchangElement(
    val index: Int,
    val name: LocalizedText,
    val startTime: String,
    val endTime: String,
    val extraTag: String = ""
)

data class TimeWindow(
    val label: LocalizedText,
    val startTime: String,
    val endTime: String,
    val auspicious: Boolean = false,
    val note: LocalizedText? = null
)

enum class ChoghadiyaQuality {
    BEST,
    GOOD,
    NEUTRAL,
    INAUSPICIOUS
}

data class ChoghadiyaSlot(
    val name: LocalizedText,
    val startTime: String,
    val endTime: String,
    val quality: ChoghadiyaQuality,
    val isDaytime: Boolean
)

data class PanchangDay(
    val year: Int,
    val month: Int,
    val day: Int,
    val dateIso: String,
    val dayOfWeekIndex: Int, // 0 = Sunday .. 6 = Saturday
    val city: IndianCity,
    val sakaYear: Int,
    val sakaMonthName: LocalizedText,
    val sakaDay: Int,
    val vikramSamvat: Int,
    val hinduMonthName: LocalizedText,
    val pakshaIndex: Int, // 0 = Shukla, 1 = Krishna
    val pakshaName: LocalizedText,
    val tithiNumberInMonth: Int, // 1..30 (1..15 Shukla, 16..30 Krishna)
    val tithi: TimedPanchangElement,
    val nakshatra: TimedPanchangElement,
    val yoga: TimedPanchangElement,
    val karana: TimedPanchangElement,
    val secondKarana: TimedPanchangElement,
    val moonRashi: LocalizedText,
    val sunRashi: LocalizedText,
    val sunrise: String,
    val sunset: String,
    val moonrise: String,
    val moonset: String,
    val rahuKaal: TimeWindow,
    val yamaganda: TimeWindow,
    val gulikaKaal: TimeWindow,
    val abhijitMuhurat: TimeWindow,
    val brahmaMuhurat: TimeWindow,
    val durMuhurat: TimeWindow,
    val amritKaal: TimeWindow,
    val dayChoghadiya: List<ChoghadiyaSlot>,
    val nightChoghadiya: List<ChoghadiyaSlot>,
    val panchakActive: Boolean,
    val bhadraWindow: TimeWindow?,
    val isEkadashi: Boolean,
    val isPurnima: Boolean,
    val isAmavasya: Boolean,
    val isPradosh: Boolean,
    val isSankashti: Boolean,
    val isVinayaki: Boolean,
    val calculationMethod: String,
    val timezoneLabel: String,
    val lastUpdatedLabel: String
)
