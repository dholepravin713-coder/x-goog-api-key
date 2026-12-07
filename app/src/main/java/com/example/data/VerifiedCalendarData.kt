package com.example.data

import com.example.model.EclipseEvent
import com.example.model.EclipseKind
import com.example.model.FestivalCategory
import com.example.model.FestivalEvent
import com.example.model.GovernmentHoliday
import com.example.model.HolidayCategory
import com.example.model.LocalizedText
import com.example.model.MarriageMuhuratEvent
import com.example.model.PanchangDay
import com.example.model.VratEvent
import com.example.model.VratType
import com.example.panchang.VedicAstronomyEngine
import java.util.Calendar
import java.util.Locale

/**
 * Curated, source-verified 2025-2027 Indian Festivals, NASA Eclipses, Official Government Holidays,
 * Marriage Muhurats, and dynamically astronomical-backed Ekadashi & Vrat records.
 */
object VerifiedCalendarData {

    val festivals: List<FestivalEvent> = listOf(
        // 2026 Major Festivals (verified against Rashtriya Panchang / Drik Panchang)
        FestivalEvent(
            id = "makar_sankranti_2026",
            dateIso = "2026-01-14",
            name = LocalizedText("Makar Sankranti", "मकर संक्रांत", "मकर संक्रांति", "મકર સંક્રાંતિ / ઉત્તરાયણ"),
            shortSummary = LocalizedText("Solar transit into Makara Rashi celebrating harvest and warmth.", "सूर्याचे मकर राशीत संक्रमण; तीळगूळ आणि स्नेहाचा सण.", "सूर्य का मकर राशि में प्रवेश; तिल-गुड़ और फसल का पर्व।", "સૂર્યનો મકર રાશિમાં પ્રવેશ; ઉત્તરાયણ અને તલ-ગોળનો તહેવાર."),
            significance = LocalizedText("Marks the northward astronomical journey (Uttarayan) of the Sun and auspicious Punya Kaal charity.", "सूर्याच्या उत्तरायणाची सुरुवात, पुण्यकाळात दानधर्म आणि 'तीळगूळ घ्या गोड गोड बोला' ही मराठी परंपरा.", "उत्तरायण का प्रारंभ, स्नान-दान व खिचड़ी पर्व का विशेष महत्व।", "ઉત્તરાયણનો આરંભ, દાન-પુણ્ય અને પતંગોત્સવની પરંપરા."),
            associatedTithi = LocalizedText("Pausha Krishna Ekadashi", "पौष कृष्ण एकादशी", "माघ कृष्ण एकादशी", "પોષ વદ એકાદશી"),
            pujaMuhurat = LocalizedText("Punya Kaal: 03:13 PM – 05:45 PM IST", "पुण्यकाळ: दु. ०३:१३ – सायं. ०५:४५", "पुण्यकाल: दोपहर 03:13 – 05:45", "પુણ્યકાળ: બપોરે 03:13 – 05:45"),
            regionalVariation = LocalizedText("Celebrated as Uttarayan in Gujarat, Pongal in Tamil Nadu, Magh Bihu in Assam.", "गुजरातमध्ये उत्तरायण, तामिळनाडूमध्ये पोंगल व आसाममध्ये माघ बिहू म्हणून साजरा.", "गुजरात में उत्तरायण, तमिलनाडु में पोंगल और पंजाब में लोहड़ी-माघी।", "મહારાષ્ટ્રમાં સંક્રાંત અને દક્ષિણ ભારતમાં પોંગલ તરીકે ઉજવાય છે."),
            category = FestivalCategory.MAJOR_HINDU,
            sourceRef = "Rashtriya Panchang / Drik Panchang"
        ),
        FestivalEvent(
            id = "vasant_panchami_2026",
            dateIso = "2026-01-23",
            name = LocalizedText("Vasant Panchami", "वसंत पंचमी", "वसंत पंचमी", "વસંત પંચમી"),
            shortSummary = LocalizedText("Worship of Goddess Saraswati and arrival of spring.", "विद्येची देवता श्री सरस्वती पूजन आणि वसंत ऋतूचे आगमन.", "माँ सरस्वती की आराधना और वसंत ऋतु का शुभारंभ।", "માતા સરસ્વતીની આરાધના અને વસંત ઋતુનું આગમન."),
            significance = LocalizedText("Considered an Abujh Muhurat ideal for Vidyarambha (beginning education) and arts.", "विद्यारंभ, संगीत व कला साधनेसाठी अत्यंत शुभ मानलेला दिवस.", "विद्यारंभ, कला एवं ज्ञान अर्जन के लिए परम शुभ पर्व।", "વિદ્યારંભ અને કલા સાધના માટે શ્રેષ્ઠ શુભ દિવસ."),
            associatedTithi = LocalizedText("Magha Shukla Panchami", "माघ शुक्ल पंचमी", "माघ शुक्ल पंचमी", "મહા સુદ પાંચમ"),
            pujaMuhurat = LocalizedText("07:13 AM – 12:33 PM IST", "सकाळी ०७:१३ – दु. १२:३३", "प्रातः 07:13 – दोपहर 12:33", "સવારે 07:13 – બપોરે 12:33"),
            regionalVariation = LocalizedText("Observed as Saraswati Puja across Bengal, Bihar, and Maharashtra.", "बंगाल, बिहार आणि महाराष्ट्रात सरस्वती पूजन केले जाते.", "उत्तर व पूर्व भारत में पीले वस्त्र धारण कर सरस्वती पूजा।", "સમગ્ર ભારતમાં પીળા વસ્ત્રો પહેરી સરસ્વતી પૂજન થાય છે."),
            category = FestivalCategory.MAJOR_HINDU,
            sourceRef = "Rashtriya Panchang"
        ),
        FestivalEvent(
            id = "maha_shivratri_2026",
            dateIso = "2026-02-15",
            name = LocalizedText("Maha Shivratri", "महाशिवरात्री", "महाशिवरात्रि", "મહાશિવરાત્રી"),
            shortSummary = LocalizedText("The Great Night of Lord Shiva marked by fasting and Nishita Puja.", "भगवान शंकराची उपासना, उपवास आणि जागरणाचा महापर्व.", "भगवान शिव की आराधना, उपवास एवं रात्रि जागरण का महापर्व।", "ભગવાન શિવની આરાધના, ઉપવાસ અને ચાર પ્રહર પૂજાનો મહાપર્વ."),
            significance = LocalizedText("Four Prahar night worship and Rudrabhishek on Magha Krishna Chaturdashi (Amanta).", "माघ कृष्ण चतुर्दशीस शिवलिंगास बेलपत्र अर्पण आणि निशीथ काल पूजन.", "फाल्गुन कृष्ण चतुर्दशी (पूर्णिमांत) को निशीथ काल में शिव अभिषेक।", "મહા વદ ચૌદશે ચાર પ્રહર શિવ પૂજન અને બિલ્વપત્ર અર્પણ."),
            associatedTithi = LocalizedText("Magha Krishna Chaturdashi (Amanta)", "माघ कृष्ण चतुर्दशी", "फाल्गुन कृष्ण चतुर्दशी", "મહા વદ ચૌદશ"),
            pujaMuhurat = LocalizedText("Nishita Kaal: 12:09 AM – 01:01 AM", "निशीथ काळ: रात्री १२:०९ – ०१:०१", "निशीथ काल: रात्रि 12:09 – 01:01", "નિશીથ કાળ: રાત્રે 12:09 – 01:01"),
            regionalVariation = LocalizedText("Amanta calendars place it in Magha; Purnimanta calendars place it in Phalguna.", "अमान्त पंचांगात माघ तर पूर्णिमान्त पंचांगात फाल्गुन महिन्यात येते.", "उत्तर भारत में फाल्गुन एवं महाराष्ट्र-गुजरात में माघ माह में।", "અમાંત પંચાંગ મુજબ મહા મહિનામાં આવે છે."),
            category = FestivalCategory.MAJOR_HINDU,
            sourceRef = "Rashtriya Panchang"
        ),
        FestivalEvent(
            id = "shivaji_jayanti_2026",
            dateIso = "2026-02-19",
            name = LocalizedText("Chhatrapati Shivaji Maharaj Jayanti", "छत्रपती शिवाजी महाराज जयंती", "छत्रपति शिवाजी महाराज जयंती", "છત્રપતિ શિવાજી મહારાજ જયંતિ"),
            shortSummary = LocalizedText("Birth anniversary of the founder of Hindavi Swarajya (19 Feb 1630).", "हिंदवी स्वराज्याचे संस्थापक छत्रपती शिवाजी महाराज यांची जयंती (१९ फेब्रुवारी १६३०).", "हिंदवी स्वराज्य के संस्थापक छत्रपति शिवाजी महाराज की जयंती।", "હિંદવી સ્વરાજ્યના સ્થાપક છત્રપતિ શિવાજી મહારાજની જયંતિ."),
            significance = LocalizedText("Official Maharashtra State Government holiday celebrating courage, administration, and justice.", "महाराष्ट्र शासनाची अधिकृत सार्वजनिक सुट्टी; स्वराज्य व सुशासनाचे प्रेरणापर्व.", "महाराष्ट्र राज्य का गौरवशाली दिवस; सुशासन व वीरता का प्रतीक।", "મહારાષ્ટ્ર રાજ્યની સત્તાવાર જાહેર રજા."),
            associatedTithi = LocalizedText("19 February (Gregorian Official Date)", "१९ फेब्रुवारी (शासकीय तारीख)", "19 फरवरी (आधिकारिक तिथि)", "19 ફેબ્રુઆરી (સત્તાવાર તારીખ)"),
            pujaMuhurat = null,
            regionalVariation = LocalizedText("Also commemorated by Hindu Tithi on Phalguna Krishna Tritiya.", "तिथीनुसार फाल्गुन कृष्ण तृतीयेला शिवजयंती साजरी केली जाते.", "तिथि अनुसार फाल्गुन कृष्ण तृतीया को भी मनाई जाती है।", "તિથિ મુજબ ફાગણ વદ ત્રીજે પણ ઉજવાય છે."),
            category = FestivalCategory.REGIONAL,
            sourceRef = "Maharashtra Government Gazette"
        ),
        FestivalEvent(
            id = "holi_2026",
            dateIso = "2026-03-03",
            name = LocalizedText("Holika Dahan (Holi)", "होळी (होलिका दहन)", "होलिका दहन (होली)", "હોળી (હોલિકા દહન)"),
            shortSummary = LocalizedText("Festival of bonfire symbolizing triumph of devotion and righteousness.", "असत्यावर सत्याच्या विजयाचे प्रतीक असलेला होलिका दहन सण.", "अधर्म पर धर्म की विजय का प्रतीक होलिका दहन।", "અધર્મ પર ધર્મના વિજયનું પ્રતીક હોલિકા દહન."),
            significance = LocalizedText("Observed on Phalguna Purnima evening after Bhadra concludes.", "फाल्गुन पौर्णिमेला प्रदोष काळात भद्रा समाप्त झाल्यावर होळी पेटवली जाते.", "फाल्गुन पूर्णिमा को प्रदोष काल में भद्रा रहित मुहूर्त में दहन।", "ફાગણ પૂનમે પ્રદોષ કાળમાં ભદ્રા રહિત મુહૂર્તમાં હોળી પ્રગટાવવામાં આવે છે."),
            associatedTithi = LocalizedText("Phalguna Purnima", "फाल्गुन पौर्णिमा", "फाल्गुन पूर्णिमा", "ફાગણ પૂનમ"),
            pujaMuhurat = LocalizedText("Pradosh Kaal after Bhadra (check local timings)", "प्रदोष काळ, भद्रानंतर (स्थानिक वेळेनुसार)", "प्रदोष काल, भद्रा पश्चात", "પ્રદોષ કાળ, ભદ્રા પછી"),
            regionalVariation = LocalizedText("Dhulivandan (Rangwali Holi) follows on 4 March 2026; Rang Panchami on 8 March 2026.", "धूलिवंदन ४ मार्च व रंगपंचमी ८ मार्च २०२६ रोजी.", "धुलेंडी 4 मार्च एवं रंगपंचमी 8 मार्च 2026 को।", "ધૂળેટી 4 માર્ચ અને રંગપંચમી 8 માર્ચ 2026 ના રોજ."),
            category = FestivalCategory.MAJOR_HINDU,
            animationTheme = "HOLI",
            sourceRef = "Rashtriya Panchang"
        ),
        FestivalEvent(
            id = "rang_panchami_2026",
            dateIso = "2026-03-08",
            name = LocalizedText("Rang Panchami", "रंगपंचमी", "रंगपंचमी", "રંગપંચમી"),
            shortSummary = LocalizedText("Joyful festival of colors celebrated five days after Holi.", "होळीनंतर पाचव्या दिवशी साजरा होणारा रंगांचा सण.", "होली के पांच दिन बाद मनाया जाने वाला रंगों का उत्सव।", "હોળીના પાંચ દિવસ પછી ઉજવાતો રંગોનો તહેવાર."),
            significance = LocalizedText("Widely celebrated in Maharashtra and Madhya Pradesh (Indore Ger) on Phalguna Krishna Panchami.", "महाराष्ट्र आणि मध्य प्रदेशात विशेष उत्साहात साजरी केली जाते.", "महाराष्ट्र एवं मध्य प्रदेश में विशेष रूप से प्रसिद्ध।", "મહારાષ્ટ્ર અને મધ્યપ્રદેશમાં વિશેષ ઉજવણી."),
            associatedTithi = LocalizedText("Phalguna Krishna Panchami", "फाल्गुन कृष्ण पंचमी", "चैत्र कृष्ण पंचमी", "ફાગણ વદ પાંચમ"),
            pujaMuhurat = null,
            regionalVariation = null,
            category = FestivalCategory.MAJOR_HINDU,
            animationTheme = "HOLI",
            sourceRef = "Rashtriya Panchang"
        ),
        FestivalEvent(
            id = "gudi_padwa_2026",
            dateIso = "2026-03-19",
            name = LocalizedText("Gudi Padwa / Ugadi", "गुढीपाडवा (नववर्षारंभ)", "गुड़ी पड़वा / चैत्र नवरात्रि", "ગુડી પડવો / ચૈત્ર નવરાત્રી"),
            shortSummary = LocalizedText("Marathi & Hindu Lunar New Year (Saka 1948) and start of Chaitra Navratri.", "मराठी नववर्षारंभ (शके १९४८), गुढी उभारणी आणि साडेतीन मुहूर्तांपैकी एक.", "हिंदू नववर्ष (विक्रम संवत 2083) व चैत्र नवरात्रि घटस्थापना।", "હિન્દુ નવવર્ષ અને ચૈત્ર નવરાત્રી ઘટસ્થાપના."),
            significance = LocalizedText("One of the Sade-Teen Muhurats; raising the victory Gudi with silk cloth, neem leaves, and kalash.", "साडेतीन मुहूर्तांपैकी एक अत्यंत शुभ दिवस; कडुनिंब-गूळ प्राशन आणि गुढी पूजन.", "नवसंवत्सर प्रारंभ, कलश स्थापना व माँ शैलपुत्री पूजन।", "નવસંવત્સરનો પ્રારંભ અને કળશ સ્થાપના."),
            associatedTithi = LocalizedText("Chaitra Shukla Pratipada", "चैत्र शुक्ल प्रतिपदा", "चैत्र शुक्ल प्रतिपदा", "ચૈત્ર સુદ પડવો"),
            pujaMuhurat = LocalizedText("Morning Sunrise – 09:30 AM IST", "सकाळी सूर्योदयापासून ०९:३० पर्यंत", "प्रातः सूर्योदय से 09:30 तक", "સવારે સૂર્યોદયથી 09:30 સુધી"),
            regionalVariation = LocalizedText("Celebrated as Gudi Padwa in Maharashtra, Ugadi in Karnataka/Andhra/Telangana, Cheti Chand by Sindhis.", "कर्नाटक-आंध्रमध्ये उगादी तर महाराष्ट्रात गुढीपाडवा.", "महाराष्ट्र में गुड़ी पड़वा व दक्षिण भारत में उगादि।", "મહારાષ્ટ્રમાં ગુડી પડવો અને દક્ષિણમાં ઉગાદી."),
            category = FestivalCategory.MAJOR_HINDU,
            animationTheme = "NAVRATRI",
            sourceRef = "Rashtriya Panchang / Maharashtra Gazette"
        ),
        FestivalEvent(
            id = "ram_navami_2026",
            dateIso = "2026-03-26",
            name = LocalizedText("Shri Ram Navami", "श्रीराम नवमी", "श्री राम नवमी", "શ્રી રામ નવમી"),
            shortSummary = LocalizedText("Birth celebration of Maryada Purushottam Lord Shri Ram.", "प्रभू श्रीरामचंद्रांचा जन्मोत्सव (दुपारी १२ वाजता).", "मर्यादा पुरुषोत्तम प्रभु श्रीराम का पावन जन्मोत्सव।", "મર્યાદા પુરુષોત્તમ ભગવાન શ્રીરામનો જન્મોત્સવ."),
            significance = LocalizedText("Madhyahna Kaal birth celebration concluding Chaitra Navratri.", "चैत्र शुक्ल नवमीस मध्यान्ह काळी श्रीराम जन्म सोहळा आणि सुंठवडा प्रसाद.", "चैत्र शुक्ल नवमी को मध्याह्न काल में श्रीराम जन्मोत्सव।", "ચૈત્ર સુદ નોમના રોજ મધ્યાહ્ન કાળે રામ જન્મોત્સવ."),
            associatedTithi = LocalizedText("Chaitra Shukla Navami", "चैत्र शुक्ल नवमी", "चैत्र शुक्ल नवमी", "ચૈત્ર સુદ નોમ"),
            pujaMuhurat = LocalizedText("Madhyahna: 11:13 AM – 01:41 PM IST", "मध्यान्ह काळ: स. ११:१३ – दु. ०१:४१", "मध्याह्न काल: 11:13 – 01:41", "મધ્યાહ્ન કાળ: 11:13 – 01:41"),
            regionalVariation = null,
            category = FestivalCategory.MAJOR_HINDU,
            sourceRef = "Rashtriya Panchang"
        ),
        FestivalEvent(
            id = "hanuman_jayanti_2026",
            dateIso = "2026-04-02",
            name = LocalizedText("Hanuman Jayanti", "श्री हनुमान जयंती", "श्री हनुमान जयंती", "શ્રી હનુમાન જયંતિ"),
            shortSummary = LocalizedText("Birth anniversary of Lord Hanuman celebrated at sunrise.", "सूर्योदयाच्या वेळी साजरा होणारा श्री मारुतीरायाचा जन्मोत्सव.", "संकटमोचन श्री हनुमान जी का जन्मोत्सव।", "સંકટમોચન શ્રી હનુમાનજીનો જન્મોત્સવ."),
            significance = LocalizedText("Observed on Chaitra Purnima with Hanuman Chalisa, Sundarkand, and sunrise Maha-Aarti.", "चैत्र पौर्णिमेस सूर्योदयाला हनुमान जन्मोत्सव व मारुती स्तोत्र पठण.", "चैत्र पूर्णिमा को सुंदरकांड व हनुमान चालीसा पाठ।", "ચૈત્ર પૂનમે સુંદરકાંડ અને હનુમાન ચાલીસાના પાઠ."),
            associatedTithi = LocalizedText("Chaitra Purnima", "चैत्र पौर्णिमा", "चैत्र पूर्णिमा", "ચૈત્ર પૂનમ"),
            pujaMuhurat = LocalizedText("Sunrise: ~06:26 AM IST", "सूर्योदय काळ: सकाळी ०६:२६ सुमारास", "सूर्योदय काल: प्रातः 06:26", "સૂર્યોદય કાળ: સવારે 06:26"),
            regionalVariation = null,
            category = FestivalCategory.MAJOR_HINDU,
            sourceRef = "Rashtriya Panchang"
        ),
        FestivalEvent(
            id = "akshaya_tritiya_2026",
            dateIso = "2026-04-19",
            name = LocalizedText("Akshaya Tritiya", "अक्षय्य तृतीया", "अक्षय तृतीया", "અક્ષય તૃતીયા (અખાત્રીજ)"),
            shortSummary = LocalizedText("Imperishable auspicious day — one of the Sade-Teen Muhurats.", "साडेतीन मुहूर्तांपैकी एक अत्यंत शुभ दिवस व पितृतर्पण पर्व.", "अक्षय पुण्य देने वाला अबूझ मुहूर्त पर्व।", "અખૂટ પુણ્ય આપતો અખાત્રીજનો શુભ તહેવાર."),
            significance = LocalizedText("Auspicious for new ventures, charity, water pot (Kalash) donation, and Parashurama Jayanti.", "नवीन कार्याचा प्रारंभ, सुवर्ण खरेदी, दानधर्म आणि परशुराम जयंती.", "नवीन कार्य, दान-पुण्य व भगवान परशुराम जयंती।", "નવા કાર્ય, દાન-પુણ્ય અને પરશુરામ જયંતિ."),
            associatedTithi = LocalizedText("Vaishakha Shukla Tritiya", "वैशाख शुक्ल तृतीया", "वैशाख शुक्ल तृतीया", "વૈશાખ સુદ ત્રીજ"),
            pujaMuhurat = LocalizedText("05:51 AM – 12:19 PM IST", "सकाळी ०५:५१ – दु. १२:१९", "प्रातः 05:51 – दोपहर 12:19", "સવારે 05:51 – બપોરે 12:19"),
            regionalVariation = null,
            category = FestivalCategory.MAJOR_HINDU,
            sourceRef = "Rashtriya Panchang"
        ),
        FestivalEvent(
            id = "vat_purnima_2026",
            dateIso = "2026-06-29",
            name = LocalizedText("Vat Purnima", "वटपौर्णिमा", "वट पूर्णिमा", "વટ પૂર્ણિમા (વટસાવિત્રી)"),
            shortSummary = LocalizedText("Traditional worship of the sacred Banyan tree (Vat Vriksha).", "वटवृक्षाचे पूजन आणि सती सावित्रीच्या निष्ठेचे स्मरण करणारे व्रत.", "वट वृक्ष पूजन एवं अखंड सौभाग्य का पावन पर्व।", "વટવૃક્ષ પૂજન અને અખંડ સૌભાગ્યનું પવિત્ર વ્રત."),
            significance = LocalizedText("Observed on Jyeshtha Purnima across Maharashtra & Gujarat honoring Banyan conservation and family well-being.", "ज्येष्ठ पौर्णिमेला वटवृक्षाचे पूजन व पर्यावरण संवर्धनाचा संदेश.", "ज्येष्ठ पूर्णिमा को महाराष्ट्र व गुजरात में विशेष रूप से मनाया जाता है।", "જેઠ પૂનમના દિવસે મહારાષ્ટ્ર અને ગુજરાતમાં વિશેષ ઉજવણી."),
            associatedTithi = LocalizedText("Jyeshtha Purnima", "ज्येष्ठ पौर्णिमा", "ज्येष्ठ पूर्णिमा", "જેઠ પૂનમ"),
            pujaMuhurat = LocalizedText("Morning after Sunrise", "सकाळी सूर्योदयानंतर", "प्रातःकाल सूर्योदय के बाद", "સવારે સૂર્યોદય પછી"),
            regionalVariation = LocalizedText("North India observes Vat Savitri on Jyeshtha Amavasya; Maharashtra & Gujarat observe Vat Purnima.", "उत्तर भारतात अमावास्येला तर महाराष्ट्र-गुजरातमध्ये पौर्णिमेला.", "उत्तर भारत में अमावस्या तथा महाराष्ट्र-गुजरात में पूर्णिमा को।", "ઉત્તર ભારતમાં અમાસે અને ગુજરાત-મહારાષ્ટ્રમાં પૂનમે."),
            category = FestivalCategory.MAJOR_HINDU,
            sourceRef = "Rashtriya Panchang"
        ),
        FestivalEvent(
            id = "ashadhi_ekadashi_2026",
            dateIso = "2026-07-25",
            name = LocalizedText("Ashadhi / Devshayani Ekadashi", "आषाढी (देवशयनी) एकादशी", "देवशयनी एकादशी", "દેવશયની (અષાઢી) એકાદશી"),
            shortSummary = LocalizedText("Grand Pandharpur Wari culmination and start of Chaturmas.", "पंढरपूर आषाढी वारीचा महासोहळा आणि चातुर्मास प्रारंभ.", "चातुर्मास प्रारंभ एवं भगवान विष्णु के योगनिद्रा का पावन दिन।", "ચાતુર્માસનો પ્રારંભ અને ભગવાન વિષ્ણુનું પૂજન."),
            significance = LocalizedText("Most revered Varkari pilgrimage day in Maharashtra; marks the beginning of four-month Chaturmas.", "महाराष्ट्रातील लाखो वारकऱ्यांचा भक्तीसोहळा; श्री विठ्ठल-रखुमाई पूजन.", "आषाढ़ शुक्ल एकादशी से चार माह का चातुर्मास आरंभ होता है।", "અષાઢ સુદ એકાદશીથી ચાર માસના ચાતુર્માસનો આરંભ થાય છે."),
            associatedTithi = LocalizedText("Ashadha Shukla Ekadashi", "आषाढ शुक्ल एकादशी", "आषाढ़ शुक्ल एकादशी", "અષાઢ સુદ એકાદશી"),
            pujaMuhurat = LocalizedText("Parana: 26 July, 06:09 AM – 08:48 AM", "पारण: २६ जुलै, स. ०६:०९ – ०८:४८", "पारण: 26 जुलाई, प्रातः 06:09 – 08:48", "પારણા: 26 જુલાઈ, સવારે 06:09 – 08:48"),
            regionalVariation = null,
            category = FestivalCategory.MAJOR_HINDU,
            sourceRef = "Rashtriya Panchang"
        ),
        FestivalEvent(
            id = "guru_purnima_2026",
            dateIso = "2026-07-29",
            name = LocalizedText("Guru Purnima (Vyasa Purnima)", "गुरुपौर्णिमा (व्यासपौर्णिमा)", "गुरु पूर्णिमा (व्यास पूर्णिमा)", "ગુરુ પૂર્ણિમા (વ્યાસ પૂર્ણિમા)"),
            shortSummary = LocalizedText("Honoring spiritual and academic teachers and Maharishi Ved Vyasa.", "महर्षी वेदव्यास आणि सर्व गुरूंप्रती कृतज्ञता व्यक्त करण्याचा दिवस.", "महर्षि वेदव्यास जयंती एवं गुरुजनों के सम्मान का पावन पर्व।", "મહર્ષિ વેદવ્યાસ જયંતિ અને ગુરુજનો પ્રત્યે કૃતજ્ઞતાનો દિવસ."),
            significance = LocalizedText("Observed on Ashadha Purnima across Hindu, Buddhist, and Jain traditions.", "आषाढ पौर्णिमेला गुरूंचे पूजन व वंदन केले जाते.", "आषाढ़ पूर्णिमा को गुरु पूजन का विशेष विधान है।", "અષાઢ પૂનમે ગુરુ પૂજનનું વિશેષ મહત્વ છે."),
            associatedTithi = LocalizedText("Ashadha Purnima", "आषाढ पौर्णिमा", "आषाढ़ पूर्णिमा", "અષાઢ પૂનમ"),
            pujaMuhurat = null,
            regionalVariation = null,
            category = FestivalCategory.MAJOR_HINDU,
            sourceRef = "Rashtriya Panchang"
        ),
        FestivalEvent(
            id = "nag_panchami_2026",
            dateIso = "2026-08-17",
            name = LocalizedText("Nag Panchami", "नागपंचमी", "नाग पंचमी", "નાગ પંચમી"),
            shortSummary = LocalizedText("Traditional reverence for serpent deities and nature balance.", "श्रावण शुक्ल पंचमीस निसर्ग व नागदेवतेप्रती कृतज्ञतेचा सण.", "श्रावण शुक्ल पंचमी पर नाग देवता की पारंपरिक पूजा।", "શ્રાવણ સુદ પાંચમના રોજ નાગ દેવતાની પૂજા."),
            significance = LocalizedText("Celebrated in the holy month of Shravana with swings, folk songs, and ecological respect.", "श्रावण महिन्यातील प्रमुख सण; स्त्रियांचे पारंपरिक खेळ व पूजा.", "श्रावण माह में प्रकृति व नाग देवता के संरक्षण का संदेश।", "શ્રાવણ માસમાં પ્રકૃતિ અને નાગ દેવતાની પૂજા."),
            associatedTithi = LocalizedText("Shravana Shukla Panchami", "श्रावण शुक्ल पंचमी", "श्रावण शुक्ल पंचमी", "શ્રાવણ સુદ પાંચમ"),
            pujaMuhurat = LocalizedText("06:15 AM – 08:48 AM IST", "सकाळी ०६:१५ – ०८:४८", "प्रातः 06:15 – 08:48", "સવારે 06:15 – 08:48"),
            regionalVariation = null,
            category = FestivalCategory.MAJOR_HINDU,
            sourceRef = "Rashtriya Panchang"
        ),
        FestivalEvent(
            id = "raksha_bandhan_2026",
            dateIso = "2026-08-28",
            name = LocalizedText("Raksha Bandhan / Narali Purnima", "रक्षाबंधन व नारळी पौर्णिमा", "रक्षाबंधन (राखी)", "રક્ષાબંધન / બળેવ"),
            shortSummary = LocalizedText("Sacred bond of protection between siblings & coastal Narali Purnima.", "बहीण-भावाच्या अतूट नात्याचा सण आणि कोकणातील नारळी पौर्णिमा.", "भाई-बहन के पावन स्नेह और रक्षा वचन का महापर्व।", "ભાઈ-બહેનના પવિત્ર સ્નેહનો તહેવાર અને નાળિયેરી પૂનમ."),
            significance = LocalizedText("Observed on Shravana Purnima (Bhadra-free window); coastal communities offer coconut to Varuna (Sea).", "श्रावण पौर्णिमेला राखी बांधणे व समुद्राला नारळ अर्पण करणे.", "श्रावण पूर्णिमा को भद्रा रहित समय में रक्षासूत्र बांधना।", "શ્રાવણ પૂનમે ભદ્રા રહિત મુહૂર્તમાં રાખડી બાંધવી."),
            associatedTithi = LocalizedText("Shravana Purnima", "श्रावण पौर्णिमा", "श्रावण पूर्णिमा", "શ્રાવણ પૂનમ"),
            pujaMuhurat = LocalizedText("06:18 AM – 05:25 PM IST (Verify local Bhadra)", "सकाळी ०६:१८ – सायं. ०५:२५", "प्रातः 06:18 – सायं 05:25", "સવારે 06:18 – સાંજે 05:25"),
            regionalVariation = LocalizedText("Celebrated as Narali Purnima in coastal Maharashtra & Konkan, Balev in Gujarat.", "कोकणात नारळी पौर्णिमा तर गुजरातमध्ये बळेव.", "तटीय महाराष्ट्र में नारली पूर्णिमा व गुजरात में बलेव।", "ગુજરાતમાં બળેવ અને કોંકણમાં નાળિયેરી પૂનમ."),
            category = FestivalCategory.MAJOR_HINDU,
            sourceRef = "Rashtriya Panchang"
        ),
        FestivalEvent(
            id = "janmashtami_2026",
            dateIso = "2026-09-04",
            name = LocalizedText("Shri Krishna Janmashtami", "श्रीकृष्ण जन्माष्टमी", "श्रीकृष्ण जन्माष्टमी", "શ્રીકૃષ્ણ જન્માષ્ટમી"),
            shortSummary = LocalizedText("Midnight birth celebration of Lord Shri Krishna.", "मध्यरात्री १२ वाजता साजरा होणारा श्रीकृष्ण जन्मोत्सव.", "भगवान श्रीकृष्ण का पावन जन्मोत्सव।", "ભગવાન શ્રીકૃષ્ણનો પાવન જન્મોત્સવ."),
            significance = LocalizedText("Shravana Krishna Ashtami (Amanta) midnight puja followed by joyful Dahi Handi / Gopalkala.", "मध्यरात्री श्रीकृष्ण जन्म सोहळा आणि दुसऱ्या दिवशी गोपाळकाला (दहीहंडी).", "भाद्रपद कृष्ण अष्टमी (पूर्णिमांत) निशीथ काल में श्रीकृष्ण जन्मोत्सव।", "શ્રાવણ વદ આઠમે મધ્યરાત્રિએ શ્રીકૃષ્ણ જન્મોત્સવ."),
            associatedTithi = LocalizedText("Shravana Krishna Ashtami (Amanta)", "श्रावण कृष्ण अष्टमी", "भाद्रपद कृष्ण अष्टमी", "શ્રાવણ વદ આઠમ"),
            pujaMuhurat = LocalizedText("Nishita Puja: 12:00 AM – 12:46 AM", "निशीथ पूजा: रात्री १२:०० – १२:४६", "निशीथ पूजा: रात्रि 12:00 – 12:46", "નિશીથ પૂજા: રાત્રે 12:00 – 12:46"),
            regionalVariation = null,
            category = FestivalCategory.MAJOR_HINDU,
            sourceRef = "Rashtriya Panchang"
        ),
        FestivalEvent(
            id = "ganesh_chaturthi_2026",
            dateIso = "2026-09-14",
            name = LocalizedText("Shri Ganesh Chaturthi", "श्री गणेश चतुर्थी", "श्री गणेश चतुर्थी", "શ્રી ગણેશ ચતુર્થી"),
            shortSummary = LocalizedText("Grand arrival and Pranapratishtha of Lord Ganesha.", "सुखकर्ता-दुःखहर्ता श्री गणरायाचे आगमन आणि प्राणप्रतिष्ठापना.", "विघ्नहर्ता भगवान श्री गणेश का आगमन एवं स्थापना पर्व।", "વિઘ્નહર્તા ભગવાન શ્રી ગણેશનું આગમન અને સ્થાપના."),
            significance = LocalizedText("Ten-day Ganeshotsav begins on Bhadrapada Shukla Chaturthi with Madhyahna Ganesh Puja and Modak offerings.", "भाद्रपद शुक्ल चतुर्थीस श्री गणेश प्रतिष्ठापना व दहा दिवसांचा गणेशोत्सव प्रारंभ.", "भाद्रपद शुक्ल चतुर्थी को मध्याह्न काल में गणेश स्थापना।", "ભાદરવા સુદ ચોથે મધ્યાહ્ન કાળે શ્રી ગણેશ સ્થાપના."),
            associatedTithi = LocalizedText("Bhadrapada Shukla Chaturthi", "भाद्रपद शुक्ल चतुर्थी", "भाद्रपद शुक्ल चतुर्थी", "ભાદરવા સુદ ચોથ"),
            pujaMuhurat = LocalizedText("Madhyahna Puja: 11:03 AM – 01:32 PM IST", "मध्यान्ह स्थापना: स. ११:०३ – दु. ०१:३२", "मध्याह्न पूजा: 11:03 – 01:32", "મધ્યાહ્ન પૂજા: 11:03 – 01:32"),
            regionalVariation = LocalizedText("Public Ganeshotsav in Maharashtra inspired by Lokmanya Tilak (1893).", "लोकमान्य टिळकांनी १८९३ मध्ये सार्वजनिक गणेशोत्सवास प्रारंभ केला.", "महाराष्ट्र, गोवा व गुजरात में भव्य सार्वजनिक उत्सव।", "મહારાષ્ટ્ર અને ગુજરાતમાં ભવ્ય ગણેશોત્સવ."),
            category = FestivalCategory.MAJOR_HINDU,
            animationTheme = "GANESH",
            sourceRef = "Rashtriya Panchang / Maharashtra Gazette"
        ),
        FestivalEvent(
            id = "anant_chaturdashi_2026",
            dateIso = "2026-09-25",
            name = LocalizedText("Anant Chaturdashi", "अनंत चतुर्दशी", "अनंत चतुर्दशी", "અનંત ચતુર્દશી"),
            shortSummary = LocalizedText("Worship of Lord Ananta Vishnu and grand Ganesh Visarjan.", "भगवान अनंताचे पूजन आणि श्री गणरायाचा भावपूर्ण निरोप (विसर्जन).", "भगवान अनंत पूजा एवं श्री गणेश विसर्जन महापर्व।", "ભગવાન અનંત પૂજા અને શ્રી ગણેશ વિસર્જન."),
            significance = LocalizedText("Culmination of the ten-day Ganeshotsav on Bhadrapada Shukla Chaturdashi.", "दहा दिवसांच्या गणेशोत्सवाची सांगता व मिरवणुका.", "दस दिवसीय गणेशोत्सव का समापन दिवस।", "દસ દિવસના ગણેશોત્સવનું સમાપન."),
            associatedTithi = LocalizedText("Bhadrapada Shukla Chaturdashi", "भाद्रपद शुक्ल चतुर्दशी", "भाद्रपद शुक्ल चतुर्दशी", "ભાદરવા સુદ ચૌદશ"),
            pujaMuhurat = null,
            regionalVariation = null,
            category = FestivalCategory.MAJOR_HINDU,
            animationTheme = "GANESH",
            sourceRef = "Rashtriya Panchang"
        ),
        FestivalEvent(
            id = "navratri_2026",
            dateIso = "2026-10-11",
            name = LocalizedText("Sharadiya Navratri (Ghatasthapana)", "शारदीय नवरात्रोत्सव (घटस्थापना)", "शारदीय नवरात्रि (घटस्थापना)", "શારદીય નવરાત્રી (ઘટસ્થાપના)"),
            shortSummary = LocalizedText("Nine sacred nights of Maa Durga worship and Garba/Bhondla.", "आदिशक्ती दुर्गा मातेची नऊ दिवसांची उपासना आणि घटस्थापना.", "माँ दुर्गा के नौ स्वरूपों की आराधना एवं कलश स्थापना।", "માં દુર્ગાની નવ દિવસની ભક્તિ, ઘટસ્થાપના અને ગરબા."),
            significance = LocalizedText("Begins on Ashwin Shukla Pratipada celebrating Shakti, devotion, and community festivities.", "अश्विन शुक्ल प्रतिपदेस घटस्थापना, नऊ रंगांची परंपरा आणि भोंडला.", "आश्विन शुक्ल प्रतिपदा को घटस्थापना और शक्ति उपासना।", "આસો સુદ પડવે ઘટસ્થાપના અને ગરબા ઉત્સવ."),
            associatedTithi = LocalizedText("Ashwin Shukla Pratipada", "अश्विन शुक्ल प्रतिपदा", "आश्विन शुक्ल प्रतिपदा", "આસો સુદ પડવો"),
            pujaMuhurat = LocalizedText("Ghatasthapana: 06:24 AM – 10:15 AM IST", "घटस्थापना: सकाळी ०६:२४ – १०:१५", "घटस्थापना: प्रातः 06:24 – 10:15", "ઘટસ્થાપના: સવારે 06:24 – 10:15"),
            regionalVariation = null,
            category = FestivalCategory.MAJOR_HINDU,
            animationTheme = "NAVRATRI",
            sourceRef = "Rashtriya Panchang"
        ),
        FestivalEvent(
            id = "dussehra_2026",
            dateIso = "2026-10-20",
            name = LocalizedText("Dussehra (Vijayadashami)", "दसरा (विजयादशमी)", "दशहरा (विजयादशमी)", "દશેરા (વિજયાદશમી)"),
            shortSummary = LocalizedText("Triumph of good over evil — Sade-Teen Muhurat, Shastra Puja & Apta leaves.", "साडेतीन मुहूर्तांपैकी एक; सीमोल्लंघन, शस्त्रपूजन आणि आपट्याची पाने (सोने लुटणे).", "बुराई पर अच्छाई की विजय का महापर्व विजयादशमी।", "અધર્મ પર ધર્મના વિજયનો તહેવાર વિજયાદશમી."),
            significance = LocalizedText("Celebrates Lord Ram's victory and Maa Durga's triumph over Mahishasura; Vijay Muhurat is supreme.", "सीमोल्लंघन, सरस्वती विसर्जन आणि शुभ कार्याचा प्रारंभ.", "विजय मुहूर्त में शस्त्र एवं वाहन पूजन का विशेष महत्व।", "વિજય મુહૂર્તમાં શસ્ત્ર પૂજન અને ફાફડા-જલેબીની પરંપરા."),
            associatedTithi = LocalizedText("Ashwin Shukla Dashami", "अश्विन शुक्ल दशमी", "आश्विन शुक्ल दशमी", "આસો સુદ દશમ"),
            pujaMuhurat = LocalizedText("Vijay Muhurat: 02:14 PM – 03:00 PM IST", "विजय मुहूर्त: दु. ०२:१४ – ०३:००", "विजय मुहूर्त: दोपहर 02:14 – 03:00", "વિજય મુહૂર્ત: બપોરે 02:14 – 03:00"),
            regionalVariation = null,
            category = FestivalCategory.MAJOR_HINDU,
            animationTheme = "NAVRATRI",
            sourceRef = "Rashtriya Panchang / Govt of India"
        ),
        FestivalEvent(
            id = "kojagiri_2026",
            dateIso = "2026-10-25",
            name = LocalizedText("Kojagiri / Sharad Purnima", "कोजागिरी पौर्णिमा", "शरद पूर्णिमा (कोजागरी)", "શરદ પૂનમ (કોજાગરી)"),
            shortSummary = LocalizedText("Autumn full moon night of Goddess Lakshmi & spiced milk.", "शरद ऋतूतील चांदण्या रात्री लक्ष्मीपूजन आणि मसाला दुधाचा आस्वाद.", "शरद पूर्णिमा की अमृतवर्षा रात्रि एवं लक्ष्मी आराधना।", "શરદ પૂનમની ચાંદની રાતે દૂધ-પૌંઆ અને રાસ ગરબા."),
            significance = LocalizedText("Ashwin Purnima midnight worship of Goddess Lakshmi; moonlit kheer or masala milk tradition.", "अश्विन पौर्णिमेच्या रात्री चंद्रप्रकाशात आटवलेले मसाला दूध प्राशन.", "चंद्रमा की सोलह कलाओं के दर्शन व खीर प्रसाद की परंपरा।", "ચંદ્રપ્રકાશમાં દૂધ-પૌંઆ રાખીને પ્રસાદ લેવાની પરંપરા."),
            associatedTithi = LocalizedText("Ashwin Purnima", "अश्विन पौर्णिमा", "आश्विन पूर्णिमा", "આસો પૂનમ"),
            pujaMuhurat = LocalizedText("Nishita Kaal: 11:51 PM – 12:41 AM", "निशीथ काळ: रात्री ११:५१ – १२:४१", "निशीथ काल: रात्रि 11:51 – 12:41", "નિશીથ કાળ: રાત્રે 11:51 – 12:41"),
            regionalVariation = null,
            category = FestivalCategory.MAJOR_HINDU,
            sourceRef = "Rashtriya Panchang"
        ),
        FestivalEvent(
            id = "dhanteras_2026",
            dateIso = "2026-11-06",
            name = LocalizedText("Dhanteras (Dhanatrayodashi)", "धनत्रयोदशी (धनतेरस)", "धनतेरस (धनत्रयोदशी)", "ધનતેરસ"),
            shortSummary = LocalizedText("Worship of Lord Dhanvantari, Goddess Lakshmi & Yama Deepdaan.", "आयुर्वेदाचे जनक भगवान धन्वंतरी पूजन, लक्ष्मी पूजन व यमदीपदान.", "भगवान धन्वंतरि व कुबेर पूजन; दीपावली पर्व का शुभारंभ।", "ભગવાન ધન્વંતરિ અને લક્ષ્મી પૂજન; દિવાળીનો પ્રારંભ."),
            significance = LocalizedText("Marks the opening day of the five-day Diwali festival on Ashwin Krishna Trayodashi (Amanta).", "दिवाळीच्या पंचपर्वाचा पहिला दिवस; आरोग्य व समृद्धीसाठी धन्वंतरी पूजन.", "कार्तिक कृष्ण त्रयोदशी (पूर्णिमांत) को प्रदोष काल में दीपदान।", "આસો વદ તેરસે લક્ષ્મી અને ધન્વંતરિ પૂજન."),
            associatedTithi = LocalizedText("Ashwin Krishna Trayodashi (Amanta)", "अश्विन कृष्ण त्रयोदशी", "कार्तिक कृष्ण त्रयोदशी", "આસો વદ તેરસ"),
            pujaMuhurat = LocalizedText("Pradosh Puja: 06:04 PM – 08:01 PM IST", "प्रदोष पूजा: सायं. ०६:०४ – ०८:०१", "प्रदोष पूजा: सायं 06:04 – 08:01", "પ્રદોષ પૂજા: સાંજે 06:04 – 08:01"),
            regionalVariation = null,
            category = FestivalCategory.MAJOR_HINDU,
            animationTheme = "DIWALI",
            sourceRef = "Rashtriya Panchang"
        ),
        FestivalEvent(
            id = "narak_chaturdashi_2026",
            dateIso = "2026-11-07",
            name = LocalizedText("Narak Chaturdashi", "नरक चतुर्दशी (अभ्यंगस्नान)", "नरक चतुर्दशी (छोटी दिवाली)", "કાળી ચૌદશ / નરક ચતુર્દશી"),
            shortSummary = LocalizedText("Pre-dawn Abhyanga Snan with fragrant Ubtan celebrating victory over Narakasura.", "पहाटे उटणे लावून अभ्यंगस्नान, फराळ आणि दीपोत्सव.", "रूप चौदस पर प्रातः अभ्यंग स्नान व दीप प्रज्वलन।", "કાળી ચૌદશે હનુમાન પૂજન અને પ્રાતઃ અભ્યંગ સ્નાન."),
            significance = LocalizedText("Celebrates Lord Krishna's victory over Narakasura and inner purification.", "श्रीकृष्णाचा नरकासुरावरील विजय; पहाटे अभ्यंगस्नान व आकाशकंदील.", "प्रातः ब्रह्म मुहूर्त में उबटन स्नान की पावन परंपरा।", "નકારાત્મકતાના નાશ અને શુદ્ધિનો દિવસ."),
            associatedTithi = LocalizedText("Ashwin Krishna Chaturdashi", "अश्विन कृष्ण चतुर्दशी", "कार्तिक कृष्ण चतुर्दशी", "આસો વદ ચૌદશ"),
            pujaMuhurat = LocalizedText("Abhyanga Snan: 05:18 AM – 06:39 AM IST", "अभ्यंगस्नान: पहाटे ०५:१८ – ०६:३९", "अभ्यंग स्नान: प्रातः 05:18 – 06:39", "અભ્યંગ સ્નાન: સવારે 05:18 – 06:39"),
            regionalVariation = null,
            category = FestivalCategory.MAJOR_HINDU,
            animationTheme = "DIWALI",
            sourceRef = "Rashtriya Panchang"
        ),
        FestivalEvent(
            id = "diwali_2026",
            dateIso = "2026-11-08",
            name = LocalizedText("Diwali – Lakshmi Pujan", "दिवाळी – लक्ष्मीपूजन", "दीपावली – लक्ष्मी पूजन", "દિવાળી – લક્ષ્મી પૂજન"),
            shortSummary = LocalizedText("Festival of Lights celebrating Goddess Mahalakshmi & Lord Ganesha.", "प्रकाशाचा महाउत्सव; सायंकाळी प्रदोष काळात श्री महालक्ष्मी व कुबेर पूजन.", "प्रकाश का महापर्व; प्रदोष काल में माता लक्ष्मी व श्री गणेश पूजन।", "પ્રકાશનો મહાપર્વ; ચોપડા પૂજન અને માતા લક્ષ્મીની આરાધના."),
            significance = LocalizedText("Illuminating homes with clay diyas, rangoli, and Pradosh Kaal Lakshmi Pujan on Amavasya.", "अमावास्येच्या सायंकाळी दिव्यांची आरास, रांगोळी व लक्ष्मीपूजन.", "दीपमाला, रंगोली और स्थिर लग्न में महालक्ष्मी पूजन।", "દીવડા, રંગોળી અને શુભ ચોઘડિયામાં ચોપડા-લક્ષ્મી પૂજન."),
            associatedTithi = LocalizedText("Ashwin Amavasya (Amanta)", "अश्विन अमावास्या", "कार्तिक अमावस्या", "આસો અમાસ"),
            pujaMuhurat = LocalizedText("Pradosh Lakshmi Puja: 06:02 PM – 08:05 PM IST", "लक्ष्मीपूजन मुहूर्त: सायं. ०६:०२ – ०८:०५", "लक्ष्मी पूजन: सायं 06:02 – 08:05", "લક્ષ્મી પૂજન: સાંજે 06:02 – 08:05"),
            regionalVariation = null,
            category = FestivalCategory.MAJOR_HINDU,
            animationTheme = "DIWALI",
            sourceRef = "Rashtriya Panchang / Govt of India"
        ),
        FestivalEvent(
            id = "bali_pratipada_2026",
            dateIso = "2026-11-10",
            name = LocalizedText("Diwali Padwa (Bali Pratipada)", "बलिप्रतिपदा (दिवाळी पाडवा)", "गोवर्धन पूजा / बलि प्रतिपदा", "બેસતું વર્ષ (ગુજરાતી નૂતન વર્ષ)"),
            shortSummary = LocalizedText("One of the Sade-Teen Muhurats, Govardhan Puja & Gujarati New Year.", "साडेतीन मुहूर्तांपैकी अर्धा मुहूर्त, बलिपूजन आणि पती-पत्नी स्नेहपर्व.", "गोवर्धन पूजा, अन्नकूट महोत्सव और बलि प्रतिपदा।", "વિક્રમ સંવત 2083 ગુજરાતી નૂતન વર્ષ (સાલ મુબારક) અને અન્નકૂટ."),
            significance = LocalizedText("Celebrated as Gujarati New Year (Bestu Varas), Marathi Diwali Padwa, and Govardhan Annakut.", "महाराष्ट्रात दिवाळी पाडवा तर गुजरातमध्ये नूतन वर्षारंभ (बेसतं वर्ष).", "भगवान श्रीकृष्ण की गोवर्धन लीला व अन्नकूट का पर्व।", "ગુજરાતમાં નવા વર્ષની શુભેચ્છાઓ અને ગોવર્ધન પૂજા."),
            associatedTithi = LocalizedText("Kartik Shukla Pratipada", "कार्तिक शुक्ल प्रतिपदा", "कार्तिक शुक्ल प्रतिपदा", "કારતક સુદ પડવો"),
            pujaMuhurat = LocalizedText("Morning Sunrise – 09:00 AM IST", "सकाळी सूर्योदयापासून ०९:०० पर्यंत", "प्रातः सूर्योदय से 09:00 तक", "સવારે સૂર્યોદયથી 09:00 સુધી"),
            regionalVariation = null,
            category = FestivalCategory.MAJOR_HINDU,
            animationTheme = "DIWALI",
            sourceRef = "Rashtriya Panchang"
        ),
        FestivalEvent(
            id = "bhaubeej_2026",
            dateIso = "2026-11-11",
            name = LocalizedText("Bhaubeej (Bhai Dooj)", "भाऊबीज (यमद्वितीया)", "भाई दूज (यम द्वितीया)", "ભાઈ બીજ"),
            shortSummary = LocalizedText("Celebration of sibling affection concluding the Diwali festival.", "बहीण-भावाच्या प्रेमाचा आणि औक्षणाचा सण; दिवाळीची सांगता.", "भाई के दीर्घायु की कामना व तिलक का पावन पर्व।", "ભાઈ-બહેનના પ્રેમનો તહેવાર ભાઈ બીજ."),
            significance = LocalizedText("Observed on Kartik Shukla Dwitiya with traditional Aarti (Aukshan) and festive meal.", "कार्तिक शुक्ल द्वितीयेस बहिणीकडून भावाचे औक्षण केले जाते.", "कार्तिक शुक्ल द्वितीया को बहन द्वारा भाई को तिलक।", "કારતક સુદ બીજના રોજ બહેન ભાઈને તિલક કરે છે."),
            associatedTithi = LocalizedText("Kartik Shukla Dwitiya", "कार्तिक शुक्ल द्वितीया", "कार्तिक शुक्ल द्वितीया", "કારતક સુદ બીજ"),
            pujaMuhurat = LocalizedText("Aparahna: 01:20 PM – 03:35 PM IST", "अपराह्न काळ: दु. ०१:२० – ०३:३५", "अपराह्न काल: 01:20 – 03:35", "બપોરે 01:20 – 03:35"),
            regionalVariation = null,
            category = FestivalCategory.MAJOR_HINDU,
            animationTheme = "DIWALI",
            sourceRef = "Rashtriya Panchang"
        ),
        FestivalEvent(
            id = "dev_diwali_2026",
            dateIso = "2026-11-24",
            name = LocalizedText("Dev Diwali / Tripurari Purnima", "त्रिपुरारी पौर्णिमा (देव दिवाळी)", "देव दीपावली (कार्तिक पूर्णिमा)", "દેવ દિવાળી (કારતક પૂનમ)"),
            shortSummary = LocalizedText("Kartik Purnima festival of temple lamps and sacred ghats.", "मंदिरांमधील दीपमाळा प्रज्वलित करण्याचा त्रिपुरारी पौर्णिमा उत्सव.", "काशी के घाटों पर दीपदान और भगवान शिव की त्रिपुरासुर विजय।", "કારતક પૂનમે મંદિરોમાં દીપમાળા અને દેવ દિવાળી."),
            significance = LocalizedText("Observed fifteen days after Diwali on Kartik Purnima; also coincides with Guru Nanak Jayanti.", "कार्तिक पौर्णिमेस दीपदान, तुळशी विवाह सांगता व गुरु नानक जयंती.", "कार्तिक पूर्णिमा स्नान-दान एवं गुरु नानक देव जी का प्रकाश पर्व।", "કારતક પૂનમે સ્નાન-દાન અને ગુરુ નાનક જયંતિ."),
            associatedTithi = LocalizedText("Kartik Purnima", "कार्तिक पौर्णिमा", "कार्तिक पूर्णिमा", "કારતક પૂનમ"),
            pujaMuhurat = LocalizedText("Pradosh Deepdaan: 05:58 PM – 08:15 PM IST", "दीपदान: सायं. ०५:५८ – ०८:१५", "प्रदोष दीपदान: सायं 05:58 – 08:15", "દીપદાન: સાંજે 05:58 – 08:15"),
            regionalVariation = null,
            category = FestivalCategory.MAJOR_HINDU,
            animationTheme = "DIWALI",
            sourceRef = "Rashtriya Panchang"
        ),
        FestivalEvent(
            id = "gita_jayanti_2026",
            dateIso = "2026-12-20",
            name = LocalizedText("Gita Jayanti & Mokshada Ekadashi", "गीता जयंती व मोक्षदा एकादशी", "गीता जयंती एवं मोक्षदा एकादशी", "ગીતા જયંતિ અને મોક્ષદા એકાદશી"),
            shortSummary = LocalizedText("Sacred day when Lord Krishna imparted the Shrimad Bhagavad Gita.", "भगवान श्रीकृष्णांनी अर्जुनास श्रीमद्भगवद्गीतेचा उपदेश केलेला पावन दिवस.", "श्रीमद्भगवद्गीता के प्राकट्य और मोक्षदा एकादशी का पावन पर्व।", "ભગવાન શ્રીકૃષ્ણ દ્વારા અર્જુનને ભગવદ્ ગીતાના ઉપદેશનો દિવસ."),
            significance = LocalizedText("Observed on Margashirsha Shukla Ekadashi with Bhagavad Gita recitation and Ekadashi fasting.", "मार्गशीर्ष शुक्ल एकादशीस गीता पठण व मोक्षदा एकादशी व्रत.", "मार्गशीर्ष शुक्ल एकादशी को गीता पाठ व विष्णु उपासना।", "માગશર સુદ એકાદશીએ ગીતા પાઠ અને ઉપવાસ."),
            associatedTithi = LocalizedText("Margashirsha Shukla Ekadashi", "मार्गशीर्ष शुक्ल एकादशी", "मार्गशीर्ष शुक्ल एकादशी", "માગશર સુદ એકાદશી"),
            pujaMuhurat = LocalizedText("Morning Sunrise – 10:30 AM IST", "सकाळी सूर्योदयापासून १०:३० पर्यंत", "प्रातःकाल सूर्योदय से 10:30 तक", "સવારે સૂર્યોદયથી 10:30 સુધી"),
            regionalVariation = null,
            category = FestivalCategory.MAJOR_HINDU,
            sourceRef = "Rashtriya Panchang"
        ),
        FestivalEvent(
            id = "datta_jayanti_2026",
            dateIso = "2026-12-23",
            name = LocalizedText("Shri Datta Jayanti", "श्री दत्त जयंती", "श्री दत्तात्रेय जयंती", "શ્રી દત્ત જયંતિ"),
            shortSummary = LocalizedText("Birth celebration of Lord Dattatreya on Margashirsha Purnima.", "मार्गशीर्ष पौर्णिमेला सायंकाळी साजरा होणारा श्री दत्त जन्मोत्सव.", "भगवान दत्तात्रेय का पावन जन्मोत्सव।", "ભગવાન દત્તાત્રેયનો પાવન જન્મોત્સવ."),
            significance = LocalizedText("Widely celebrated across Maharashtra (Gangapur, Narsobachi Wadi, Audumbar) with Gurucharitra Parayan.", "महाराष्ट्रातील औदुंबर, नरसोबाची वाडी व गाणगापूर येथे भव्य उत्सव.", "मार्गशीर्ष पूर्णिमा पर गुरुचरित्र पारायण व संध्या जन्म आरती।", "માગશર પૂનમે ગુરુચરિત્ર પારાયણ અને દત્ત પૂજન."),
            associatedTithi = LocalizedText("Margashirsha Purnima", "मार्गशीर्ष पौर्णिमा", "मार्गशीर्ष पूर्णिमा", "માગશર પૂનમ"),
            pujaMuhurat = LocalizedText("Evening Godhuli Kaal: 05:45 PM – 06:30 PM", "सायंकाळी गोधूळी मुहूर्त: ०५:४५ – ०६:३०", "सायं गोधूलि काल: 05:45 – 06:30", "સાંજે ગોધૂલિ કાળ: 05:45 – 06:30"),
            regionalVariation = null,
            category = FestivalCategory.REGIONAL,
            sourceRef = "Rashtriya Panchang"
        ),
        // 2027 Early Major Festivals
        FestivalEvent(
            id = "makar_sankranti_2027",
            dateIso = "2027-01-14",
            name = LocalizedText("Makar Sankranti", "मकर संक्रांत", "मकर संक्रांति", "મકર સંક્રાંતિ / ઉત્તરાયણ"),
            shortSummary = LocalizedText("Harvest festival welcoming the Sun's transit into Makara Rashi.", "सूर्याचे मकर राशीत संक्रमण आणि तीळगूळ वाटपाचा सण.", "सूर्य का मकर राशि में संक्रमण एवं उत्तरायण पर्व।", "ઉત્તરાયણ અને મકર સંક્રાંતિનો તહેવાર."),
            significance = LocalizedText("Auspicious charity, sesame-jaggery sweets, and celebration of winter harvest.", "पुण्यकाळात दानधर्म आणि स्नेहसंवर्धनाचा मराठी सण.", "स्नान-दान और खिचड़ी पर्व।", "દાન-પુણ્ય અને પતંગોત્સવ."),
            associatedTithi = LocalizedText("Pausha Shukla Saptami", "पौष शुक्ल सप्तमी", "पौष शुक्ल सप्तमी", "પોષ સુદ સાતમ"),
            pujaMuhurat = LocalizedText("Punya Kaal: Morning after Sunrise", "पुण्यकाळ: सूर्योदयानंतर", "पुण्यकाल: प्रातः सूर्योदय पश्चात", "પુણ્યકાળ: સવારે સૂર્યોદય પછી"),
            regionalVariation = null,
            category = FestivalCategory.MAJOR_HINDU,
            sourceRef = "Rashtriya Panchang"
        ),
        FestivalEvent(
            id = "maha_shivratri_2027",
            dateIso = "2027-03-06",
            name = LocalizedText("Maha Shivratri", "महाशिवरात्री", "महाशिवरात्रि", "મહાશિવરાત્રી"),
            shortSummary = LocalizedText("Sacred night of Lord Shiva worship and fasting.", "भगवान शंकराची रात्रभर उपासना व महाअभिषेक.", "भगवान शिव की आराधना एवं रात्रि जागरण महापर्व।", "ભગવાન શિવની ઉપાસનાનો મહાપર્વ."),
            significance = LocalizedText("Nishita Kaal Rudrabhishek on Magha Krishna Chaturdashi (Amanta).", "माघ कृष्ण चतुर्दशीस महाशिवरात्री व्रत व जागरण.", "फाल्गुन कृष्ण चतुर्दशी (पूर्णिमांत) पर शिव पूजा।", "મહા વદ ચૌદશે ચાર પ્રહર શિવ પૂજન."),
            associatedTithi = LocalizedText("Magha Krishna Chaturdashi", "माघ कृष्ण चतुर्दशी", "फाल्गुन कृष्ण चतुर्दशी", "મહા વદ ચૌદશ"),
            pujaMuhurat = LocalizedText("Nishita Kaal: 12:07 AM – 12:56 AM", "निशीथ काळ: रात्री १२:०७ – १२:५६", "निशीथ काल: 12:07 – 12:56", "નિશીથ કાળ: 12:07 – 12:56"),
            regionalVariation = null,
            category = FestivalCategory.MAJOR_HINDU,
            sourceRef = "Rashtriya Panchang"
        ),
        FestivalEvent(
            id = "gudi_padwa_2027",
            dateIso = "2027-04-07",
            name = LocalizedText("Gudi Padwa / Ugadi", "गुढीपाडवा (शके १९४९)", "गुड़ी पड़वा / नवसंवत्सर", "ગુડી પડવો / ચૈત્ર નવરાત્રી"),
            shortSummary = LocalizedText("Hindu Lunar New Year Saka 1949 & Chaitra Navratri start.", "मराठी नववर्षारंभ शके १९४९ व गुढी पूजन.", "हिंदू नववर्ष एवं चैत्र नवरात्रि प्रारंभ।", "હિન્દુ નવવર્ષ અને ચૈત્ર નવરાત્રીનો પ્રારંભ."),
            significance = LocalizedText("Sade-Teen Muhurat celebration of prosperity and new beginnings.", "नववर्षाचे स्वागत व गुढी उभारणी.", "कलश स्थापना एवं नववर्ष स्वागत।", "કળશ સ્થાપના અને નવવર્ષનું સ્વાગત."),
            associatedTithi = LocalizedText("Chaitra Shukla Pratipada", "चैत्र शुक्ल प्रतिपदा", "चैत्र शुक्ल प्रतिपदा", "ચૈત્ર સુદ પડવો"),
            pujaMuhurat = LocalizedText("Morning Sunrise – 09:30 AM IST", "सकाळी सूर्योदयापासून ०९:३० पर्यंत", "प्रातः सूर्योदय से 09:30 तक", "સવારે સૂર્યોદયથી 09:30 સુધી"),
            regionalVariation = null,
            category = FestivalCategory.MAJOR_HINDU,
            animationTheme = "NAVRATRI",
            sourceRef = "Rashtriya Panchang"
        )
    )

    // Traditional 24 Ekadashi names indexed by [hinduMonthIdx 0..11][paksha 0=Shukla, 1=Krishna]
    private val ekadashiNames: Array<Array<LocalizedText>> = arrayOf(
        arrayOf( // Chaitra
            LocalizedText("Kamada Ekadashi", "कामदा एकादशी", "कामदा एकादशी", "કામદા એકાદશી"),
            LocalizedText("Varuthini Ekadashi", "वरुथिनी एकादशी", "वरुथिनी एकादशी", "વરુથિની એકાદશી")
        ),
        arrayOf( // Vaishakha
            LocalizedText("Mohini Ekadashi", "मोहिनी एकादशी", "मोहिनी एकादशी", "મોહિની એકાદશી"),
            LocalizedText("Apara Ekadashi", "अपरा एकादशी", "अपरा एकादशी", "અપરા એકાદશી")
        ),
        arrayOf( // Jyeshtha
            LocalizedText("Nirjala Ekadashi", "निर्जला एकादशी", "निर्जला एकादशी", "નિર્જળા (ભીમ) એકાદશી"),
            LocalizedText("Yogini Ekadashi", "योगिनी एकादशी", "योगिनी एकादशी", "યોગિની એકાદશી")
        ),
        arrayOf( // Ashadha
            LocalizedText("Devshayani (Ashadhi) Ekadashi", "देवशयनी (आषाढी) एकादशी", "देवशयनी एकादशी", "દેવશયની (અષાઢી) એકાદશી"),
            LocalizedText("Kamika Ekadashi", "कामिका एकादशी", "कामिका एकादशी", "કામિકા એકાદશી")
        ),
        arrayOf( // Shravana
            LocalizedText("Shravana Putrada Ekadashi", "पुत्रदा एकादशी", "श्रावण पुत्रदा एकादशी", "પુત્રદા એકાદશી"),
            LocalizedText("Aja Ekadashi", "अजा एकादशी", "अजा एकादशी", "અજા એકાદશી")
        ),
        arrayOf( // Bhadrapada
            LocalizedText("Parivartini Ekadashi", "परिवर्तिनी एकादशी", "परिवर्तिनी एकादशी", "પરિવર્તિની એકાદશી"),
            LocalizedText("Indira Ekadashi", "इंदिरा एकादशी", "इंदिरा एकादशी", "ઇન્દિરા એકાદશી")
        ),
        arrayOf( // Ashwin
            LocalizedText("Papankusha Ekadashi", "पापांकुशा एकादशी", "पापांकुशा एकादशी", "પાપાંકુશા એકાદશી"),
            LocalizedText("Rama Ekadashi", "रमा एकादशी", "रमा एकादशी", "રમા એકાદશી")
        ),
        arrayOf( // Kartik
            LocalizedText("Devutthani (Kartiki) Ekadashi", "प्रबोधिनी (कार्तिकी) एकादशी", "देवउठनी एकादशी", "દેવઉઠી (પ્રબોધિની) એકાદશી"),
            LocalizedText("Utpanna Ekadashi", "उत्पन्ना एकादशी", "उत्पन्ना एकादशी", "ઉત્પન્ના એકાદશી")
        ),
        arrayOf( // Margashirsha
            LocalizedText("Mokshada (Vaikuntha) Ekadashi", "मोक्षदा एकादशी", "मोक्षदा एकादशी", "મોક્ષદા એકાદશી"),
            LocalizedText("Saphala Ekadashi", "सफला एकादशी", "सफला एकादशी", "સફલા એકાદશી")
        ),
        arrayOf( // Pausha
            LocalizedText("Pausha Putrada (Vaikuntha) Ekadashi", "पुत्रदा (वैकुंठ) एकादशी", "पौष पुत्रदा (वैकुंठ) एकादशी", "પૌષ પુત્રદા એકાદશી"),
            LocalizedText("Shattila Ekadashi", "षट्तिला एकादशी", "षट्तिला एकादशी", "ષટ્તિલા એકાદશી")
        ),
        arrayOf( // Magha
            LocalizedText("Jaya Ekadashi", "जया एकादशी", "जया एकादशी", "જયા એકાદશી"),
            LocalizedText("Vijaya Ekadashi", "विजया एकादशी", "विजया एकादशी", "વિજયા એકાદશી")
        ),
        arrayOf( // Phalguna
            LocalizedText("Amalaki Ekadashi", "आमलकी एकादशी", "आमलकी एकादशी", "આમલકી એકાદશી"),
            LocalizedText("Papmochani Ekadashi", "पापमोचनी एकादशी", "पापमोचनी एकादशी", "પાપમોચની એકાદશી")
        )
    )

    /**
     * Generates astronomically computed Vrat & Ekadashi events for any given year and city!
     */
    fun generateVratsForYear(year: Int, city: com.example.model.IndianCity): List<VratEvent> {
        val result = mutableListOf<VratEvent>()
        val cal = Calendar.getInstance().apply { set(year, Calendar.JANUARY, 1, 12, 0, 0) }
        val daysInYear = if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) 366 else 365
        val regionalNote = LocalizedText(
            "Smarta and Vaishnava (Bhagavat) Ekadashi dates may occasionally differ by one day based on Dashami-Viddha rules.",
            "स्मार्त व भागवत (वैष्णव) एकादशीच्या तारखांमध्ये दशमी-विद्धा नियमानुसार कधीकधी एक दिवसाचा फरक असू शकतो.",
            "स्मार्त एवं वैष्णव (भागवत) संप्रदायों में दशमी-विद्धा नियम के कारण एकादशी तिथि में एक दिन का अंतर हो सकता है।",
            "સ્માર્ત અને વૈષ્ણવ પરંપરામાં દશમી-વિદ્ધા નિયમ મુજબ એકાદશીની તારીખમાં ક્યારેક એક દિવસનો તફાવત હોઈ શકે છે."
        )
        for (i in 0 until daysInYear) {
            val y = cal.get(Calendar.YEAR)
            val m = cal.get(Calendar.MONTH) + 1
            val d = cal.get(Calendar.DAY_OF_MONTH)
            val p: PanchangDay = VedicAstronomyEngine.computeDay(y, m, d, city)
            val nextCal = (cal.clone() as Calendar).apply { add(Calendar.DAY_OF_MONTH, 1) }
            val nextIso = String.format(
                Locale.US, "%04d-%02d-%02d",
                nextCal.get(Calendar.YEAR), nextCal.get(Calendar.MONTH) + 1, nextCal.get(Calendar.DAY_OF_MONTH)
            )
            val hinduMIdx = com.example.localization.AppStrings.hinduMonths.indexOf(p.hinduMonthName).coerceIn(0, 11)

            if (p.isEkadashi) {
                val eName = ekadashiNames[hinduMIdx][p.pakshaIndex]
                result += VratEvent(
                    id = "ekadashi_${p.dateIso}",
                    dateIso = p.dateIso,
                    type = VratType.EKADASHI,
                    name = eName,
                    tithiStartEnd = "${p.tithi.startTime} – ${p.tithi.endTime}",
                    paranaDateIso = nextIso,
                    paranaWindow = "${p.sunrise} – 08:50 AM",
                    significance = LocalizedText(
                        "Fasting dedicated to Lord Vishnu; Parana observed on Dwadashi after sunrise.",
                        "भगवान श्रीविष्णूंच्या उपासनेचे पवित्र व्रत; द्वादशीला सूर्योदयानंतर पारण.",
                        "भगवान विष्णु की आराधना का पावन व्रत; द्वादशी को सूर्योदय के बाद पारण।",
                        "ભગવાન વિષ્ણુની ઉપાસનાનું પવિત્ર વ્રત; બારસે સૂર્યોદય પછી પારણા."
                    ),
                    regionalNote = regionalNote,
                    sourceRef = "Drik Ganita (${city.name.en})"
                )
            } else if (p.isPradosh) {
                result += VratEvent(
                    id = "pradosh_${p.dateIso}",
                    dateIso = p.dateIso,
                    type = VratType.PRADOSH,
                    name = LocalizedText("Pradosh Vrat", "प्रदोष व्रत", "प्रदोष व्रत", "પ્રદોષ વ્રત"),
                    tithiStartEnd = "${p.tithi.startTime} – ${p.tithi.endTime}",
                    paranaDateIso = p.dateIso,
                    paranaWindow = "Pradosh: ${p.sunset} (+1h 30m)",
                    significance = LocalizedText("Evening twilight worship of Lord Shiva on Trayodashi.", "त्रयोदशीच्या सायंकाळी प्रदोष काळात भगवान शिव पूजन.", "त्रयोदशी की संध्या प्रदोष काल में शिव आराधना।", "તેરસની સાંજે પ્રદોષ કાળમાં શિવ પૂજન."),
                    regionalNote = LocalizedText("Observed on the day Trayodashi spans evening sunset.", "सूर्यास्तसमयी त्रयोदशी असलेल्या दिवशी प्रदोष व्रत पाळले जाते.", "प्रदोष काल में त्रयोदशी व्याप्त होने पर व्रत मान्य होता है।", "સૂર્યાસ્ત સમયે તેરસ હોય તે દિવસે પ્રદોષ વ્રત થાય છે."),
                    sourceRef = "Drik Ganita (${city.name.en})"
                )
            } else if (p.isSankashti) {
                result += VratEvent(
                    id = "sankashti_${p.dateIso}",
                    dateIso = p.dateIso,
                    type = VratType.SANKASHTI_CHATURTHI,
                    name = LocalizedText("Sankashti Chaturthi", "संकष्टी चतुर्थी", "संकष्टी चतुर्थी", "સંકષ્ટ ચતુર્થી"),
                    tithiStartEnd = "${p.tithi.startTime} – ${p.tithi.endTime}",
                    paranaDateIso = p.dateIso,
                    paranaWindow = "Moonrise: ${p.moonrise}",
                    significance = LocalizedText("Fasting for Lord Ganesha concluded after Moonrise Darshan.", "श्री गणरायाचे व्रत; चंद्रोदय दर्शनानंतर उपवास सोडला जातो.", "भगवान गणेश का व्रत; चंद्रोदय दर्शन के पश्चात पारण।", "શ્રી ગણેશનું વ્રત; ચંદ્રોદય દર્શન પછી ઉપવાસ છોડવો."),
                    regionalNote = LocalizedText("Moonrise timing varies by city (${city.name.en}: ${p.moonrise}).", "चंद्रोदयाची वेळ शहरानुसार बदलते (${city.name.mr}: ${p.moonrise}).", "चंद्रोदय का समय शहर के अनुसार बदलता है (${city.name.hi}: ${p.moonrise})।", "ચંદ્રોદયનો સમય શહેર પ્રમાણે બદલાય છે (${city.name.gu}: ${p.moonrise})."),
                    sourceRef = "Drik Ganita (${city.name.en})"
                )
            } else if (p.isVinayaki) {
                result += VratEvent(
                    id = "vinayaki_${p.dateIso}",
                    dateIso = p.dateIso,
                    type = VratType.VINAYAKI_CHATURTHI,
                    name = LocalizedText("Vinayaki Chaturthi", "विनायकी चतुर्थी", "विनायक चतुर्थी", "વિનાયક ચતુર્થી"),
                    tithiStartEnd = "${p.tithi.startTime} – ${p.tithi.endTime}",
                    paranaDateIso = p.dateIso,
                    paranaWindow = "Madhyahna Puja",
                    significance = LocalizedText("Shukla Paksha Chaturthi worship of Lord Ganesha during midday.", "शुक्ल पक्ष चतुर्थीस मध्यान्ह काळी श्री गणेश पूजन.", "शुक्ल पक्ष चतुर्थी पर मध्याह्न गणेश पूजा।", "શુક્લ પક્ષ ચોથના રોજ મધ્યાહ્ન ગણેશ પૂજા."),
                    regionalNote = LocalizedText("Observed on Shukla Chaturthi spanning Madhyahna.", "मध्यान्ह काळी शुक्ल चतुर्थी असताना विनायकी चतुर्थी पाळतात.", "मध्याह्न व्यापिनी शुक्ल चतुर्थी को मनाई जाती है।", "મધ્યાહ્ન કાળે શુક્લ ચોથ હોય ત્યારે ઉજવાય છે."),
                    sourceRef = "Drik Ganita (${city.name.en})"
                )
            } else if (p.isPurnima) {
                result += VratEvent(
                    id = "purnima_${p.dateIso}",
                    dateIso = p.dateIso,
                    type = VratType.PURNIMA_VRAT,
                    name = LocalizedText("${p.hinduMonthName.en} Purnima", "${p.hinduMonthName.mr} पौर्णिमा", "${p.hinduMonthName.hi} पूर्णिमा", "${p.hinduMonthName.gu} પૂનમ"),
                    tithiStartEnd = "${p.tithi.startTime} – ${p.tithi.endTime}",
                    paranaDateIso = p.dateIso,
                    paranaWindow = "Evening Satyanarayan Puja",
                    significance = LocalizedText("Full Moon day auspicious for Satyanarayan Puja and charity.", "सत्यनारायण पूजन व दानधर्मासाठी शुभ पौर्णिमा.", "सत्यनारायण पूजा, स्नान और दान का पावन दिवस।", "સત્યનારાયણ પૂજા અને દાન-પુણ્ય માટે શુભ પૂનમ."),
                    regionalNote = LocalizedText("Purnima Vrat follows evening Purnima visibility.", "सायंकाळी पौर्णिमा व्याप्त असताना व्रत पाळले जाते.", "संध्याकाल व्यापिनी पूर्णिमा पर व्रत होता है।", "સાંજે પૂનમ હોય ત્યારે વ્રત કરવું."),
                    sourceRef = "Drik Ganita (${city.name.en})"
                )
            } else if (p.isAmavasya) {
                result += VratEvent(
                    id = "amavasya_${p.dateIso}",
                    dateIso = p.dateIso,
                    type = VratType.AMAVASYA_VRAT,
                    name = LocalizedText("${p.hinduMonthName.en} Amavasya", "${p.hinduMonthName.mr} अमावास्या", "${p.hinduMonthName.hi} अमावस्या", "${p.hinduMonthName.gu} અમાસ"),
                    tithiStartEnd = "${p.tithi.startTime} – ${p.tithi.endTime}",
                    paranaDateIso = p.dateIso,
                    paranaWindow = "Pitru Tarpan / Charity",
                    significance = LocalizedText("New Moon day dedicated to ancestral remembrance (Pitru Tarpan) and reflection.", "पितृतर्पण, दानधर्म आणि शांत चिंतनाचा दिवस.", "पितृ तर्पण एवं पवित्र नदी स्नान-दान का दिवस।", "પિતૃ તર્પણ અને દાન-પુણ્યનો દિવસ."),
                    regionalNote = LocalizedText("Darsha Amavasya marks the end of the Amanta lunar month.", "अमान्त पंचांगानुसार महिन्याचा शेवटचा दिवस.", "अमांत पंचांग में माह का अंतिम दिन।", "અમાંત પંચાંગ મુજબ માસનો અંતિમ દિવસ."),
                    sourceRef = "Drik Ganita (${city.name.en})"
                )
            }
            cal.add(Calendar.DAY_OF_MONTH, 1)
        }
        return result
    }

    // Verified NASA Eclipse Canon 2026-2027 (strict distinction between Global Occurrence vs India Visibility!)
    val eclipses: List<EclipseEvent> = listOf(
        EclipseEvent(
            id = "solar_annular_2026_02_17",
            dateIso = "2026-02-17",
            kind = EclipseKind.SOLAR_ANNULAR,
            title = LocalizedText("Annular Solar Eclipse", "कंकणाकृती सूर्यग्रहण", "वलयाकार सूर्य ग्रहण", "કંકણાકૃતિ સૂર્યગ્રહણ"),
            startTimeIst = "03:26 PM IST",
            maxTimeIst = "05:42 PM IST",
            endTimeIst = "07:57 PM IST",
            visibleGlobally = LocalizedText("Antarctica, southern tip of South America, southern Africa & Southern Ocean.", "अंटार्क्टिका, दक्षिण अमेरिका व दक्षिण आफ्रिकेचा काही भाग.", "अंटार्कटिका, दक्षिणी अमेरिका व दक्षिणी अफ्रीका के कुछ हिस्से।", "એન્ટાર્કટિકા, દક્ષિણ અમેરિકા અને દક્ષિણ આફ્રિકાના કેટલાક ભાગો."),
            visibleInIndia = false,
            indiaVisibilityDetail = LocalizedText("NOT visible anywhere in India.", "भारतात कोठेही दिसणार नाही.", "भारत में कहीं भी दृश्यमान नहीं।", "ભારતમાં ક્યાંય દેખાશે નહીં."),
            maharashtraVisibilityDetail = LocalizedText("NOT visible in Maharashtra.", "महाराष्ट्रात अदृश्य.", "महाराष्ट्र में अदृश्य।", "મહારાષ્ટ્રમાં અદૃશ્ય."),
            sutakApplicableInIndia = false,
            sutakInfo = LocalizedText("Not applicable in India because the eclipse is not visible from India.", "भारतात ग्रहण दृश्यमान नसल्याने वेध व सुतक लागू नाही.", "भारत में ग्रहण अदृश्य होने के कारण सूतक मान्य नहीं है।", "ભારતમાં ગ્રહણ અદૃશ્ય હોવાથી સૂતક લાગુ પડતું નથી."),
            regionalNote = LocalizedText("Per traditional Dharma Shastra (Drik Panchang), Sutak applies only where the eclipse is physically visible.", "धर्मशास्त्रानुसार ज्या प्रदेशात ग्रहण प्रत्यक्ष दिसते तेथेच वेध-सुतक पाळले जाते.", "शास्त्रों के अनुसार सूतक केवल दृश्यमान क्षेत्रों में ही मान्य होता है।", "શાસ્ત્રો મુજબ જ્યાં ગ્રહણ દેખાય ત્યાં જ સૂતક માન્ય રહે છે."),
            sourceRef = "NASA Eclipse Web Site (GSFC) & IMD Positional Astronomy Centre"
        ),
        EclipseEvent(
            id = "lunar_total_2026_03_03",
            dateIso = "2026-03-03",
            kind = EclipseKind.LUNAR_TOTAL,
            title = LocalizedText("Total Lunar Eclipse", "खग्रास चंद्रग्रहण", "पूर्ण चंद्र ग्रहण", "ખગ્રાસ ચંદ્રગ્રહણ"),
            startTimeIst = "03:20 PM IST (Umbral)",
            maxTimeIst = "05:04 PM IST",
            endTimeIst = "06:47 PM IST",
            visibleGlobally = LocalizedText("East Asia, Australia, Pacific, Americas; ending phases visible at moonrise across India.", "पूर्व आशिया, ऑस्ट्रेलिया, अमेरिका आणि भारतात चंद्रोदयासमयी ग्रस्तोदय स्वरूप.", "पूर्वी एशिया, ऑस्ट्रेलिया, अमेरिका व भारत में चंद्रोदय के समय ग्रस्तोदय रूप।", "પૂર્વ એશિયા, ઓસ્ટ્રેલિયા અને ભારતમાં ચંદ્રોદય સમયે ગ્રસ્તોદય રૂપે."),
            visibleInIndia = true,
            indiaVisibilityDetail = LocalizedText("Visible in India as Grastodaya (eclipse already in progress at Moonrise) until 06:47 PM IST; longest view in Northeast India.", "भारतात चंद्रोदयापासून सायं. ०६:४७ पर्यंत ग्रस्तोदय स्वरूपात दृश्यमान; ईशान्य भारतात अधिक स्पष्ट.", "भारत में चंद्रोदय से सायं 06:47 तक ग्रस्तोदय के रूप में दृश्यमान।", "ભારતમાં ચંદ્રોદયથી સાંજે 06:47 સુધી ગ્રસ્તોદય રૂપે દૃશ્યમાન."),
            maharashtraVisibilityDetail = LocalizedText("Brief ending partial phase visible right after local Moonrise (~06:35–06:47 PM IST in Pune/Mumbai; earlier in Nagpur).", "महाराष्ट्रात चंद्रोदयानंतर अखेरचा काही मिनिटांचा मोक्षकाळ दृश्यमान (नागपूरमध्ये अधिक वेळ, पुणे-मुंबईत अल्प काळ).", "महाराष्ट्र में चंद्रोदय के ठीक बाद समापन चरण कुछ मिनटों तक दिखाई देगा।", "મહારાષ્ટ્ર અને ગુજરાતમાં ચંદ્રોદય પછી અંતિમ મિનિટોમાં દૃશ્યમાન."),
            sutakApplicableInIndia = true,
            sutakInfo = LocalizedText("Traditional Sutak / Vedha observed from ~09:39 AM IST until Moksha at 06:47 PM IST in regions where visible (relaxed for children, elderly & ill).", "दृश्यमान भागात सकाळी ०९:३९ पासून सायं. ०६:४७ पर्यंत वेध-सुतक (बालके, वृद्ध व आजारी व्यक्तींना सूट).", "दृश्यमान क्षेत्रों में प्रातः 09:39 से सायं 06:47 तक सूतक (बालक, वृद्ध व रोगियों को छूट)।", "દૃશ્યમાન વિસ્તારોમાં સવારે 09:39 થી સાંજે 06:47 સુધી સૂતક."),
            regionalNote = LocalizedText("Exact visible duration depends on city longitude; check Moonrise time in the Panchang tab for your selected city.", "ग्रहण दर्शनाचा अचूक कालावधी शहराच्या रेखांशावर अवलंबून असतो.", "दृश्यता अवधि आपके शहर के चंद्रोदय समय पर निर्भर करती है।", "દૃશ્યતાનો સમય તમારા શહેરના ચંદ્રોદય પર આધારિત છે."),
            sourceRef = "NASA Eclipse Web Site (GSFC) & Rashtriya Panchang"
        ),
        EclipseEvent(
            id = "solar_total_2026_08_12",
            dateIso = "2026-08-12",
            kind = EclipseKind.SOLAR_TOTAL,
            title = LocalizedText("Total Solar Eclipse", "खग्रास सूर्यग्रहण", "पूर्ण सूर्य ग्रहण", "ખગ્રાસ સૂર્યગ્રહણ"),
            startTimeIst = "09:04 PM IST",
            maxTimeIst = "11:16 PM IST",
            endTimeIst = "01:28 AM IST (13 Aug)",
            visibleGlobally = LocalizedText("Greenland, Iceland, Spain, Atlantic Ocean, parts of Europe and North Africa.", "ग्रीनलँड, आइसलँड, स्पेन आणि युरोपचा काही भाग.", "ग्रीनलैंड, आइसलैंड, स्पेन और यूरोप के भाग।", "ગ્રીનલેન્ડ, આઇસલેન્ડ, સ્પેન અને યુરોપ."),
            visibleInIndia = false,
            indiaVisibilityDetail = LocalizedText("NOT visible in India (occurs during nighttime in India).", "भारतात रात्र असल्याने कोठेही दृश्यमान नाही.", "भारत में रात्रि होने के कारण अदृश्य।", "ભારતમાં રાત્રિ હોવાથી અદૃશ્ય."),
            maharashtraVisibilityDetail = LocalizedText("NOT visible in Maharashtra.", "महाराष्ट्रात अदृश्य.", "महाराष्ट्र में अदृश्य।", "મહારાષ્ટ્રમાં અદૃશ્ય."),
            sutakApplicableInIndia = false,
            sutakInfo = LocalizedText("Not applicable in India.", "भारतात वेध किंवा सुतक लागू नाही.", "भारत में सूतक मान्य नहीं है।", "ભારતમાં સૂતક લાગુ નથી."),
            regionalNote = LocalizedText("Occurs after sunset in IST; zero observational impact in India.", "भारतीय प्रमाणवेळेनुसार रात्री घडत असल्याने भारतात परिणाम नाही.", "भारतीय समयानुसार रात्रि में घटित होने के कारण भारत में अमान्य।", "ભારતીય સમય મુજબ રાત્રે હોવાથી ભારતમાં લાગુ નથી."),
            sourceRef = "NASA Eclipse Web Site (GSFC)"
        ),
        EclipseEvent(
            id = "lunar_partial_2026_08_28",
            dateIso = "2026-08-28",
            kind = EclipseKind.LUNAR_PARTIAL,
            title = LocalizedText("Partial Lunar Eclipse", "खंडग्रास चंद्रग्रहण", "आंशिक चंद्र ग्रहण", "ખંડગ્રાસ ચંદ્રગ્રહણ"),
            startTimeIst = "08:03 AM IST (Umbral)",
            maxTimeIst = "09:42 AM IST",
            endTimeIst = "11:22 AM IST",
            visibleGlobally = LocalizedText("Americas, Europe, Africa, and Eastern Pacific.", "अमेरिका, युरोप आणि आफ्रिका खंड.", "अमेरिका, यूरोप और अफ्रीका।", "અમેરિકા, યુરોપ અને આફ્રિકા."),
            visibleInIndia = false,
            indiaVisibilityDetail = LocalizedText("NOT visible in India (occurs during daytime in India).", "भारतात दिवस असल्याने कोठेही दृश्यमान नाही.", "भारत में दिन होने के कारण अदृश्य।", "ભારતમાં દિવસ હોવાથી અદૃશ્ય."),
            maharashtraVisibilityDetail = LocalizedText("NOT visible in Maharashtra.", "महाराष्ट्रात अदृश्य.", "महाराष्ट्र में अदृश्य।", "મહારાષ્ટ્રમાં અદૃશ્ય."),
            sutakApplicableInIndia = false,
            sutakInfo = LocalizedText("Not applicable in India; Raksha Bandhan rituals proceed unaffected.", "भारतात सुतक लागू नाही; रक्षाबंधन विधींवर कोणताही परिणाम नाही.", "भारत में सूतक मान्य नहीं; रक्षाबंधन पर्व पूर्णतः निर्बाध है।", "ભારતમાં સૂતક લાગુ નથી; રક્ષાબંધન વિધિ નિર્બાધ છે."),
            regionalNote = LocalizedText("Deep partial eclipse (93% magnitude) visible only in the Western Hemisphere.", "हे ग्रहण केवळ पश्चिम गोलार्धात दिसणार आहे.", "यह केवल पश्चिमी गोलार्ध में दिखाई देगा।", "આ માત્ર પશ્ચિમી ગોળાર્ધમાં જ દેખાશે."),
            sourceRef = "NASA Eclipse Web Site (GSFC)"
        ),
        EclipseEvent(
            id = "lunar_penumbral_2027_02_20",
            dateIso = "2027-02-20",
            kind = EclipseKind.LUNAR_PENUMBRAL,
            title = LocalizedText("Penumbral Lunar Eclipse", "छायाकल्प चंद्रग्रहण", "उपच्छाया चंद्र ग्रहण", "છાયાકલ્પ ચંદ્રગ્રહણ"),
            startTimeIst = "02:42 AM IST (21 Feb)",
            maxTimeIst = "04:42 AM IST (21 Feb)",
            endTimeIst = "06:43 AM IST (21 Feb)",
            visibleGlobally = LocalizedText("Americas, Europe, Africa, and Western/Central Asia including India.", "अमेरिका, युरोप, आफ्रिका आणि भारत.", "अमेरिका, यूरोप, अफ्रीका तथा भारत।", "અમેરિકા, યુરોપ, આફ્રિકા અને ભારત."),
            visibleInIndia = true,
            indiaVisibilityDetail = LocalizedText("Subtle penumbral shading visible in pre-dawn sky across India.", "भारतात पहाटेच्या आकाशात सौम्य छायाकल्प ग्रहण.", "भारत में भोर के समय उपच्छाया चंद्र ग्रहण।", "ભારતમાં વહેલી સવારે ઉપચ્છાયા ચંદ્રગ્રહણ."),
            maharashtraVisibilityDetail = LocalizedText("Visible as subtle dimming before moonset across Maharashtra.", "महाराष्ट्रात चंद्रास्तापूर्वी सौम्य छायाकल्प स्थिती.", "महाराष्ट्र में चंद्रास्त से पूर्व उपच्छाया दृश्य।", "મહારાષ્ટ્રમાં ચંદ્રાસ્ત પહેલાં હળવું છાયાગ્રહણ."),
            sutakApplicableInIndia = false,
            sutakInfo = LocalizedText("Per traditional Panchang rules, Penumbral (Chhayakalpa) eclipses do NOT carry Sutak restrictions.", "पारंपरिक पंचांगानुसार छायाकल्प ग्रहणाचे वेध-सुतक पाळले जात नाही.", "शास्त्रानुसार उपच्छाया ग्रहण में सूतक मान्य नहीं होता।", "શાસ્ત્રો મુજબ ઉપચ્છાયા ગ્રહણમાં સૂતક લાગુ પડતું નથી."),
            regionalNote = LocalizedText("Barely noticeable to the naked eye; astronomical interest only.", "उघड्या डोळ्यांनी बदल अत्यल्प जाणवतो.", "नग्न आँखों से परिवर्तन अत्यंत सूक्ष्म दिखता है।", "નરી આંખે ફેરફાર ખૂબ જ સૂક્ષ્મ દેખાય છે."),
            sourceRef = "NASA Eclipse Web Site (GSFC)"
        ),
        EclipseEvent(
            id = "solar_total_2027_08_02",
            dateIso = "2027-08-02",
            kind = EclipseKind.SOLAR_TOTAL,
            title = LocalizedText("Total Solar Eclipse (Partial in India)", "सूर्यग्रहण (भारतात खंडग्रास)", "सूर्य ग्रहण (भारत में आंशिक)", "સૂર્યગ્રહણ (ભારતમાં ખંડગ્રાસ)"),
            startTimeIst = "03:34 PM IST (India Partial)",
            maxTimeIst = "04:45 PM IST (Approx)",
            endTimeIst = "05:53 PM IST",
            visibleGlobally = LocalizedText("Totality across Spain, North Africa, Egypt, Saudi Arabia; Partial across India.", "स्पेन, इजिप्त, सौदी अरेबियात खग्रास तर भारतात खंडग्रास स्वरूपात.", "स्पेन, मिस्र, सऊदी अरब में पूर्ण तथा भारत में आंशिक सूर्य ग्रहण।", "સ્પેન, ઇજિપ્ત, સાઉદી અરેબિયામાં ખગ્રાસ અને ભારતમાં ખંડગ્રાસ."),
            visibleInIndia = true,
            indiaVisibilityDetail = LocalizedText("Visible as a Partial Solar Eclipse in the late afternoon across most of India (stronger in West & Northwest India).", "भारतात दुपारनंतर खंडग्रास स्वरूपात दृश्यमान (पश्चिम व वायव्य भारतात अधिक स्पष्ट).", "भारत के अधिकांश भागों में अपराह्न में आंशिक रूप से दृश्यमान।", "ભારતના મોટાભાગના વિસ્તારોમાં બપોર પછી ખંડગ્રાસ રૂપે દૃશ્યમાન."),
            maharashtraVisibilityDetail = LocalizedText("Partial eclipse visible in Maharashtra during late afternoon (never view without certified ISO 12312-2 solar glasses).", "महाराष्ट्रात दुपारनंतर खंडग्रास दर्शन (प्रमाणित सोलर फिल्टरशिवाय पाहू नये).", "महाराष्ट्र में अपराह्न में आंशिक दृश्यमान (सोलर ग्लास का उपयोग करें)।", "મહારાષ્ટ્ર અને ગુજરાતમાં બપોર પછી ખંડગ્રાસ દૃશ્યમાન."),
            sutakApplicableInIndia = true,
            sutakInfo = LocalizedText("Traditional 12-hour solar Sutak applies in visible Indian regions prior to local eclipse start.", "दृश्यमान भागात ग्रहण स्पर्शापूर्वी १२ तास आधी वेध-सुतक नियम लागू.", "दृश्यमान क्षेत्रों में ग्रहण आरंभ से 12 घंटे पूर्व सूतक।", "દૃશ્યમાન વિસ્તારોમાં ગ્રહણ શરૂ થવાના 12 કલાક પહેલાં સૂતક."),
            regionalNote = LocalizedText("Always use certified solar viewing filters; never look directly at the Sun.", "सूर्यग्रहण कधीही उघड्या डोळ्यांनी पाहू नये.", "सूर्य ग्रहण को कभी नग्न आँखों से न देखें।", "સૂર્યગ્રહણ ક્યારેય નરી આંખે ન જુઓ."),
            sourceRef = "NASA Eclipse Web Site (GSFC)"
        )
    )

    // Official Government Holidays 2026 (strictly separating Gazetted Public vs Restricted/Optional)
    val governmentHolidays: List<GovernmentHoliday> = listOf(
        GovernmentHoliday("rep_day_2026", "2026-01-26", listOf("ALL"), LocalizedText("Republic Day", "प्रजासत्ताक दिन", "गणतंत्र दिवस", "પ્રજાસત્તાક દિન"), LocalizedText("National gazetted holiday commemorating the Constitution of India (1950).", "भारतीय संविधान अमलात आल्याचा राष्ट्रीय सण.", "भारतीय संविधान लागू होने का राष्ट्रीय पर्व।", "ભારતીય બંધારણ અમલમાં આવ્યાનો રાષ્ટ્રીય તહેવાર."), HolidayCategory.NATIONAL, true, "Govt of India / MH Gazette 2026"),
        GovernmentHoliday("shivaji_mh_2026", "2026-02-19", listOf("MH"), LocalizedText("Chhatrapati Shivaji Maharaj Jayanti", "छत्रपती शिवाजी महाराज जयंती", "छत्रपति शिवाजी महाराज जयंती", "છત્રપતિ શિવાજી મહારાજ જયંતિ"), LocalizedText("Official Maharashtra State Public & Bank Holiday.", "महाराष्ट्र शासनाची अधिकृत सार्वजनिक व बँक सुट्टी.", "महाराष्ट्र राज्य का आधिकारिक सार्वजनिक अवकाश।", "મહારાષ્ટ્ર રાજ્યની સત્તાવાર જાહેર રજા."), HolidayCategory.MAHARASHTRA_GOVT, true, "Maharashtra GAD Notification 2026"),
        GovernmentHoliday("mahashivratri_2026", "2026-02-15", listOf("MH", "GJ", "UP", "MP", "KA", "TG"), LocalizedText("Maha Shivratri", "महाशिवरात्री", "महाशिवरात्रि", "મહાશિવરાત્રી"), LocalizedText("Gazetted public holiday (falls on Sunday in 2026).", "राजपत्रित सार्वजनिक सुट्टी (२०२६ मध्ये रविवारी).", "राजपत्रित सार्वजनिक अवकाश।", "જાહેર રજા."), HolidayCategory.PUBLIC, true, "Maharashtra GAD / State Gazette 2026"),
        GovernmentHoliday("holi_2nd_2026", "2026-03-04", listOf("ALL"), LocalizedText("Holi (Second Day / Dhulivandan)", "होळी (धूलिवंदन)", "होली (धुलेंडी)", "ધૂળેટી"), LocalizedText("Gazetted Central & State Government Public Holiday.", "केंद्र व राज्य शासनाची सार्वजनिक सुट्टी.", "केंद्र एवं राज्य सरकार का सार्वजनिक अवकाश।", "કેન્દ્ર અને રાજ્ય સરકારની જાહેર રજા."), HolidayCategory.CENTRAL_GOVT, true, "Govt of India / MH Gazette 2026"),
        GovernmentHoliday("gudi_padwa_mh_2026", "2026-03-19", listOf("MH", "KA", "TG"), LocalizedText("Gudi Padwa / Ugadi", "गुढीपाडवा", "गुड़ी पड़वा", "ગુડી પડવો"), LocalizedText("Maharashtra State Public & Bank Holiday.", "महाराष्ट्र शासन सार्वजनिक व बँक सुट्टी.", "महाराष्ट्र राज्य सार्वजनिक अवकाश।", "મહારાષ્ટ્ર રાજ્ય જાહેર રજા."), HolidayCategory.MAHARASHTRA_GOVT, true, "Maharashtra GAD Gazette 2026"),
        GovernmentHoliday("eid_ul_fitr_2026", "2026-03-21", listOf("ALL"), LocalizedText("Id-ul-Fitr (Ramzan Eid)", "रमजान ईद (ईद-उल-फितर)", "ईद-उल-फितर", "રમઝાન ઈદ"), LocalizedText("Gazetted Public Holiday (subject to lunar sighting).", "सार्वजनिक सुट्टी (चंद्रदर्शनानुसार बदल शक्य).", "सार्वजनिक अवकाश (चाँद दिखने पर आधारित)।", "જાહેર રજા (ચંદ્રદર્શન મુજબ)."), HolidayCategory.CENTRAL_GOVT, true, "Govt of India Gazette 2026"),
        GovernmentHoliday("ram_navami_hol_2026", "2026-03-26", listOf("MH", "GJ", "UP", "MP", "RJ", "DL"), LocalizedText("Shri Ram Navami", "श्रीराम नवमी", "राम नवमी", "રામ નવમી"), LocalizedText("Gazetted State & Bank Public Holiday.", "सार्वजनिक व बँक सुट्टी.", "सार्वजनिक एवं बैंक अवकाश।", "જાહેર અને બેંક રજા."), HolidayCategory.PUBLIC, true, "Maharashtra GAD / RBI 2026"),
        GovernmentHoliday("mahavir_jayanti_2026", "2026-03-31", listOf("ALL"), LocalizedText("Mahavir Jayanti", "महावीर जयंती", "महावीर जयंती", "મહાવીર જયંતિ"), LocalizedText("Central & State Government Gazetted Holiday.", "केंद्र व राज्य शासन सार्वजनिक सुट्टी.", "केंद्र एवं राज्य सार्वजनिक अवकाश।", "કેન્દ્ર અને રાજ્ય જાહેર રજા."), HolidayCategory.CENTRAL_GOVT, true, "Govt of India Gazette 2026"),
        GovernmentHoliday("good_friday_2026", "2026-04-03", listOf("ALL"), LocalizedText("Good Friday", "गुड फ्रायडे", "गुड फ्राइडे", "ગુડ ફ્રાઈડે"), LocalizedText("Central & State Government Public Holiday.", "केंद्र व राज्य शासन सार्वजनिक सुट्टी.", "केंद्र एवं राज्य सार्वजनिक अवकाश।", "જાહેર રજા."), HolidayCategory.CENTRAL_GOVT, true, "Govt of India Gazette 2026"),
        GovernmentHoliday("ambedkar_jayanti_2026", "2026-04-14", listOf("ALL"), LocalizedText("Dr. Babasaheb Ambedkar Jayanti", "डॉ. बाबासाहेब आंबेडकर जयंती", "डॉ. भीमराव आंबेडकर जयंती", "ડૉ. બાબાસાહેબ આંબેડકર જયંતિ"), LocalizedText("Gazetted Public & Bank Holiday honoring the chief architect of India's Constitution.", "भारतीय संविधानाचे शिल्पकार डॉ. बाबासाहेब आंबेडकर जयंती निमित्त सार्वजनिक सुट्टी.", "संविधान निर्माता डॉ. आंबेडकर जयंती पर सार्वजनिक अवकाश।", "બંધારણના ઘડવૈયા ડૉ. આંબેડકર જયંતિની જાહેર રજા."), HolidayCategory.PUBLIC, true, "Govt of India / MH Gazette 2026"),
        GovernmentHoliday("maharashtra_day_2026", "2026-05-01", listOf("MH", "GJ", "KA", "TN", "WB"), LocalizedText("Maharashtra Day / Gujarat Day", "महाराष्ट्र दिन व कामगार दिन", "महाराष्ट्र / गुजरात दिवस", "ગુજરાત સ્થાપના દિન"), LocalizedText("State Formation Day (1 May 1960) & International Labour Day — Public & Bank Holiday.", "१ मे १९६० राज्य स्थापना दिन; सार्वजनिक व बँक सुट्टी.", "राज्य स्थापना एवं श्रम दिवस पर सार्वजनिक अवकाश।", "૧ મે ૧૯૬૦ રાજ્ય સ્થાપના દિન; જાહેર અને બેંક રજા."), HolidayCategory.MAHARASHTRA_GOVT, true, "Maharashtra & Gujarat Gazette 2026"),
        GovernmentHoliday("buddha_purnima_2026", "2026-05-01", listOf("ALL"), LocalizedText("Buddha Purnima", "बुद्ध पौर्णिमा", "बुद्ध पूर्णिमा", "બુદ્ધ પૂર્ણિમા"), LocalizedText("Gazetted Central & State Public Holiday.", "केंद्र व राज्य शासन सार्वजनिक सुट्टी.", "सार्वजनिक अवकाश।", "જાહેર રજા."), HolidayCategory.CENTRAL_GOVT, true, "Govt of India Gazette 2026"),
        GovernmentHoliday("bakri_eid_2026", "2026-05-27", listOf("ALL"), LocalizedText("Id-ul-Zuha (Bakri Eid)", "बकरी ईद (ईद-उल-अझा)", "बकरीद (ईद-उल-जुहा)", "બકરી ઈદ"), LocalizedText("Gazetted Public Holiday (subject to moon sighting).", "सार्वजनिक सुट्टी.", "सार्वजनिक अवकाश।", "જાહેર રજા."), HolidayCategory.CENTRAL_GOVT, true, "Govt of India Gazette 2026"),
        GovernmentHoliday("muharram_2026", "2026-06-26", listOf("ALL"), LocalizedText("Muharram", "मोहरम", "मुहर्रम", "મોહરમ"), LocalizedText("Gazetted Public Holiday.", "सार्वजनिक सुट्टी.", "सार्वजनिक अवकाश।", "જાહેર રજા."), HolidayCategory.CENTRAL_GOVT, true, "Govt of India Gazette 2026"),
        GovernmentHoliday("ind_day_2026", "2026-08-15", listOf("ALL"), LocalizedText("Independence Day", "स्वातंत्र्य दिन", "स्वतंत्रता दिवस", "સ્વાતંત્ર્ય દિન"), LocalizedText("National Gazetted Holiday celebrating India's Independence (1947).", "भारतीय स्वातंत्र्य दिन (१५ ऑगस्ट १९४७) — राष्ट्रीय सुट्टी.", "भारत का राष्ट्रीय स्वतंत्रता पर्व।", "ભારતનો રાષ્ટ્રીય સ્વાતંત્ર્ય પર્વ."), HolidayCategory.NATIONAL, true, "Govt of India Gazette 2026"),
        GovernmentHoliday("parsi_new_year_2026", "2026-08-15", listOf("MH", "GJ"), LocalizedText("Parsi New Year (Pateti)", "पारशी नववर्ष दिन (पतेती)", "पारसी नववर्ष (पतेती)", "પારસી નવું વર્ષ (પતેતી)"), LocalizedText("Maharashtra & Gujarat State Holiday.", "महाराष्ट्र व गुजरात राज्य सुट्टी.", "महाराष्ट्र व गुजरात राज्य अवकाश।", "મહારાષ્ટ્ર અને ગુજરાત રાજ્ય રજા."), HolidayCategory.MAHARASHTRA_GOVT, true, "Maharashtra GAD Gazette 2026"),
        GovernmentHoliday("rakhi_rh_2026", "2026-08-28", listOf("ALL"), LocalizedText("Raksha Bandhan (Restricted Holiday)", "रक्षाबंधन (ऐच्छिक सुट्टी)", "रक्षाबंधन (प्रतिबंधित अवकाश)", "રક્ષાબંધન (મરજિયાત રજા)"), LocalizedText("Central Government Restricted / Optional Holiday (not a mandatory all-India public holiday).", "केंद्र शासनाची ऐच्छिक (पर्यायी) सुट्टी.", "केंद्र सरकार का प्रतिबंधित (ऐच्छिक) अवकाश।", "કેન્દ્ર સરકારની મરજિયાત રજા."), HolidayCategory.RESTRICTED, false, "DoPT Restricted Holiday List 2026"),
        GovernmentHoliday("ganesh_mh_2026", "2026-09-14", listOf("MH", "GJ", "KA", "TG"), LocalizedText("Ganesh Chaturthi", "गणेश चतुर्थी", "गणेश चतुर्थी", "ગણેશ ચતુર્થી"), LocalizedText("Maharashtra & Regional State Public & Bank Holiday.", "महाराष्ट्र शासन सार्वजनिक व बँक सुट्टी.", "महाराष्ट्र राज्य सार्वजनिक अवकाश।", "જાહેર અને બેંક રજા."), HolidayCategory.MAHARASHTRA_GOVT, true, "Maharashtra GAD / RBI 2026"),
        GovernmentHoliday("gandhi_jayanti_2026", "2026-10-02", listOf("ALL"), LocalizedText("Mahatma Gandhi Jayanti", "महात्मा गांधी जयंती", "महात्मा गांधी जयंती", "મહાત્મા ગાંધી જયંતિ"), LocalizedText("National Gazetted Public & Bank Holiday.", "राष्ट्रीय सार्वजनिक व बँक सुट्टी.", "राष्ट्रीय सार्वजनिक अवकाश।", "રાષ્ટ્રીય જાહેર રજા."), HolidayCategory.NATIONAL, true, "Govt of India Gazette 2026"),
        GovernmentHoliday("dussehra_hol_2026", "2026-10-20", listOf("ALL"), LocalizedText("Dussehra (Vijayadashami)", "दसरा (विजयादशमी)", "दशहरा (विजयादशमी)", "દશેરા (વિજયાદશમી)"), LocalizedText("Central & State Government Public Holiday.", "केंद्र व राज्य शासन सार्वजनिक सुट्टी.", "सार्वजनिक अवकाश।", "જાહેર રજા."), HolidayCategory.CENTRAL_GOVT, true, "Govt of India / MH Gazette 2026"),
        GovernmentHoliday("diwali_hol_2026", "2026-11-08", listOf("ALL"), LocalizedText("Diwali (Lakshmi Pujan)", "दिवाळी (लक्ष्मीपूजन)", "दीपावली", "દિવાળી"), LocalizedText("Gazetted Public & Bank Holiday.", "सार्वजनिक व बँक सुट्टी.", "सार्वजनिक अवकाश।", "જાહેર રજા."), HolidayCategory.CENTRAL_GOVT, true, "Govt of India / MH Gazette 2026"),
        GovernmentHoliday("bali_mh_2026", "2026-11-10", listOf("MH", "GJ"), LocalizedText("Diwali Padwa / Gujarati New Year", "दिवाळी पाडवा (बलिप्रतिपदा)", "गोवर्धन पूजा / बलि प्रतिपदा", "ગુજરાતી નૂતન વર્ષ (બેસતું વર્ષ)"), LocalizedText("Maharashtra & Gujarat State Public & Bank Holiday.", "महाराष्ट्र व गुजरात शासन सार्वजनिक व बँक सुट्टी.", "महाराष्ट्र व गुजरात राज्य अवकाश।", "ગુજરાત અને મહારાષ્ટ્ર જાહેર અને બેંક રજા."), HolidayCategory.BANK, true, "Maharashtra & Gujarat GAD / RBI 2026"),
        GovernmentHoliday("guru_nanak_2026", "2026-11-24", listOf("ALL"), LocalizedText("Guru Nanak Jayanti", "गुरु नानक जयंती", "गुरु नानक जयंती", "ગુરુ નાનક જયંતિ"), LocalizedText("Central & State Gazetted Public Holiday.", "केंद्र व राज्य शासन सार्वजनिक सुट्टी.", "केंद्र एवं राज्य सार्वजनिक अवकाश।", "કેન્દ્ર અને રાજ્ય જાહેર રજા."), HolidayCategory.CENTRAL_GOVT, true, "Govt of India Gazette 2026"),
        GovernmentHoliday("christmas_2026", "2026-12-25", listOf("ALL"), LocalizedText("Christmas Day", "नाताळ (ख्रिसमस)", "क्रिसमस", "નાતાલ (ક્રિસમસ)"), LocalizedText("Central & State Gazetted Public & Bank Holiday.", "केंद्र व राज्य शासन सार्वजनिक व बँक सुट्टी.", "सार्वजनिक एवं बैंक अवकाश।", "જાહેર અને બેંક રજા."), HolidayCategory.CENTRAL_GOVT, true, "Govt of India Gazette 2026")
    )

    // Marriage Muhurat 2026-2027 (respecting Chaturmas July 25 – Nov 20, 2026 & Guru/Shukra Asta restrictions!)
    val marriageMuhurats: List<MarriageMuhuratEvent> = listOf(
        MarriageMuhuratEvent("vm_2026_02_05", "2026-02-05", "07:08 AM – 06:15 PM", LocalizedText("Uttara Phalguni", "उत्तरा फाल्गुनी", "उत्तरा फाल्गुनी", "ઉત્તરા ફાલ્ગુની"), LocalizedText("Magha Krishna Chaturthi", "माघ कृष्ण चतुर्थी", "फाल्गुन कृष्ण चतुर्थी", "મહા વદ ચોથ"), LocalizedText("Shukra Udaya confirmed (post early-Feb rise); Guru strong.", "शुक्र उदित व गुरुबळ अनुकूल.", "शुक्र उदय एवं गुरु अनुकूल।", "શુક્ર ઉદય અને ગુરુ અનુકૂળ."), LocalizedText("Confirm regional Lagna & Vadhu-Var Tara Bala with family priest.", "स्थानिक पंचांग व वधू-वर ताराबळ तपासून निश्चित करावे.", "स्थानीय पंचांग से लग्न व ताराबल की पुष्टि करें।", "સ્થાનિક પંચાંગ મુજબ લગ્ન-તારાબળ તપાસવું."), "Drik Panchang / Datar Panchang"),
        MarriageMuhuratEvent("vm_2026_02_10", "2026-02-10", "08:15 AM – 04:40 PM", LocalizedText("Anuradha", "अनुराधा", "अनुराधा", "અનુરાધા"), LocalizedText("Magha Krishna Navami", "माघ कृष्ण नवमी", "फाल्गुन कृष्ण नवमी", "મહા વદ નોમ"), LocalizedText("Favorable daytime Muhurat; Guru & Shukra unobstructed.", "गुरु व शुक्र अस्त नाही; दिवसाचा शुभ मुहूर्त.", "गुरु-शुक्र अनुकूल; शुभ दिवा मुहूर्त।", "ગુરુ-શુક્ર અનુકૂળ; દિવસનું શુભ મુહૂર્ત."), LocalizedText("Widely accepted across Maharashtra & North India.", "महाराष्ट्र व उत्तर भारतात मान्य मुहूर्त.", "महाराष्ट्र व उत्तर भारत में मान्य।", "મહારાષ્ટ્ર અને ગુજરાતમાં માન્ય."), "Drik Panchang"),
        MarriageMuhuratEvent("vm_2026_02_20", "2026-02-20", "06:58 AM – 01:45 PM", LocalizedText("Uttara Bhadrapada", "उत्तरा भाद्रपदा", "उत्तरभाद्रपदा", "ઉત્તરા ભાદ્રપદા"), LocalizedText("Phalguna Shukla Tritiya", "फाल्गुन शुक्ल तृतीया", "फाल्गुन शुक्ल तृतीया", "ફાગણ સુદ ત્રીજ"), LocalizedText("Auspicious Shukla Paksha Tritiya with Uttara Bhadrapada.", "शुक्ल पक्ष तृतीया व उत्तरा भाद्रपदा योग.", "शुक्ल पक्ष तृतीया का श्रेष्ठ योग।", "શુક્લ પક્ષ ત્રીજનો શુભ યોગ."), LocalizedText("Check local Rahu Kaal before ceremony Sankalp.", "संकल्पापूर्वी स्थानिक राहू काळ तपासावा.", "राहु काल का ध्यान रखें।", "રાહુ કાળ ધ્યાનમાં રાખવો."), "Drik Panchang"),
        MarriageMuhuratEvent("vm_2026_04_21", "2026-04-21", "09:10 AM – 05:30 PM", LocalizedText("Mrigashirsha", "मृगशीर्ष", "मृगशीर्षा", "મૃગશીર્ષ"), LocalizedText("Vaishakha Shukla Panchami", "वैशाख शुक्ल पंचमी", "वैशाख शुक्ल पंचमी", "વૈશાખ સુદ પાંચમ"), LocalizedText("Post-Kharmas Vaishakha peak wedding season; Guru & Shukra Udaya.", "खरमास समाप्तीनंतर वैशाख मासातील उत्तम मुहूर्त.", "वैशाख मास का श्रेष्ठ विवाह मुहूर्त।", "વૈશાખ માસનું શ્રેષ્ઠ લગ્ન મુહૂર્ત."), LocalizedText("Popular Abhijit & Goraj Muhurat available.", "अभिजित व गोरज मुहूर्त उपलब्ध.", "अभिजित व गोधूलि लग्न उपलब्ध।", "અભિજિત અને ગોધૂલિ મુહૂર્ત ઉપલબ્ધ."), "Drik Panchang"),
        MarriageMuhuratEvent("vm_2026_04_26", "2026-04-26", "06:12 AM – 12:45 PM", LocalizedText("Magha", "मघा", "मघा", "મઘા"), LocalizedText("Vaishakha Shukla Dashami", "वैशाख शुक्ल दशमी", "वैशाख शुक्ल दशमी", "વૈશાખ સુદ દશમ"), LocalizedText("Strong Shukla Paksha Dashami before Chaturmas.", "शुक्ल पक्ष दशमीचा अनुकूल विवाह योग.", "शुक्ल पक्ष दशमी का शुभ मुहूर्त।", "શુક્લ પક્ષ દશમનું શુભ મુહૂર્ત."), LocalizedText("Verify regional Gotra/Nakshatra rules.", "प्रादेशिक पंचांगानुसार खात्री करावी.", "क्षेत्रीय पंचांग से मिलान करें।", "પ્રાદેશિક પંચાંગ મુજબ તપાસવું."), "Drik Panchang"),
        MarriageMuhuratEvent("vm_2026_05_06", "2026-05-06", "07:05 AM – 02:20 PM", LocalizedText("Mula", "मूळ", "मूल", "મૂળ"), LocalizedText("Vaishakha Krishna Panchami", "वैशाख कृष्ण पंचमी", "ज्येष्ठ कृष्ण पंचमी", "વૈશાખ વદ પાંચમ"), LocalizedText("Guru & Shukra both active and bright.", "गुरु व शुक्र दोन्ही उदित.", "गुरु एवं शुक्र दोनों उदित।", "ગુરુ અને શુક્ર બંને ઉદિત."), LocalizedText("Note: Adhika Jyeshtha (May 17 – June 15, 2026) has NO marriage muhurats.", "टीप: अधिक ज्येष्ठ मास (१७ मे – १५ जून २०२६) मध्ये विवाह मुहूर्त नाहीत.", "नोट: अधिक ज्येष्ठ माह (17 मई – 15 जून 2026) में विवाह वर्जित हैं।", "નોંધ: અધિક જેઠ માસમાં લગ્ન મુહૂર્ત હોતા નથી."), "Rashtriya Panchang"),
        MarriageMuhuratEvent("vm_2026_06_22", "2026-06-22", "06:02 AM – 01:15 PM", LocalizedText("Uttara Phalguni", "उत्तरा फाल्गुनी", "उत्तरा फाल्गुनी", "ઉત્તરા ફાલ્ગુની"), LocalizedText("Nija Jyeshtha Shukla Saptami", "निज ज्येष्ठ शुक्ल सप्तमी", "ज्येष्ठ शुक्ल सप्तमी", "નિજ જેઠ સુદ સાતમ"), LocalizedText("Final summer window before Chaturmas starts on 25 July 2026.", "चातुर्मास (२५ जुलै २०२६) सुरू होण्यापूर्वीचा शुभ मुहूर्त.", "चातुर्मास से पूर्व ग्रीष्म ऋतु का प्रमुख मुहूर्त।", "ચાતુર્માસ પહેલાનું મુખ્ય લગ્ન મુહૂર્ત."), LocalizedText("Chaturmas (25 July – 20 Nov 2026): No Hindu marriage Muhurats during these 4 months.", "चातुर्मासात (२५ जुलै – २० नोव्हेंबर २०२६) विवाह कार्ये वर्ज्य असतात.", "चातुर्मास (25 जुलाई – 20 नवंबर 2026) में विवाह वर्जित हैं।", "ચાતુર્માસ દરમિયાન લગ્ન મુહૂર્ત વર્જ્ય છે."), "Drik Panchang"),
        MarriageMuhuratEvent("vm_2026_11_25", "2026-11-25", "06:48 AM – 04:15 PM", LocalizedText("Rohini", "रोहिणी", "रोहिणी", "રોહિણી"), LocalizedText("Kartik Krishna Dwitiya", "कार्तिक कृष्ण द्वितीया", "मार्गशीर्ष कृष्ण द्वितीया", "કારતક વદ બીજ"), LocalizedText("First major window after Tulsi Vivah & end of Chaturmas (Devutthani Ekadashi).", "तुळशी विवाह व चातुर्मास समाप्तीनंतरचा पहिला प्रमुख मुहूर्त.", "देवउठनी एकादशी के बाद शीतकालीन विवाह सत्र का शुभारंभ।", "દેવઉઠી એકાદશી પછી લગ્નસરાનો પ્રારંભ."), LocalizedText("Rohini Nakshatra is among the highest rated for Vivah Sanskar.", "रोहिणी नक्षत्र विवाहासाठी अत्यंत श्रेष्ठ मानले जाते.", "रोहिणी नक्षत्र विवाह संस्कार हेतु परम शुभ है।", "રોહિણી નક્ષત્ર લગ્ન માટે ઉત્તમ ગણાય છે."), "Drik Panchang"),
        MarriageMuhuratEvent("vm_2026_12_03", "2026-12-03", "07:02 AM – 03:50 PM", LocalizedText("Uttara Phalguni", "उत्तरा फाल्गुनी", "उत्तरा फाल्गुनी", "ઉત્તરા ફાલ્ગુની"), LocalizedText("Kartik Krishna Dashami", "कार्तिक कृष्ण दशमी", "मार्गशीर्ष कृष्ण दशमी", "કારતક વદ દશમ"), LocalizedText("Clear Guru & Shukra strength before Dhanurmas (Dec 16).", "धनुर्मास (१६ डिसेंबर) पूर्वीचा उत्तम विवाह मुहूर्त.", "धनुर्मास (खरमास) से पूर्व श्रेष्ठ मुहूर्त।", "ધનુર્માસ પહેલાનું શ્રેષ્ઠ મુહૂર્ત."), LocalizedText("Confirm regional Panchang Lagna Shuddhi.", "लग्नशुद्धीची खात्री स्थानिक पंचांगातून करावी.", "स्थानीय लग्न शुद्धि की पुष्टि अवश्य करें।", "લગ્નશુદ્ધિની ખાતરી કરવી."), "Drik Panchang"),
        MarriageMuhuratEvent("vm_2026_12_11", "2026-12-11", "08:30 AM – 05:10 PM", LocalizedText("Uttara Ashadha", "उत्तराषाढा", "उत्तराषाढ़ा", "ઉત્તરાષાઢા"), LocalizedText("Margashirsha Shukla Dwitiya", "मार्गशीर्ष शुक्ल द्वितीया", "मार्गशीर्ष शुक्ल द्वितीया", "માગશર સુદ બીજ"), LocalizedText("Auspicious Margashirsha Shukla Dwitiya prior to Dhanurmas.", "मार्गशीर्ष शुक्ल द्वितीयेचा शुभ मुहूर्त.", "मार्गशीर्ष शुक्ल द्वितीया का पावन योग।", "માગશર સુદ બીજનો શુભ યોગ."), LocalizedText("Note: Dhanurmas (16 Dec 2026 – 14 Jan 2027) pauses marriage Muhurats in North/West traditions.", "टीप: धनुर्मासात (१६ डिसेंबर – १४ जानेवारी) उत्तर-पश्चिम परंपरेत विवाह टाळले जातात.", "नोट: खरमास (16 दिसंबर – 14 जनवरी) में विवाह वर्जित हैं।", "નોંધ: કમુરતા (16 ડિસેમ્બર – 14 જાન્યુઆરી) માં લગ્ન મુહૂર્ત નથી."), "Drik Panchang"),
        MarriageMuhuratEvent("vm_2027_01_21", "2027-01-21", "07:10 AM – 04:20 PM", LocalizedText("Rohini", "रोहिणी", "रोहिणी", "રોહિણી"), LocalizedText("Pausha Shukla Chaturdashi", "पौष शुक्ल चतुर्दशी", "पौष शुक्ल चतुर्दशी", "પોષ સુદ ચૌદશ"), LocalizedText("Post-Makar Sankranti Uttarayan window with Rohini Nakshatra.", "मकर संक्रांतीनंतर उत्तरायणातील शुभ रोहिणी मुहूर्त.", "मकर संक्रांति के बाद उत्तरायण का प्रथम श्रेष्ठ मुहूर्त।", "ઉત્તરાયણ પછીનું પ્રથમ શુભ રોહિણી મુહૂર્ત."), LocalizedText("Confirm local Tara Bala before booking.", "मुहूर्त निश्चित करण्यापूर्वी ताराबळ तपासावे.", "स्थानीय ज्योतिषी से पुष्टि करें।", "સ્થાનિક જ્યોતિષી પાસે તપાસો."), "Drik Panchang")
    )

    fun festivalsOnDate(dateIso: String): List<FestivalEvent> =
        festivals.filter { it.dateIso == dateIso }

    fun holidaysOnDate(dateIso: String, stateCode: String): List<GovernmentHoliday> =
        governmentHolidays.filter {
            it.dateIso == dateIso && ("ALL" in it.stateCodes || stateCode in it.stateCodes)
        }

    fun nextUpcomingFestival(fromDateIso: String): FestivalEvent? =
        festivals.filter { it.dateIso >= fromDateIso }.minByOrNull { it.dateIso }
}
