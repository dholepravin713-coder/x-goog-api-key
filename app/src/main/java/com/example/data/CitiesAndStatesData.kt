package com.example.data

import com.example.model.IndianCity
import com.example.model.IndianState
import com.example.model.LocalizedText
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

object CitiesAndStatesData {

    val states: List<IndianState> = listOf(
        IndianState("MH", LocalizedText("Maharashtra", "महाराष्ट्र", "महाराष्ट्र", "મહારાષ્ટ્ર")),
        IndianState("GJ", LocalizedText("Gujarat", "गुजरात", "गुजरात", "ગુજરાત")),
        IndianState("DL", LocalizedText("Delhi (NCT)", "दिल्ली", "दिल्ली", "દિલ્હી")),
        IndianState("KA", LocalizedText("Karnataka", "कर्नाटक", "कर्नाटक", "કર્ણાટક")),
        IndianState("UP", LocalizedText("Uttar Pradesh", "उत्तर प्रदेश", "उत्तर प्रदेश", "ઉત્તર પ્રદેશ")),
        IndianState("MP", LocalizedText("Madhya Pradesh", "मध्य प्रदेश", "मध्य प्रदेश", "મધ્ય પ્રદેશ")),
        IndianState("RJ", LocalizedText("Rajasthan", "राजस्थान", "राजस्थान", "રાજસ્થાન")),
        IndianState("WB", LocalizedText("West Bengal", "पश्चिम बंगाल", "पश्चिम बंगाल", "પશ્ચિમ બંગાળ")),
        IndianState("TN", LocalizedText("Tamil Nadu", "तामिळनाडू", "तमिलनाडु", "તમિલનાડુ")),
        IndianState("TG", LocalizedText("Telangana", "तेलंगणा", "तेलंगाना", "તેલંગાણા"))
    )

    val cities: List<IndianCity> = listOf(
        IndianCity("pune", LocalizedText("Pune", "पुणे", "पुणे", "પુણે"), "MH", states[0].name, 18.5204, 73.8567),
        IndianCity("mumbai", LocalizedText("Mumbai", "मुंबई", "मुंबई", "મુંબઈ"), "MH", states[0].name, 19.0760, 72.8777),
        IndianCity("nagpur", LocalizedText("Nagpur", "नागपूर", "नागपुर", "નાગપુર"), "MH", states[0].name, 21.1458, 79.0882),
        IndianCity("nashik", LocalizedText("Nashik", "नाशिक", "नासिक", "નાસિક"), "MH", states[0].name, 19.9975, 73.7898),
        IndianCity("kolhapur", LocalizedText("Kolhapur", "कोल्हापूर", "कोल्हापुर", "કોલ્હાપુર"), "MH", states[0].name, 16.7050, 74.2433),
        IndianCity("sambhajinagar", LocalizedText("Chhatrapati Sambhajinagar", "छत्रपती संभाजीनगर", "छत्रपति संभाजीनगर", "છત્રપતિ સંભાજીનગર"), "MH", states[0].name, 19.8762, 75.3433),
        IndianCity("solapur", LocalizedText("Solapur", "सोलापूर", "सोलापुर", "સોલાપુર"), "MH", states[0].name, 17.6599, 75.9064),
        IndianCity("satara", LocalizedText("Satara", "सातारा", "सातारा", "સાતારા"), "MH", states[0].name, 17.6805, 74.0183),
        IndianCity("ahmedabad", LocalizedText("Ahmedabad", "अहमदाबाद", "अहमदाबाद", "અમદાવાદ"), "GJ", states[1].name, 23.0225, 72.5714),
        IndianCity("surat", LocalizedText("Surat", "सुरत", "सूरत", "સુરત"), "GJ", states[1].name, 21.1702, 72.8311),
        IndianCity("vadodara", LocalizedText("Vadodara", "वडोदरा", "वडोदरा", "વડોદરા"), "GJ", states[1].name, 22.3072, 73.1812),
        IndianCity("new_delhi", LocalizedText("New Delhi", "नवी दिल्ली", "नई दिल्ली", "નવી દિલ્હી"), "DL", states[2].name, 28.6139, 77.2090),
        IndianCity("varanasi", LocalizedText("Varanasi", "वाराणसी", "वाराणसी", "વારાણસી"), "UP", states[4].name, 25.3176, 82.9739),
        IndianCity("ujjain", LocalizedText("Ujjain", "उज्जैन", "उज्जैन", "ઉજ્જૈન"), "MP", states[5].name, 23.1765, 75.7885),
        IndianCity("bengaluru", LocalizedText("Bengaluru", "बेंगळुरू", "बेंगलुरु", "બેંગલુરુ"), "KA", states[3].name, 12.9716, 77.5946),
        IndianCity("jaipur", LocalizedText("Jaipur", "जयपूर", "जयपुर", "જયપુર"), "RJ", states[6].name, 26.9124, 75.7873),
        IndianCity("kolkata", LocalizedText("Kolkata", "कोलकाता", "कोलकाता", "કોલકાતા"), "WB", states[7].name, 22.5726, 88.3639),
        IndianCity("chennai", LocalizedText("Chennai", "चेन्नई", "चेन्नई", "ચેન્નાઈ"), "TN", states[8].name, 13.0827, 80.2707),
        IndianCity("hyderabad", LocalizedText("Hyderabad", "हैदराबाद", "हैदराबाद", "હૈદરાબાદ"), "TG", states[9].name, 17.3850, 78.4867)
    )

    val defaultCity: IndianCity = cities.first()
    val defaultState: IndianState = states.first()

    fun cityById(id: String): IndianCity = cities.firstOrNull { it.id == id } ?: defaultCity

    fun stateByCode(code: String): IndianState = states.firstOrNull { it.code == code } ?: defaultState

    fun nearestCity(lat: Double, lon: Double): IndianCity {
        return cities.minByOrNull { city ->
            val dLat = Math.toRadians(city.latitude - lat)
            val dLon = Math.toRadians(city.longitude - lon)
            val a = sin(dLat / 2) * sin(dLat / 2) +
                cos(Math.toRadians(lat)) * cos(Math.toRadians(city.latitude)) *
                sin(dLon / 2) * sin(dLon / 2)
            2 * atan2(sqrt(a), sqrt(1 - a))
        } ?: defaultCity
    }
}
