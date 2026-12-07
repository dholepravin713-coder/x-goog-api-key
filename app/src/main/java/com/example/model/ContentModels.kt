package com.example.model

enum class FestivalCategory {
    MAJOR_HINDU,
    REGIONAL,
    VRAT,
    OBSERVANCE
}

data class FestivalEvent(
    val id: String,
    val dateIso: String,
    val name: LocalizedText,
    val shortSummary: LocalizedText,
    val significance: LocalizedText,
    val associatedTithi: LocalizedText,
    val pujaMuhurat: LocalizedText?,
    val regionalVariation: LocalizedText?,
    val category: FestivalCategory,
    val animationTheme: String = "NONE", // DIWALI, GANESH, HOLI, NAVRATRI, NONE
    val sourceRef: String
)

enum class VratType {
    EKADASHI,
    PRADOSH,
    SANKASHTI_CHATURTHI,
    VINAYAKI_CHATURTHI,
    SHIVRATRI,
    PURNIMA_VRAT,
    AMAVASYA_VRAT
}

data class VratEvent(
    val id: String,
    val dateIso: String,
    val type: VratType,
    val name: LocalizedText,
    val tithiStartEnd: String,
    val paranaDateIso: String,
    val paranaWindow: String,
    val significance: LocalizedText,
    val regionalNote: LocalizedText,
    val sourceRef: String
)

enum class EclipseKind {
    SOLAR_TOTAL,
    SOLAR_ANNULAR,
    SOLAR_PARTIAL,
    LUNAR_TOTAL,
    LUNAR_PARTIAL,
    LUNAR_PENUMBRAL
}

data class EclipseEvent(
    val id: String,
    val dateIso: String,
    val kind: EclipseKind,
    val title: LocalizedText,
    val startTimeIst: String,
    val maxTimeIst: String,
    val endTimeIst: String,
    val visibleGlobally: LocalizedText,
    val visibleInIndia: Boolean,
    val indiaVisibilityDetail: LocalizedText,
    val maharashtraVisibilityDetail: LocalizedText,
    val sutakApplicableInIndia: Boolean,
    val sutakInfo: LocalizedText,
    val regionalNote: LocalizedText,
    val sourceRef: String
)

data class RashiInfo(
    val index: Int,
    val symbol: String,
    val name: LocalizedText,
    val element: LocalizedText,
    val rulingPlanet: LocalizedText,
    val luckyColor: LocalizedText,
    val luckyNumber: String,
    val dailyGuidance: LocalizedText,
    val weeklyGuidance: LocalizedText,
    val monthlyGuidance: LocalizedText,
    val career: LocalizedText,
    val education: LocalizedText,
    val finance: LocalizedText,
    val family: LocalizedText,
    val health: LocalizedText
)

data class MarriageMuhuratEvent(
    val id: String,
    val dateIso: String,
    val muhuratWindow: String,
    val nakshatra: LocalizedText,
    val tithi: LocalizedText,
    val planetaryNote: LocalizedText,
    val regionalNote: LocalizedText,
    val sourceRef: String
)

enum class HolidayCategory {
    NATIONAL,
    CENTRAL_GOVT,
    MAHARASHTRA_GOVT,
    STATE_GOVT,
    BANK,
    PUBLIC,
    RESTRICTED,
    FESTIVAL,
    OBSERVANCE
}

data class GovernmentHoliday(
    val id: String,
    val dateIso: String,
    val stateCodes: List<String>, // "ALL" or list like ["MH", "GJ"]
    val name: LocalizedText,
    val description: LocalizedText,
    val category: HolidayCategory,
    val isGazettedPublic: Boolean,
    val sourceRef: String
)

enum class DinvisheshType {
    NATIONAL_INTERNATIONAL_DAY,
    HISTORICAL_EVENT,
    BIRTH_ANNIVERSARY,
    DEATH_ANNIVERSARY
}

data class DailyQuizQuestion(
    val id: String,
    val dateMonthDay: String, // MM-DD
    val subject: LocalizedText,
    val question: LocalizedText,
    val options: List<LocalizedText>,
    val correctIndex: Int,
    val explanation: LocalizedText,
    val sourceRef: String
)

data class DinvisheshEntry(
    val id: String,
    val monthDay: String, // MM-DD
    val yearOfEvent: Int?,
    val type: DinvisheshType,
    val title: LocalizedText,
    val explanation: LocalizedText,
    val examImportance: LocalizedText,
    val subject: LocalizedText,
    val examTags: List<String>,
    val sourceRef: String
)

enum class ArticleCategory {
    HEALTH,
    AGRICULTURE,
    SEASONAL,
    CULTURE,
    RELIGIOUS,
    EDUCATION,
    GENERAL_KNOWLEDGE,
    RECIPE,
    HISTORY
}

data class HeritageArticle(
    val id: String,
    val month: Int,
    val category: ArticleCategory,
    val title: LocalizedText,
    val subtitle: LocalizedText,
    val body: LocalizedText,
    val readMinutes: Int,
    val sourceRef: String
)

data class DailyQuote(
    val quote: LocalizedText,
    val attribution: LocalizedText
)

enum class SearchResultCategory {
    FESTIVAL,
    VRAT,
    HOLIDAY,
    DINVISHESH,
    RASHI,
    ARTICLE,
    PANCHANG_TERM,
    ECLIPSE
}

data class SearchResultItem(
    val id: String,
    val category: SearchResultCategory,
    val title: String,
    val subtitle: String,
    val dateIso: String? = null,
    val targetSection: String
)
