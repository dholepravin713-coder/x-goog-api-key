package com.example.localization

import com.example.model.AppLanguage
import com.example.model.LocalizedText

object AppStrings {
    fun t(key: String, lang: AppLanguage): String {
        val entry = dictionary[key] ?: return key
        return entry.get(lang)
    }

    val weekdaysFull: List<LocalizedText> = listOf(
        LocalizedText("Sunday", "रविवार", "रविवार", "રવિવાર"),
        LocalizedText("Monday", "सोमवार", "सोमवार", "સોમવાર"),
        LocalizedText("Tuesday", "मंगळवार", "मंगलवार", "મંગળવાર"),
        LocalizedText("Wednesday", "बुधवार", "बुधवार", "બુધવાર"),
        LocalizedText("Thursday", "गुरुवार", "गुरुवार", "ગુરુવાર"),
        LocalizedText("Friday", "शुक्रवार", "शुक्रवार", "શુક્રવાર"),
        LocalizedText("Saturday", "शनिवार", "शनिवार", "શનિવાર")
    )

    val weekdaysShort: List<LocalizedText> = listOf(
        LocalizedText("Sun", "रवि", "रवि", "રવિ"),
        LocalizedText("Mon", "सोम", "सोम", "સોમ"),
        LocalizedText("Tue", "मंगळ", "मंगल", "મંગળ"),
        LocalizedText("Wed", "बुध", "बुध", "બુધ"),
        LocalizedText("Thu", "गुरु", "गुरु", "ગુરુ"),
        LocalizedText("Fri", "शुक्र", "शुक्र", "શુક્ર"),
        LocalizedText("Sat", "शनि", "शनि", "શનિ")
    )

    val gregorianMonths: List<LocalizedText> = listOf(
        LocalizedText("January", "जानेवारी", "जनवरी", "જાન્યુઆરી"),
        LocalizedText("February", "फेब्रुवारी", "फरवरी", "ફેબ્રુઆરી"),
        LocalizedText("March", "मार्च", "मार्च", "માર્ચ"),
        LocalizedText("April", "एप्रिल", "अप्रैल", "એપ્રિલ"),
        LocalizedText("May", "मे", "मई", "મે"),
        LocalizedText("June", "जून", "जून", "જૂન"),
        LocalizedText("July", "जुलै", "जुलाई", "જુલાઈ"),
        LocalizedText("August", "ऑगस्ट", "अगस्त", "ઑગસ્ટ"),
        LocalizedText("September", "सप्टेंबर", "सितंबर", "સપ્ટેમ્બર"),
        LocalizedText("October", "ऑक्टोबर", "अक्टूबर", "ઑક્ટોબર"),
        LocalizedText("November", "नोव्हेंबर", "नवंबर", "નવેમ્બર"),
        LocalizedText("December", "डिसेंबर", "दिसंबर", "ડિસેમ્બર")
    )

    val hinduMonths: List<LocalizedText> = listOf(
        LocalizedText("Chaitra", "चैत्र", "चैत्र", "ચૈત્ર"),
        LocalizedText("Vaishakha", "वैशाख", "वैशाख", "વૈશાખ"),
        LocalizedText("Jyeshtha", "ज्येष्ठ", "ज्येष्ठ", "જેઠ"),
        LocalizedText("Ashadha", "आषाढ", "आषाढ़", "અષાઢ"),
        LocalizedText("Shravana", "श्रावण", "श्रावण", "શ્રાવણ"),
        LocalizedText("Bhadrapada", "भाद्रपद", "भाद्रपद", "ભાદરવો"),
        LocalizedText("Ashwin", "अश्विन", "आश्विन", "આસો"),
        LocalizedText("Kartik", "कार्तिक", "कार्तिक", "કારતક"),
        LocalizedText("Margashirsha", "मार्गशीर्ष", "मार्गशीर्ष", "માગશર"),
        LocalizedText("Pausha", "पौष", "पौष", "પોષ"),
        LocalizedText("Magha", "माघ", "माघ", "મહા"),
        LocalizedText("Phalguna", "फाल्गुन", "फाल्गुन", "ફાગણ")
    )

    val pakshaNames: List<LocalizedText> = listOf(
        LocalizedText("Shukla Paksha", "शुक्ल पक्ष", "शुक्ल पक्ष", "શુક્લ પક્ષ"),
        LocalizedText("Krishna Paksha", "कृष्ण पक्ष", "कृष्ण पक्ष", "કૃષ્ણ પક્ષ")
    )

    val tithiNames: List<LocalizedText> = listOf(
        LocalizedText("Pratipada", "प्रतिपदा", "प्रतिपदा", "પડવો"),
        LocalizedText("Dwitiya", "द्वितीया", "द्वितीया", "બીજ"),
        LocalizedText("Tritiya", "तृतीया", "तृतीया", "ત્રીજ"),
        LocalizedText("Chaturthi", "चतुर्थी", "चतुर्थी", "ચોથ"),
        LocalizedText("Panchami", "पंचमी", "पंचमी", "પાંચમ"),
        LocalizedText("Shashthi", "षष्ठी", "षष्ठी", "છઠ્ઠ"),
        LocalizedText("Saptami", "सप्तमी", "सप्तमी", "સાતમ"),
        LocalizedText("Ashtami", "अष्टमी", "अष्टमी", "આઠમ"),
        LocalizedText("Navami", "नवमी", "नवमी", "નોમ"),
        LocalizedText("Dashami", "दशमी", "दशमी", "દશમ"),
        LocalizedText("Ekadashi", "एकादशी", "एकादशी", "એકાદશી"),
        LocalizedText("Dwadashi", "द्वादशी", "द्वादशी", "બારસ"),
        LocalizedText("Trayodashi", "त्रयोदशी", "त्रयोदशी", "તેરસ"),
        LocalizedText("Chaturdashi", "चतुर्दशी", "चतुर्दशी", "ચૌદશ"),
        LocalizedText("Purnima", "पौर्णिमा", "पूर्णिमा", "પૂનમ"),
        LocalizedText("Amavasya", "अमावास्या", "अमावस्या", "અમાસ")
    )

    val nakshatraNames: List<LocalizedText> = listOf(
        LocalizedText("Ashwini", "अश्विनी", "अश्विनी", "અશ્વિની"),
        LocalizedText("Bharani", "भरणी", "भरणी", "ભરણી"),
        LocalizedText("Krittika", "कृत्तिका", "कृत्तिका", "કૃત્તિકા"),
        LocalizedText("Rohini", "रोहिणी", "रोहिणी", "રોહિણી"),
        LocalizedText("Mrigashirsha", "मृगशीर्ष", "मृगशीर्षा", "મૃગશીર્ષ"),
        LocalizedText("Ardra", "आर्द्रा", "आर्द्रा", "આર્દ્રા"),
        LocalizedText("Punarvasu", "पुनर्वसू", "पुनर्वसु", "પુનર્વસુ"),
        LocalizedText("Pushya", "पुष्य", "पुष्य", "પુષ્ય"),
        LocalizedText("Ashlesha", "आश्लेषा", "आश्लेषा", "આશ્લેષા"),
        LocalizedText("Magha", "मघा", "मघा", "મઘા"),
        LocalizedText("Purva Phalguni", "पूर्वा फाल्गुनी", "पूर्वा फाल्गुनी", "પૂર્વા ફાલ્ગુની"),
        LocalizedText("Uttara Phalguni", "उत्तरा फाल्गुनी", "उत्तरा फाल्गुनी", "ઉત્તરા ફાલ્ગુની"),
        LocalizedText("Hasta", "हस्त", "हस्त", "હસ્ત"),
        LocalizedText("Chitra", "चित्रा", "चित्रा", "ચિત્રા"),
        LocalizedText("Swati", "स्वाती", "स्वाती", "સ્વાતિ"),
        LocalizedText("Vishakha", "विशाखा", "विशाखा", "વિશાખા"),
        LocalizedText("Anuradha", "अनुराधा", "अनुराधा", "અનુરાધા"),
        LocalizedText("Jyeshtha", "ज्येष्ठा", "ज्येष्ठा", "જ્યેષ્ઠા"),
        LocalizedText("Mula", "मूळ", "मूल", "મૂળ"),
        LocalizedText("Purva Ashadha", "पूर्वाषाढा", "पूर्वाषाढ़ा", "પૂર્વાષાઢા"),
        LocalizedText("Uttara Ashadha", "उत्तराषाढा", "उत्तराषाढ़ा", "ઉત્તરાષાઢા"),
        LocalizedText("Shravana", "श्रवण", "श्रवण", "શ્રવણ"),
        LocalizedText("Dhanishta", "धनिष्ठा", "धनिष्ठा", "ધનિષ્ઠા"),
        LocalizedText("Shatabhisha", "शततारका", "शतभिषा", "શતભિષા"),
        LocalizedText("Purva Bhadrapada", "पूर्वा भाद्रपदा", "पूर्वभाद्रपदा", "પૂર્વા ભાદ્રપદા"),
        LocalizedText("Uttara Bhadrapada", "उत्तरा भाद्रपदा", "उत्तरभाद्रपदा", "ઉત્તરા ભાદ્રપદા"),
        LocalizedText("Revati", "रेवती", "रेवती", "રેવતી")
    )

    val yogaNames: List<LocalizedText> = listOf(
        LocalizedText("Vishkambha", "विष्कंभ", "विष्कम्भ", "વિષ્કંભ"),
        LocalizedText("Priti", "प्रीती", "प्रीति", "પ્રીતિ"),
        LocalizedText("Ayushman", "आयुष्मान", "आयुष्मान", "આયુષ્માન"),
        LocalizedText("Saubhagya", "सौभाग्य", "सौभाग्य", "સૌભાગ્ય"),
        LocalizedText("Shobhana", "शोभन", "शोभन", "શોભન"),
        LocalizedText("Atiganda", "अतिगंड", "अतिगण्ड", "અતિગંડ"),
        LocalizedText("Sukarma", "सुकर्मा", "सुकर्मा", "સુકર્મા"),
        LocalizedText("Dhriti", "धृती", "धृति", "ધૃતિ"),
        LocalizedText("Shula", "शूल", "शूल", "શૂલ"),
        LocalizedText("Ganda", "गंड", "गण्ड", "ગંડ"),
        LocalizedText("Vriddhi", "वृद्धी", "वृद्धि", "વૃદ્ધિ"),
        LocalizedText("Dhruva", "ध्रुव", "ध्रुव", "ધ્રુવ"),
        LocalizedText("Vyaghata", "व्याघात", "व्याघात", "વ્યાઘાત"),
        LocalizedText("Harshana", "हर्षण", "हर्षण", "હર્ષણ"),
        LocalizedText("Vajra", "वज्र", "वज्र", "વજ્ર"),
        LocalizedText("Siddhi", "सिद्धी", "सिद्धि", "સિદ્ધિ"),
        LocalizedText("Vyatipata", "व्यतिपात", "व्यतीपात", "વ્યતિપાત"),
        LocalizedText("Variyana", "वरीयान", "वरीयान", "વરીયાન"),
        LocalizedText("Parigha", "परिघ", "परिघ", "પરિઘ"),
        LocalizedText("Shiva", "शिव", "शिव", "શિવ"),
        LocalizedText("Siddha", "सिद्ध", "सिद्ध", "સિદ્ધ"),
        LocalizedText("Sadhya", "साध्य", "साध्य", "સાધ્ય"),
        LocalizedText("Shubha", "शुभ", "शुभ", "શુભ"),
        LocalizedText("Shukla", "शुक्ल", "शुक्ल", "શુક્લ"),
        LocalizedText("Brahma", "ब्रह्म", "ब्रह्म", "બ્રહ્મ"),
        LocalizedText("Indra", "इंद्र", "इन्द्र", "ઇન્દ્ર"),
        LocalizedText("Vaidhriti", "वैधृती", "वैधृति", "વૈધૃતિ")
    )

    val karanaNames: List<LocalizedText> = listOf(
        LocalizedText("Bava", "बव", "बव", "બવ"),
        LocalizedText("Balava", "बालव", "बालव", "બાલવ"),
        LocalizedText("Kaulava", "कौलव", "कौलव", "કૌલવ"),
        LocalizedText("Taitila", "तैतिल", "तैतिल", "તૈતિલ"),
        LocalizedText("Garaja", "गरज", "गरज", "ગરજ"),
        LocalizedText("Vanija", "वणिज", "वणिज", "વણિજ"),
        LocalizedText("Vishti (Bhadra)", "विष्टी (भद्रा)", "विष्टि (भद्रा)", "વિષ્ટિ (ભદ્રા)"),
        LocalizedText("Shakuni", "शकुनी", "शकुनि", "શકુનિ"),
        LocalizedText("Chatushpada", "चतुष्पाद", "चतुष्पाद", "ચતુષ્પાદ"),
        LocalizedText("Naga", "नाग", "नाग", "નાગ"),
        LocalizedText("Kimstughna", "किंस्तुघ्न", "किंस्तुघ्न", "કિંસ્તુઘ્ન")
    )

    val rashiNames: List<LocalizedText> = listOf(
        LocalizedText("Mesha (Aries)", "मेष", "मेष", "મેષ"),
        LocalizedText("Vrishabha (Taurus)", "वृषभ", "वृषभ", "વૃષભ"),
        LocalizedText("Mithuna (Gemini)", "मिथुन", "मिथुन", "મિથુન"),
        LocalizedText("Karka (Cancer)", "कर्क", "कर्क", "કર્ક"),
        LocalizedText("Simha (Leo)", "सिंह", "सिंह", "સિંહ"),
        LocalizedText("Kanya (Virgo)", "कन्या", "कन्या", "કન્યા"),
        LocalizedText("Tula (Libra)", "तुला", "तुला", "તુલા"),
        LocalizedText("Vrishchika (Scorpio)", "वृश्चिक", "वृश्चिक", "વૃશ્ચિક"),
        LocalizedText("Dhanu (Sagittarius)", "धनु", "धनु", "ધન"),
        LocalizedText("Makara (Capricorn)", "मकर", "मकर", "મકર"),
        LocalizedText("Kumbha (Aquarius)", "कुंभ", "कुंभ", "કુંભ"),
        LocalizedText("Meena (Pisces)", "मीन", "मीन", "મીન")
    )

    private val dictionary: Map<String, LocalizedText> = mapOf(
        "brand_title" to LocalizedText("KAALYOGI", "कालयोगी", "कालयोगी", "કાલયોગી"),
        "brand_subtitle" to LocalizedText(
            "Companion of our tradition, every single day",
            "आपल्या परंपरेचा, प्रत्येक दिवसाचा साथी",
            "हमारी परंपरा का, हर दिन का साथी",
            "આપણી પરંપરાનો, દરેક દિવસનો સાથી"
        ),
        "brand_footer_motto" to LocalizedText(
            "Tradition, Panchang & Knowledge – In One Digital Calendar.",
            "परंपरा, पंचांग आणि ज्ञान – एका डिजिटल कॅलेंडरमध्ये.",
            "परंपरा, पंचांग और ज्ञान – एक डिजिटल कैलेंडर में।",
            "પરંપરા, પંચાંગ અને જ્ઞાન – એક ડિજિટલ કેલેન્ડરમાં."
        ),
        "choose_language" to LocalizedText("Choose Your Language", "तुमची भाषा निवडा", "अपनी भाषा चुनें", "તમારી ભાષા પસંદ કરો"),
        "continue_btn" to LocalizedText("Continue to Calendar", "कॅलेंडर सुरू करा", "कैलेंडर शुरू करें", "કેલેન્ડર શરૂ કરો"),
        "tab_home" to LocalizedText("Home", "मुख्यपृष्ठ", "होम", "હોમ"),
        "tab_calendar" to LocalizedText("Calendar", "कॅलेंडर", "कैलेंडर", "કેલેન્ડર"),
        "tab_panchang" to LocalizedText("Panchang", "पंचांग", "पंचांग", "પંચાંગ"),
        "tab_special" to LocalizedText("Special Days", "दिनविशेष", "दिनविशेष", "દિનવિશેષ"),
        "tab_more" to LocalizedText("More", "अधिक", "अधिक", "વધુ"),
        "today_panchang" to LocalizedText("Today's Panchang", "आजचे पंचांग", "आज का पंचांग", "આજનું પંચાંગ"),
        "saka_samvat" to LocalizedText("Saka", "शके", "शक संवत", "શક સંવત"),
        "vikram_samvat" to LocalizedText("Vikram Samvat", "विक्रम संवत", "विक्रम संवत", "વિક્રમ સંવત"),
        "tithi" to LocalizedText("Tithi", "तिथी", "तिथि", "તિથિ"),
        "nakshatra" to LocalizedText("Nakshatra", "नक्षत्र", "नक्षत्र", "નક્ષત્ર"),
        "yoga" to LocalizedText("Yoga", "योग", "योग", "યોગ"),
        "karana" to LocalizedText("Karana", "करण", "करण", "કરણ"),
        "vaar" to LocalizedText("Day (Vaar)", "वार", "वार", "વાર"),
        "paksha" to LocalizedText("Paksha", "पक्ष", "पक्ष", "પક્ષ"),
        "hindu_month" to LocalizedText("Hindu Month", "हिंदू महिना", "हिंदू माह", "હિન્દુ મહિનો"),
        "sunrise" to LocalizedText("Sunrise", "सूर्योदय", "सूर्योदय", "સૂર્યોદય"),
        "sunset" to LocalizedText("Sunset", "सूर्यास्त", "सूर्यास्त", "સૂર્યાસ્ત"),
        "moonrise" to LocalizedText("Moonrise", "चंद्रोदय", "चंद्रोदय", "ચંદ્રોદય"),
        "moonset" to LocalizedText("Moonset", "चंद्रास्त", "चंद्रास्त", "ચંદ્રાસ્ત"),
        "moon_rashi" to LocalizedText("Moon Rashi", "चंद्र राशी", "चंद्र राशि", "ચંદ્ર રાશિ"),
        "rahu_kaal" to LocalizedText("Rahu Kaal", "राहू काळ", "राहु काल", "રાહુ કાળ"),
        "yamaganda" to LocalizedText("Yamaganda", "यमगंड", "यमगंड", "યમગંડ"),
        "gulika_kaal" to LocalizedText("Gulika Kaal", "गुलिक काळ", "गुलिक काल", "ગુલિક કાળ"),
        "abhijit_muhurat" to LocalizedText("Abhijit Muhurat", "अभिजित मुहूर्त", "अभिजित मुहूर्त", "અભિજિત મુહૂર્ત"),
        "brahma_muhurat" to LocalizedText("Brahma Muhurat", "ब्रह्म मुहूर्त", "ब्रह्म मुहूर्त", "બ્રહ્મ મુહૂર્ત"),
        "dur_muhurat" to LocalizedText("Dur Muhurat", "दुर्मुहूर्त", "दुर्मुहूर्त", "દુર્મુહૂર્ત"),
        "amrit_kaal" to LocalizedText("Amrit Kaal", "अमृत काळ", "अमृत काल", "અમૃત કાળ"),
        "choghadiya" to LocalizedText("Choghadiya", "चौघडिया", "चौघड़िया", "ચોઘડિયા"),
        "day_choghadiya" to LocalizedText("Day Choghadiya", "दिवस चौघडिया", "दिन का चौघड़िया", "દિવસના ચોઘડિયા"),
        "night_choghadiya" to LocalizedText("Night Choghadiya", "रात्र चौघडिया", "रात्रि का चौघड़िया", "રાત્રિના ચોઘડિયા"),
        "panchak" to LocalizedText("Panchak", "पंचक", "पंचक", "પંચક"),
        "bhadra" to LocalizedText("Bhadra (Vishti)", "भद्रा (विष्टी)", "भद्रा (विष्टि)", "ભદ્રા (વિષ્ટિ)"),
        "active" to LocalizedText("Active", "सुरू आहे", "प्रभावी", "ચાલુ છે"),
        "inactive" to LocalizedText("Not Active", "नाही", "नहीं", "નથી"),
        "todays_occasion" to LocalizedText("Today's Special", "आजचे विशेष", "आज का विशेष", "આજનું વિશેષ"),
        "upcoming_festival" to LocalizedText("Next Upcoming Festival", "पुढील प्रमुख सण", "आगामी प्रमुख पर्व", "આગામી મુખ્ય તહેવાર"),
        "daily_quote" to LocalizedText("Daily Inspiration", "आजचा सुविचार", "आज का सुविचार", "આજનો સુવિચાર"),
        "short_menu" to LocalizedText("Short Menu", "संक्षिप्त मेनू", "संक्षिप्त मेनू", "સંક્ષિપ્ત મેનુ"),
        "select_year" to LocalizedText("Select Year", "वर्ष निवडा", "वर्ष चुनें", "વર્ષ પસંદ કરો"),
        "select_month" to LocalizedText("Select Month", "महिना निवडा", "महीना चुनें", "મહિનો પસંદ કરો"),
        "select_city" to LocalizedText("Select City", "शहर निवडा", "शहर चुनें", "શહેર પસંદ કરો"),
        "select_state" to LocalizedText("Select State", "राज्य निवडा", "राज्य चुनें", "રાજ્ય પસંદ કરો"),
        "today_btn" to LocalizedText("Today", "आज", "आज", "આજે"),
        "view_traditional" to LocalizedText("Traditional", "पारंपारिक", "पारंपरिक", "પરંપરાગત"),
        "view_modern" to LocalizedText("Modern", "आधुनिक", "आधुनिक", "આધુનિક"),
        "view_compact" to LocalizedText("Compact", "संक्षिप्त", "कॉम्पैक्ट", "સંક્ષિપ્ત"),
        "swipe_hint" to LocalizedText("Swipe left/right to turn calendar page", "पृष्ठ बदलण्यासाठी डावीकडे/उजवीकडे स्वाइप करा", "महीना बदलने के लिए बाएं/दाएं स्वाइप करें", "મહિનો બદલવા ડાબે/જમણે સ્વાઇપ કરો"),
        "festivals" to LocalizedText("Festivals", "सण व उत्सव", "त्योहार एवं पर्व", "તહેવારો અને ઉત્સવો"),
        "ekadashi_vrat" to LocalizedText("Ekadashi & Vrat", "एकादशी व व्रतवैकल्ये", "एकादशी एवं व्रत", "એકાદશી અને વ્રત"),
        "eclipses" to LocalizedText("Eclipses", "ग्रहणे", "ग्रहण", "ગ્રહણ"),
        "rashi_bhavishya" to LocalizedText("Rashi Bhavishya", "राशिभविष्य", "राशिफल", "રાશિભવિષ્ય"),
        "marriage_muhurat" to LocalizedText("Marriage Muhurat", "विवाह मुहूर्त", "विवाह मुहूर्त", "લગ્ન મુહૂર્ત"),
        "previous_pages" to LocalizedText("Previous Pages", "मागील पाने", "पिछले पन्ने", "પાછલા પાના"),
        "govt_holidays" to LocalizedText("Government Holidays", "शासकीय सुट्ट्या", "सरकारी अवकाश", "સરકારી રજાઓ"),
        "competitive_exams" to LocalizedText("Competitive Exam Special", "स्पर्धा परीक्षा दिनविशेष", "प्रतियोगी परीक्षा दिनविशेष", "સ્પર્ધાત્મક પરીક્ષા દિનવિશેષ"),
        "reminders" to LocalizedText("Reminders & Alerts", "स्मरणपत्रे व सूचना", "रिमाइंडर और अलर्ट", "રિમાઇન્ડર અને એલર્ટ"),
        "search" to LocalizedText("Search", "शोध", "खोजें", "શોધો"),
        "settings" to LocalizedText("Settings", "सेटिंग्ज", "सेटिंग्स", "સેટિંગ્સ"),
        "admin_dashboard" to LocalizedText("Admin Dashboard", "प्रशासन डॅशबोर्ड", "एडमिन डैशबोर्ड", "એડમિન ડેશબોર્ડ"),
        "about_us" to LocalizedText("About Us", "आमच्याबद्दल", "हमारे बारे में", "અમારા વિશે"),
        "privacy_policy" to LocalizedText("Privacy Policy", "गोपनीयता धोरण", "गोपनीयता नीति", "ગોપનીયતા નીતિ"),
        "contact_us" to LocalizedText("Contact & Feedback", "संपर्क व अभिप्राय", "संपर्क एवं सुझाव", "સંપર્ક અને પ્રતિભાવ"),
        "daily_quiz" to LocalizedText("Daily Exam Quiz", "दैनिक परीक्षा प्रश्नमंजुषा", "दैनिक परीक्षा क्विज़", "દૈનિક પરીક્ષા ક્વિઝ"),
        "revision_deck" to LocalizedText("Important Dates Revision", "महत्त्वाच्या तारखा उजळणी", "महत्वपूर्ण तिथियाँ रिवीजन", "મહત્વપૂર્ણ તારીખો પુનરાવર્તન"),
        "data_unavailable" to LocalizedText("Information unavailable", "माहिती उपलब्ध नाही", "जानकारी उपलब्ध नहीं", "માહિતી ઉપલબ્ધ નથી"),
        "sponsored_label" to LocalizedText("Sponsored", "जाहिरात", "विज्ञापन", "જાહેરાત"),
        "horoscope_disclaimer" to LocalizedText(
            "Traditional cultural guidance only — not scientifically verified predictions.",
            "टीप: हे राशिभविष्य पारंपरिक व सामान्य मार्गदर्शनासाठी आहे; यास वैज्ञानिक पुष्टी नाही.",
            "नोट: यह राशिफल पारंपरिक व सामान्य मार्गदर्शन हेतु है; यह वैज्ञानिक भविष्यवाणी नहीं है।",
            "નોંધ: આ રાશિભવિષ્ય પરંપરાગત અને સામાન્ય માર્ગદર્શન માટે છે; વૈજ્ઞાનિક ભવિષ્યવાણી નથી."
        ),
        "muhurat_disclaimer" to LocalizedText(
            "Verify exact Lagna, Tara Bala & Chandra Bala with a local Panchang scholar before finalizing.",
            "टीप: विवाहापूर्वी स्थानिक पंचांग व वधू-वरांचे ताराबळ-चंद्रबळ तपासूनच मुहूर्त निश्चित करावा.",
            "नोट: विवाह से पूर्व स्थानीय पंचांग व वर-वधू का ताराबल-चंद्रबल अवश्य जांचें।",
            "નોંધ: લગ્ન પહેલાં સ્થાનિક પંચાંગ અને વર-કન્યાનું તારાબળ-ચંદ્રબળ અવશ્ય તપાસો."
        ),
        "eclipse_india_visible" to LocalizedText("Visible in India", "भारतात दृश्यमान", "भारत में दृश्यमान", "ભારતમાં દૃશ્યમાન"),
        "eclipse_india_not_visible" to LocalizedText("Not Visible in India", "भारतात अदृश्य", "भारत में अदृश्य", "ભારતમાં અદૃશ્ય"),
        "sutak_applicable" to LocalizedText("Sutak Applicable", "वेध / सुतक लागू", "सूतक मान्य", "સૂતક લાગુ"),
        "sutak_not_applicable" to LocalizedText("Sutak Not Applicable in India", "भारतात सुतक लागू नाही", "भारत में सूतक मान्य नहीं", "ભારતમાં સૂતક લાગુ નથી"),
        "sign_in_google" to LocalizedText("Sign in with Google", "Google द्वारे साइन इन करा", "Google से साइन इन करें", "Google થી સાઇન ઇન કરો"),
        "sign_out" to LocalizedText("Sign Out", "साइन आउट", "साइन आउट", "સાઇન આઉટ"),
        "cloud_sync_prompt" to LocalizedText(
            "Sign in with Google to sync personal reminders across devices, submit feedback, or access Admin tools.",
            "वैयक्तिक स्मरणपत्रे सेव्ह करण्यासाठी, अभिप्राय पाठवण्यासाठी किंवा प्रशासन साधनांसाठी Google द्वारे साइन इन करा.",
            "व्यक्तिगत रिमाइंडर सिंक करने, सुझाव भेजने या एडमिन टूल्स के लिए Google से साइन इन करें।",
            "વ્યક્તિગત રિમાઇન્ડર સિંક કરવા, પ્રતિભાવ મોકલવા અથવા એડમિન ટૂલ્સ માટે Google થી સાઇન ઇન કરો."
        ),
        "add_reminder" to LocalizedText("Add Reminder", "स्मरणपत्र जोडा", "रिमाइंडर जोड़ें", "રિમાઇન્ડર ઉમેरो"),
        "reduced_motion" to LocalizedText("Reduced Motion", "कमी ॲनिमेशन (सुलभता)", "कम एनीमेशन (सुगम्यता)", "ઓછું એનિમેશન"),
        "dark_theme" to LocalizedText("Dark Theme", "गडद थीम (डार्क मोड)", "डार्क थीम", "ડાર્ક થીમ"),
        "enable_notifications" to LocalizedText("Enable Local Alerts", "सूचना सक्षम करा", "सूचनाएं सक्षम करें", "સૂચનાઓ ચાલુ કરો"),
        "detect_city" to LocalizedText("Detect Nearest City", "जवळचे शहर शोधा", "नजदीकी शहर खोजें", "નજીકનું શહેર શોધો"),
        "source_label" to LocalizedText("Source", "स्रोत", "स्रोत", "સ્ત્રોત"),
        "calculation_method" to LocalizedText("Method", "गणना पद्धत", "गणना विधि", "ગણતરી પદ્ધતિ"),
        "all" to LocalizedText("All", "सर्व", "सभी", "બધા"),
        "daily" to LocalizedText("Daily", "दैनिक", "दैनिक", "દૈનિક"),
        "weekly" to LocalizedText("Weekly", "साप्ताहिक", "साप्ताहिक", "સાપ્તાહિક"),
        "monthly" to LocalizedText("Monthly", "मासिक", "मासिक", "માસિક"),
        "save" to LocalizedText("Save", "जतन करा", "सहेजें", "સાચવો"),
        "cancel" to LocalizedText("Cancel", "रद्द करा", "रद्द करें", "રદ કરો"),
        "delete" to LocalizedText("Delete", "हटवा", "हटाएं", "કાઢી નાખો"),
        "close" to LocalizedText("Close", "बंद करा", "बंद करें", "બંધ કરો")
    )
}
