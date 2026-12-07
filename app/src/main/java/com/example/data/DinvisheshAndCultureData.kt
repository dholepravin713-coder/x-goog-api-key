package com.example.data

import com.example.model.ArticleCategory
import com.example.model.DailyQuote
import com.example.model.DailyQuizQuestion
import com.example.model.DinvisheshEntry
import com.example.model.DinvisheshType
import com.example.model.HeritageArticle
import com.example.model.LocalizedText
import com.example.model.RashiInfo

object DinvisheshAndCultureData {

    val dailyQuotes: List<DailyQuote> = listOf(
        DailyQuote(
            LocalizedText("Time is the greatest teacher; honor each morning with discipline and gratitude.", "काळ हाच सर्वश्रेष्ठ गुरू आहे; प्रत्येक सकाळची सुरुवात शिस्त आणि कृतज्ञतेने करा.", "समय सबसे बड़ा गुरु है; हर प्रातःकाल का स्वागत अनुशासन और कृतज्ञता से करें।", "સમય સૌથી મોટો ગુરુ છે; દરેક સવારની શરૂઆત શિસ્ત અને કૃતજ્ઞતાથી કરો."),
            LocalizedText("Kaalyogi Subhashita", "कालयोगी सुविचार", "कालयोगी सुविचार", "કાલયોગી સુવિચાર")
        ),
        DailyQuote(
            LocalizedText("Knowledge gives humility; from humility comes worthiness.", "विद्या विनयेन शोभते — विद्येमुळे विनय येतो आणि विनयातून पात्रता घडते.", "विद्या ददाति विनयं — ज्ञान से विनम्रता और विनम्रता से योग्यता आती है।", "વિદ્યા વિનયેન શોભતે — જ્ઞાનથી વિનય અને વિનયથી યોગ્યતા આવે છે."),
            LocalizedText("Hitopadesha", "हितोपदेश", "हितोपदेश", "હિતોપદેશ")
        ),
        DailyQuote(
            LocalizedText("Steady effort each day transforms ordinary routines into lifelong mastery.", "दररोजचे सातत्यपूर्ण प्रयत्न सामान्य सवयींना असामान्य यशात रूपांतरित करतात.", "प्रतिदिन का निरंतर प्रयास सामान्य दिनचर्या को महान सफलता में बदल देता है।", "દરરોજનો સતત પ્રયાસ સામાન્ય દિનચર્યાને મહાન સફળતામાં બદલી નાખે છે."),
            LocalizedText("Vedic Wisdom", "भारतीय विचारधन", "भारतीय चिंतन", "ભારતીય વિચારધન")
        ),
        DailyQuote(
            LocalizedText("Protect nature, water, and heritage — they are our shared ancestral wealth.", "निसर्ग, पाणी आणि संस्कृतीचे रक्षण करणे हेच आपले परम कर्तव्य आहे.", "प्रकृति, जल और संस्कृति का संरक्षण ही हमारी सच्ची धरोहर है।", "પ્રકૃતિ, પાણી અને સંસ્કૃતિનું રક્ષણ જ આપણી સાચી ધરોહર છે."),
            LocalizedText("Kaalyogi Editorial", "कालयोगी संदेश", "कालयोगी संदेश", "કાલયોગી સંદેશ")
        )
    )

    // Fact-checked Competitive Examination Dinvishesh (MPSC, UPSC, SSC, Railway, Banking, Police Bharti, TET, CTET)
    val dinvisheshEntries: List<DinvisheshEntry> = listOf(
        DinvisheshEntry(
            id = "dv_01_03", monthDay = "01-03", yearOfEvent = 1831, type = DinvisheshType.BIRTH_ANNIVERSARY,
            title = LocalizedText("Savitribai Phule Birth Anniversary (Balika Din)", "क्रांतीज्योती सावित्रीबाई फुले जयंती (बालिका दिन)", "सावित्रीबाई फुले जयंती", "સાવિત્રીબાઈ ફુલે જયંતિ"),
            explanation = LocalizedText("Born on 3 January 1831 at Naigaon (Satara). India's first female teacher who co-founded the first girls' school in Pune in 1848 with Mahatma Jyotirao Phule.", "३ जानेवारी १८३१ रोजी नायगाव (सातारा) येथे जन्म. भारतातील पहिल्या महिला शिक्षिका; १८४८ मध्ये पुण्यात भिडे वाड्यात पहिली मुलींची शाळा सुरू केली.", "3 जनवरी 1831 को नायगांव (सतारा) में जन्म। भारत की प्रथम महिला शिक्षिका जिन्होंने 1848 में पुणे में प्रथम बालिका विद्यालय की स्थापना की।", "૩ જાન્યુઆરી ૧૮૩૧ના રોજ જન્મ. ભારતના પ્રથમ મહિલા શિક્ષિકા જેમણે ૧૮૪૮માં પુણેમાં પ્રથમ કન્યાશાળા શરૂ કરી."),
            examImportance = LocalizedText("Frequently asked in MPSC, Police Bharti & TET: 3 Jan is observed as Balika Din in Maharashtra; literary works include Kavyaphule (1854).", "MPSC, पोलीस भरती व TET साठी अत्यंत महत्त्वाचे: ३ जानेवारी 'बालिका दिन'; काव्यफुले (१८५४) व बावनकशी सुबोध रत्नाकर.", "MPSC व UPSC में सामाजिक सुधार आंदोलन व 'काव्यफुले' रचना पर प्रश्न पूछे जाते हैं।", "સ્પર્ધાત્મક પરીક્ષામાં ભારતીય સામાજિક સુધારણા આંદોલન માટે અત્યંત મહત્વપૂર્ણ."),
            subject = LocalizedText("Maharashtra & Social Reform History", "महाराष्ट्राचा इतिहास व समाजसुधारक", "आधुनिक इतिहास व समाज सुधार", "આધુનિક ભારતનો ઇતિહાસ"),
            examTags = listOf("MPSC", "UPSC", "TET", "Police Bharti"),
            sourceRef = "Maharashtra State Bureau of Textbook Production / PIB"
        ),
        DinvisheshEntry(
            id = "dv_01_12", monthDay = "01-12", yearOfEvent = 1863, type = DinvisheshType.BIRTH_ANNIVERSARY,
            title = LocalizedText("National Youth Day – Swami Vivekananda Jayanti", "राष्ट्रीय युवा दिन – स्वामी विवेकानंद जयंती", "राष्ट्रीय युवा दिवस – स्वामी विवेकानंद जयंती", "રાષ્ટ્રીય યુવા દિન – સ્વામી વિવેકાનંદ જયંતિ"),
            explanation = LocalizedText("Born on 12 January 1863 in Kolkata. Represented Hinduism at the 1893 World Parliament of Religions in Chicago and founded the Ramakrishna Mission (1897).", "१२ जानेवारी १८६३ रोजी कोलकाता येथे जन्म. १८९३ शिकागो धर्मपरिषद गाजवली व १८९७ मध्ये रामकृष्ण मिशनची स्थापना केली.", "12 जनवरी 1863 को जन्म। 1893 में शिकागो विश्व धर्म संसद में ऐतिहासिक भाषण व 1897 में रामकृष्ण मिशन की स्थापना।", "૧૨ જાન્યુઆરી ૧૮૬૩ના રોજ જન્મ. ૧૮૯૩ શિકાગો ધર્મપરિષદ અને ૧૮૯૭માં રામકૃષ્ણ મિશનની સ્થાપના."),
            examImportance = LocalizedText("Declared National Youth Day by Govt of India in 1984 (observed annually since 1985).", "भारत सरकारने १९८४ मध्ये राष्ट्रीय युवा दिन घोषित केला (१९८५ पासून साजरा).", "भारत सरकार ने 1984 में इसे राष्ट्रीय युवा दिवस घोषित किया।", "ભારત સરકારે ૧૯૮૪માં રાષ્ટ્રીય યુવા દિન જાહેર કર્યો."),
            subject = LocalizedText("Modern History & GK", "आधुनिक इतिहास व सामान्य ज्ञान", "आधुनिक इतिहास व सामान्य ज्ञान", "આધુનિક ઇતિહાસ અને સામાન્ય જ્ઞાન"),
            examTags = listOf("UPSC", "MPSC", "SSC", "Railway"),
            sourceRef = "Ministry of Youth Affairs / PIB"
        ),
        DinvisheshEntry(
            id = "dv_01_25", monthDay = "01-25", yearOfEvent = 1950, type = DinvisheshType.NATIONAL_INTERNATIONAL_DAY,
            title = LocalizedText("National Voters' Day", "राष्ट्रीय मतदार दिन", "राष्ट्रीय मतदाता दिवस", "રાષ્ટ્રીય મતદાતા દિવસ"),
            explanation = LocalizedText("Marks the foundation of the Election Commission of India on 25 January 1950 under Article 324 of the Constitution.", "२५ जानेवारी १९५० रोजी भारतीय निवडणूक आयोगाची (कलम ३२४) स्थापना झाली. २०११ पासून राष्ट्रीय मतदार दिन साजरा होतो.", "25 जनवरी 1950 को भारत निर्वाचन आयोग (अनुच्छेद 324) की स्थापना के उपलक्ष्य में 2011 से मनाया जाता है।", "૨૫ જાન્યુઆરી ૧૯૫૦ના રોજ ભારતીય ચૂંટણી પંચ (અનુચ્છેદ ૩૨૪) ની સ્થાપના થઈ."),
            examImportance = LocalizedText("High-yield Polity topic: Article 324, 61st Constitutional Amendment (1988) reduced voting age from 21 to 18.", "राज्यशास्त्र महत्त्वाचे: कलम ३२४, ६१ वी घटनादुरुस्ती (१९८८) ने मतदानाचे वय २१ वरून १८ वर्षे केले.", "राजव्यवस्था: अनुच्छेद 324 एवं 61वां संविधान संशोधन (मतदान आयु 21 से 18 वर्ष)।", "બંધારણ: અનુચ્છેદ ૩૨૪ અને ૬૧મો બંધારણીય સુધારો (મતદાન વય ૧૮ વર્ષ)."),
            subject = LocalizedText("Indian Polity", "भारतीय राज्यघटना", "भारतीय राजव्यवस्था", "ભારતીય બંધારણ"),
            examTags = listOf("UPSC", "MPSC", "SSC", "Banking"),
            sourceRef = "Election Commission of India"
        ),
        DinvisheshEntry(
            id = "dv_02_28", monthDay = "02-28", yearOfEvent = 1928, type = DinvisheshType.NATIONAL_INTERNATIONAL_DAY,
            title = LocalizedText("National Science Day (Raman Effect)", "राष्ट्रीय विज्ञान दिन (रमण परिणाम)", "राष्ट्रीय विज्ञान दिवस (रमन प्रभाव)", "રાષ્ટ્રીય વિજ્ઞાન દિવસ (રમન અસર)"),
            explanation = LocalizedText("Commemorates Sir C. V. Raman's discovery of the Raman Effect on 28 February 1928, earning India's first Nobel Prize in Physics in 1930.", "२८ फेब्रुवारी १९२८ रोजी डॉ. सी. व्ही. रमण यांनी 'रमण परिणाम' (प्रकाशाचे विकिरण) शोधून काढला; १९३० मध्ये भौतिकशास्त्राचे नोबेल पारितोषिक मिळाले.", "28 फरवरी 1928 को सर सी. वी. रमन द्वारा रमन प्रभाव की खोज की स्मृति में; 1930 में भौतिकी का नोबेल मिला।", "૨૮ ફેબ્રુઆરી ૧૯૨૮ના રોજ સર સી. વી. રમને 'રમન અસર' શોધી; ૧૯૩૦માં ભૌતિકશાસ્ત્રનો નોબેલ પુરસ્કાર મળ્યો."),
            examImportance = LocalizedText("Key GK & Science MCQ: Observed since 1987; Raman Effect relates to inelastic scattering of light.", "सामान्य विज्ञान: १९८७ पासून साजरा; रमण परिणाम प्रकाशाच्या विकिरणाशी (Scattering of Light) संबंधित आहे.", "विज्ञान परीक्षा तथ्य: 1987 से प्रारंभ; प्रकाश के प्रकीर्णन से संबंधित।", "વિજ્ઞાન પરીક્ષા: પ્રકાશના પ્રકીર્ણન (Scattering of light) સાથે સંબંધિત."),
            subject = LocalizedText("General Science", "सामान्य विज्ञान", "सामान्य विज्ञान", "સામાન્ય વિજ્ઞાન"),
            examTags = listOf("UPSC", "MPSC", "SSC", "Railway", "CTET"),
            sourceRef = "Department of Science & Technology, Govt of India"
        ),
        DinvisheshEntry(
            id = "dv_03_08", monthDay = "03-08", yearOfEvent = 1975, type = DinvisheshType.NATIONAL_INTERNATIONAL_DAY,
            title = LocalizedText("International Women's Day", "आंतरराष्ट्रीय महिला दिन", "अंतर्राष्ट्रीय महिला दिवस", "આંતરરાષ્ટ્રીય મહિલા દિવસ"),
            explanation = LocalizedText("Officially recognized by the United Nations in 1975 to celebrate women's social, economic, cultural, and political achievements.", "संयुक्त राष्ट्रसंघाने १९७५ मध्ये अधिकृत मान्यता दिली; महिला सक्षमीकरण व समानतेचा जागतिक दिवस.", "संयुक्त राष्ट्र द्वारा 1975 में आधिकारिक मान्यता; महिला सशक्तिकरण व समानता का वैश्विक दिवस।", "સંયુક્ત રાષ્ટ્ર દ્વારા ૧૯૭૫માં માન્યતા પ્રાપ્ત મહિલા સશક્તિકરણનો વૈશ્વિક દિવસ."),
            examImportance = LocalizedText("Frequently tested alongside 13 Feb (National Women's Day – Sarojini Naidu Birth Anniversary).", "१३ फेब्रुवारी 'राष्ट्रीय महिला दिन' (सरोजिनी नायडू जयंती) व ८ मार्च 'आंतरराष्ट्रीय महिला दिन' मधील फरक लक्षात ठेवा.", "13 फरवरी (राष्ट्रीय महिला दिवस) और 8 मार्च (अंतर्राष्ट्रीय महिला दिवस) में अंतर महत्वपूर्ण है।", "૧૩ ફેબ્રુઆરી રાષ્ટ્રીય મહિલા દિન અને ૮ માર્ચ આંતરરાષ્ટ્રીય મહિલા દિનનો તફાવત."),
            subject = LocalizedText("Current Affairs & Static GK", "चालू घडामोडी व सामान्य ज्ञान", "सामान्य ज्ञान", "સામાન્ય જ્ઞાન"),
            examTags = listOf("SSC", "Banking", "MPSC", "Police Bharti"),
            sourceRef = "United Nations"
        ),
        DinvisheshEntry(
            id = "dv_03_22", monthDay = "03-22", yearOfEvent = 1993, type = DinvisheshType.NATIONAL_INTERNATIONAL_DAY,
            title = LocalizedText("World Water Day", "जागतिक जल दिन", "विश्व जल दिवस", "વિશ્વ જળ દિવસ"),
            explanation = LocalizedText("Initiated by the UN General Assembly following the 1992 Rio Earth Summit (Agenda 21); first observed on 22 March 1993.", "१९९२ रिओ वसुंधरा परिषदेनंतर संयुक्त राष्ट्राने २२ मार्च १९९३ पासून जागतिक जल दिन सुरू केला.", "1992 रियो पृथ्वी सम्मेलन के बाद संयुक्त राष्ट्र द्वारा 22 मार्च 1993 से प्रारंभ।", "૧૯૯૨ રિયો પરિષદ બાદ ૨૨ માર્ચ ૧૯૯૩થી વિશ્વ જળ દિવસની શરૂઆત થઈ."),
            examImportance = LocalizedText("Geography & Environment: Also Bihar Diwas (22 March 1912) and SDG Goal 6 (Clean Water & Sanitation).", "भूगोल व पर्यावरण: संयुक्त राष्ट्राचे शाश्वत विकास उद्दिष्ट (SDG 6) — स्वच्छ पाणी व स्वच्छता.", "पर्यावरण एवं भूगोल: SDG लक्ष्य 6 (स्वच्छ जल एवं स्वच्छता) से सीधा संबंध।", "પર્યાવરણ: સંયુક્ત રાષ્ટ્રના SDG ધ્યેય ૬ સાથે સંબંધિત."),
            subject = LocalizedText("Environment & Geography", "पर्यावरण व भूगोल", "पर्यावरण एवं भूगोल", "પર્યાવરણ અને ભૂગોળ"),
            examTags = listOf("UPSC", "MPSC", "CTET", "SSC"),
            sourceRef = "UN-Water"
        ),
        DinvisheshEntry(
            id = "dv_04_14", monthDay = "04-14", yearOfEvent = 1891, type = DinvisheshType.BIRTH_ANNIVERSARY,
            title = LocalizedText("Dr. B. R. Ambedkar Birth Anniversary", "भारतरत्न डॉ. बाबासाहेब आंबेडकर जयंती", "डॉ. भीमराव आंबेडकर जयंती", "ડૉ. બાબાસાહેબ આંબેડકર જયંતિ"),
            explanation = LocalizedText("Born on 14 April 1891 at Mhow (MP). Chairman of the Drafting Committee of the Indian Constitution, first Law Minister of Independent India, and Bharat Ratna (1990).", "१४ एप्रिल १८९१ रोजी महू येथे जन्म. भारतीय संविधानाच्या मसुदा समितीचे अध्यक्ष, स्वतंत्र भारताचे पहिले कायदामंत्री व भारतरत्न (१९९०).", "14 अप्रैल 1891 को महू में जन्म। संविधान प्रारूप समिति के अध्यक्ष, प्रथम कानून मंत्री व भारत रत्न (1990)।", "૧૪ એપ્રિલ ૧૮૯૧ના રોજ મહુમાં જન્મ. ભારતીય બંધારણની મુસદ્દા સમિતિના અધ્યક્ષ અને પ્રથમ કાયદામંત્રી."),
            examImportance = LocalizedText("Key facts: Bahishkrit Hitakarini Sabha (1924), Mahad Satyagraha (20 March 1927), Reserve Bank of India conceptual work (The Problem of the Rupee).", "MPSC/UPSC: बहिष्कृत हितकारिणी सभा (१९२४), महाड सत्याग्रह (१९२७), मूकनायक (१९२०), 'द प्रॉब्लेम ऑफ द रुपी'.", "प्रारूप समिति गठन: 29 अगस्त 1947; मूकनायक (1920) व बहिष्कृत हितकारिणी सभा (1924)।", "મુસદ્દા સમિતિના અધ્યક્ષ અને રિઝર્વ બેંકની વિભાવનામાં મહત્વનું યોગદાન."),
            subject = LocalizedText("Polity & Modern History", "राज्यघटना व आधुनिक इतिहास", "राजव्यवस्था एवं इतिहास", "બંધારણ અને ઇતિહાસ"),
            examTags = listOf("UPSC", "MPSC", "SSC", "Police Bharti"),
            sourceRef = "Constitution of India / PIB"
        ),
        DinvisheshEntry(
            id = "dv_05_01", monthDay = "05-01", yearOfEvent = 1960, type = DinvisheshType.HISTORICAL_EVENT,
            title = LocalizedText("Formation of Maharashtra & Gujarat States", "महाराष्ट्र व गुजरात राज्य स्थापना दिन", "महाराष्ट्र एवं गुजरात स्थापना दिवस", "ગુજરાત અને મહારાષ્ટ્ર સ્થાપના દિન"),
            explanation = LocalizedText("Under the Bombay Reorganisation Act, 1960, bilingual Bombay State was bifurcated into Maharashtra and Gujarat on 1 May 1960.", "बॉम्बे पुनर्रचना कायदा १९६० नुसार १ मे १९६० रोजी द्विभाषिक मुंबई राज्याचे विभाजन होऊन महाराष्ट्र व गुजरात राज्यांची निर्मिती झाली.", "बॉम्बे पुनर्गठन अधिनियम 1960 के तहत 1 मई 1960 को महाराष्ट्र और गुजरात राज्यों का गठन हुआ।", "બોમ્બે પુનર્ગઠન અધિનિયમ ૧૯૬૦ હેઠળ ૧ મે ૧૯૬૦ના રોજ ગુજરાત અને મહારાષ્ટ્ર રાજ્યની સ્થાપના થઈ."),
            examImportance = LocalizedText("Maharashtra's first Chief Minister: Yashwantrao Chavan; Gujarat's first Chief Minister: Dr. Jivraj Mehta.", "महाराष्ट्राचे पहिले मुख्यमंत्री यशवंतराव चव्हाण; पहिले राज्यपाल श्रीप्रकाश. गुजरातचे पहिले मुख्यमंत्री डॉ. जीवराज मेहता.", "महाराष्ट्र के प्रथम मुख्यमंत्री यशवंतराव चव्हाण व गुजरात के प्रथम मुख्यमंत्री डॉ. जीवराज मेहता।", "ગુજરાતના પ્રથમ મુખ્યમંત્રી ડૉ. જીવરાજ મહેતા અને મહારાષ્ટ્રના યશવંતરાવ ચવ્હાણ."),
            subject = LocalizedText("State History & Polity", "राज्य इतिहास व राज्यशास्त्र", "राज्य इतिहास व राजव्यवस्था", "રાજ્ય ઇતિહાસ અને બંધારણ"),
            examTags = listOf("MPSC", "GPSC", "Police Bharti", "SSC"),
            sourceRef = "Bombay Reorganisation Act, 1960"
        ),
        DinvisheshEntry(
            id = "dv_06_05", monthDay = "06-05", yearOfEvent = 1972, type = DinvisheshType.NATIONAL_INTERNATIONAL_DAY,
            title = LocalizedText("World Environment Day", "जागतिक पर्यावरण दिन", "विश्व पर्यावरण दिवस", "વિશ્વ પર્યાવરણ દિવસ"),
            explanation = LocalizedText("Established by the UN General Assembly at the 1972 Stockholm Conference on the Human Environment; led annually by UNEP since 1973.", "१९७२ च्या स्टॉकहोम परिषदेत स्थापना; १९७३ पासून संयुक्त राष्ट्र पर्यावरण कार्यक्रम (UNEP) मार्फत साजरा.", "1972 के स्टॉकहोम सम्मेलन में स्थापित; 1973 से UNEP (मुख्यालय: नैरोबी) द्वारा आयोजित।", "૧૯૭૨ના સ્ટોકહોમ સંમેલનમાં સ્થાપિત; ૧૯૭૩થી UNEP દ્વારા ઉજવવામાં આવે છે."),
            examImportance = LocalizedText("UNEP Headquarters: Nairobi, Kenya; India's Environment Protection Act enacted in 1986.", "UNEP मुख्यालय: नैरोबी (केनिया); भारतीय पर्यावरण संरक्षण कायदा १९८६.", "UNEP मुख्यालय: नैरोबी (केन्या); पर्यावरण संरक्षण अधिनियम 1986।", "UNEP મુખ્ય મથક: નૈરોબી (કેન્યા); પર્યાવરણ સુરક્ષા અધિનિયમ ૧૯૮૬."),
            subject = LocalizedText("Environment & Ecology", "पर्यावरणशास्त्र", "पर्यावरण एवं पारिस्थितिकी", "પર્યાવરણ"),
            examTags = listOf("UPSC", "MPSC", "TET", "CTET", "SSC"),
            sourceRef = "UNEP"
        ),
        DinvisheshEntry(
            id = "dv_06_21", monthDay = "06-21", yearOfEvent = 2015, type = DinvisheshType.NATIONAL_INTERNATIONAL_DAY,
            title = LocalizedText("International Day of Yoga", "आंतरराष्ट्रीय योग दिन", "अंतर्राष्ट्रीय योग दिवस", "આંતરરાષ્ટ્રીય યોગ દિવસ"),
            explanation = LocalizedText("Adopted by UNGA Resolution 69/131 on 11 December 2014 (proposed by India); first celebrated globally on 21 June 2015 (Summer Solstice).", "११ डिसेंबर २०१४ रोजी संयुक्त राष्ट्र ठराव ६९/१३१ ने मंजुरी; २१ जून २०१५ रोजी पहिला आंतरराष्ट्रीय योग दिन (उत्तर गोलार्धातील सर्वात मोठा दिवस).", "संयुक्त राष्ट्र महासभा द्वारा 11 दिसंबर 2014 को स्वीकृत; 21 जून 2015 को प्रथम बार मनाया गया।", "સંયુક્ત રાષ્ટ્ર દ્વારા ૨૦૧૪માં મંજૂર; ૨૧ જૂન ૨૦૧૫થી વિશ્વભરમાં ઉજવણી."),
            examImportance = LocalizedText("Geography link: 21 June is the Summer Solstice (Sun directly overhead Tropic of Cancer 23.5°N).", "भूगोल संबंध: २१ जून कर्कवृत्त दिन (उत्तर गोलार्धात सर्वात मोठा दिवस).", "भूगोल तथ्य: 21 जून को सूर्य कर्क रेखा (23.5°N) पर लंबवत होता है।", "ભૂગોળ: ૨૧ જૂને સૂર્ય કર્કવૃત્ત પર લંબરૂપે હોય છે."),
            subject = LocalizedText("Geography & Static GK", "भूगोल व सामान्य ज्ञान", "भूगोल एवं सामान्य ज्ञान", "ભૂગોળ અને સામાન્ય જ્ઞાન"),
            examTags = listOf("UPSC", "MPSC", "SSC", "Railway"),
            sourceRef = "United Nations / Ministry of Ayush"
        ),
        DinvisheshEntry(
            id = "dv_07_11", monthDay = "07-11", yearOfEvent = 1989, type = DinvisheshType.NATIONAL_INTERNATIONAL_DAY,
            title = LocalizedText("World Population Day", "जागतिक लोकसंख्या दिन", "विश्व जनसंख्या दिवस", "વિશ્વ વસ્તી દિવસ"),
            explanation = LocalizedText("Established by UNDP in 1989 inspired by the Day of Five Billion (11 July 1987) to focus on population & sustainable development.", "११ जुलै १९८७ रोजी जागतिक लोकसंख्या ५ अब्ज झाल्याच्या पार्श्वभूमीवर १९८९ पासून सुरू.", "11 जुलाई 1987 को विश्व जनसंख्या 5 अरब होने के बाद UNDP द्वारा 1989 में स्थापित।", "૧૧ જુલાઈ ૧૯૮૭ના રોજ વિશ્વની વસ્તી ૫ અબજ થઈ તે નિમિત્તે ૧૯૮૯થી ઉજવાય છે."),
            examImportance = LocalizedText("Economics & Census: India's first synchronous census was in 1881 (Lord Ripon); 1921 is the 'Year of Great Divide'.", "अर्थशास्त्र व जनगणना: १८८१ मध्ये पहिली नियमित जनगणना; १९२१ 'महाविभाजनाचे वर्ष'.", "अर्थव्यवस्था: 1881 प्रथम नियमित जनगणना; 1921 को महाविभाजक वर्ष कहते हैं।", "અર્થશાસ્ત્ર: ૧૮૮૧માં પ્રથમ નિયમિત વસ્તી ગણતરી; ૧૯૨૧ મહાવિભાજક વર્ષ."),
            subject = LocalizedText("Economics & Demography", "अर्थशास्त्र व लोकसंख्याशास्त्र", "अर्थशास्त्र व जनसांख्यिकी", "અર્થશાસ્ત્ર"),
            examTags = listOf("UPSC", "MPSC", "Banking", "SSC"),
            sourceRef = "UNFPA"
        ),
        DinvisheshEntry(
            id = "dv_11_11", monthDay = "11-11", yearOfEvent = 1888, type = DinvisheshType.NATIONAL_INTERNATIONAL_DAY,
            title = LocalizedText("National Education Day (Maulana Azad Jayanti)", "राष्ट्रीय शिक्षण दिन (मौलाना आझाद जयंती)", "राष्ट्रीय शिक्षा दिवस (मौलाना आज़ाद जयंती)", "રાષ્ટ્રીય શિક્ષણ દિવસ (મૌલાના આઝાદ જયંતિ)"),
            explanation = LocalizedText("Observed since 2008 to commemorate the birth anniversary of Maulana Abul Kalam Azad (11 Nov 1888), Independent India's first Education Minister.", "स्वतंत्र भारताचे पहिले शिक्षणमंत्री भारतरत्न मौलाना अबुल कलाम आझाद यांच्या जयंतीनिमित्त २००८ पासून साजरा.", "स्वतंत्र भारत के प्रथम शिक्षा मंत्री मौलाना अबुल कलाम आज़ाद की जयंती पर 2008 से मनाया जाता है।", "સ્વતંત્ર ભારતના પ્રથમ શિક્ષણમંત્રી મૌલાના અબુલ કલામ આઝાદની જયંતિ નિમિત્તે ૨૦૦૮થી ઉજવાય છે."),
            examImportance = LocalizedText("Essential for TET/CTET/UPSC: UGC, AICTE, and IIT Kharagpur were established during his tenure; autobiography: 'India Wins Freedom'.", "TET/CTET/MPSC: UGC व IIT ची स्थापना त्यांच्या कार्यकाळात; 'इंडिया विन्स फ्रीडम' हे आत्मचरित्र.", "TET/CTET: UGC व IIT की स्थापना; पुस्तक 'इंडिया विन्स फ्रीडम'।", "TET/CTET: UGC અને IIT ની સ્થાપના; પુસ્તક 'ઇન્ડિયા વિન્સ ફ્રીડમ'."),
            subject = LocalizedText("Education & Modern History", "शिक्षण व आधुनिक इतिहास", "शिक्षा एवं आधुनिक इतिहास", "શિક્ષણ અને ઇતિહાસ"),
            examTags = listOf("TET", "CTET", "UPSC", "MPSC"),
            sourceRef = "Ministry of Education, Govt of India"
        ),
        DinvisheshEntry(
            id = "dv_11_26", monthDay = "11-26", yearOfEvent = 1949, type = DinvisheshType.NATIONAL_INTERNATIONAL_DAY,
            title = LocalizedText("Constitution Day (Samvidhan Divas)", "भारतीय संविधान दिन", "संविधान दिवस", "બંધારણ દિવસ"),
            explanation = LocalizedText("On 26 November 1949, the Constituent Assembly of India formally adopted the Constitution of India; came into full force on 26 January 1950.", "२६ नोव्हेंबर १९४९ रोजी संविधान सभेने भारतीय संविधान स्वीकारले (अंगीकृत केले). २०१५ पासून संविधान दिन साजरा होतो.", "26 नवंबर 1949 को संविधान सभा द्वारा भारतीय संविधान को अंगीकृत किया गया। 2015 से संविधान दिवस मनाया जाता है।", "૨૬ નવેમ્બર ૧૯૪૯ના રોજ બંધારણ સભાએ ભારતીય બંધારણ અપનાવ્યું. ૨૦૧૫થી બંધારણ દિવસ ઉજવાય છે."),
            examImportance = LocalizedText("Must-know Polity: Took 2 years, 11 months, 18 days; also National Milk Day (Dr. Verghese Kurien Jayanti).", "राज्यघटना: संविधानास २ वर्षे, ११ महिने, १८ दिवस लागले; याच दिवशी राष्ट्रीय दुग्ध दिन (डॉ. वर्गीस कुरियन जयंती).", "राजव्यवस्था: 2 वर्ष 11 माह 18 दिन; इसी दिन राष्ट्रीय दुग्ध दिवस भी होता है।", "બંધારણ નિર્માણ: ૨ વર્ષ, ૧૧ મહિના, ૧૮ દિવસ; આ દિવસે રાષ્ટ્રીય દૂધ દિવસ પણ છે."),
            subject = LocalizedText("Indian Constitution", "भारतीय राज्यघटना", "भारतीय संविधान", "ભારતીય બંધારણ"),
            examTags = listOf("UPSC", "MPSC", "SSC", "Police Bharti", "Banking"),
            sourceRef = "Ministry of Law & Justice, Govt of India"
        ),
        DinvisheshEntry(
            id = "dv_12_06", monthDay = "12-06", yearOfEvent = 1956, type = DinvisheshType.DEATH_ANNIVERSARY,
            title = LocalizedText("Mahaparinirvan Din – Dr. B. R. Ambedkar", "महापरिनिर्वाण दिन – भारतरत्न डॉ. बाबासाहेब आंबेडकर", "महापरिनिर्वाण दिवस – डॉ. बी. आर. आंबेडकर", "મહાપરિનિર્વાણ દિન – ડૉ. બાબાસાહેબ આંબેડકર"),
            explanation = LocalizedText("Death anniversary of Dr. Bhimrao Ramji Ambedkar (6 December 1956, New Delhi). Memorial Chaityabhoomi is located at Dadar, Mumbai.", "६ डिसेंबर १९५६ रोजी डॉ. बाबासाहेब आंबेडकर यांचे महापरिनिर्वाण झाले. दादर, मुंबई येथे चैत्यभूमी स्मारक आहे.", "6 दिसंबर 1956 को डॉ. आंबेडकर का महापरिनिर्वाण हुआ। मुंबई के दादर में चैत्यभूमि स्मारक स्थित है।", "૬ ડિસેમ્બર ૧૯૫૬ના રોજ ડૉ. બાબાસાહેબ આંબેડકરનું મહાપરિનિર્વાણ થયું."),
            examImportance = LocalizedText("Important works: Annihilation of Caste (1936), The Buddha and His Dhamma (1957); Deekshabhoomi Nagpur (14 Oct 1956).", "MPSC/UPSC: दीक्षाभूमी नागपूर (१४ ऑक्टोबर १९५६), 'बुद्ध अँड हिज धम्म', 'ॲनायहिलेशन ऑफ कास्ट'.", "महत्वपूर्ण तथ्य: 14 अक्टूबर 1956 नागपुर दीक्षाभूमि एवं 'द बुद्ध एंड हिज धम्म'।", "મહત્વપૂર્ણ કૃતિઓ: એનિહિલેશન ઓફ કાસ્ટ અને ધ બુદ્ધ એન્ડ હિઝ ધમ્મ."),
            subject = LocalizedText("Modern Indian History", "आधुनिक भारताचा इतिहास", "आधुनिक भारतीय इतिहास", "આધુનિક ભારતનો ઇતિહાસ"),
            examTags = listOf("UPSC", "MPSC", "Police Bharti", "SSC"),
            sourceRef = "PIB / National Archives of India"
        ),
        DinvisheshEntry(
            id = "dv_12_07", monthDay = "12-07", yearOfEvent = 1949, type = DinvisheshType.NATIONAL_INTERNATIONAL_DAY,
            title = LocalizedText("Armed Forces Flag Day", "सशस्त्र सेना ध्वज दिन", "सशस्त्र सेना झंडा दिवस", "સશસ્ત્ર સેના ધ્વજ દિવસ"),
            explanation = LocalizedText("Observed across India since 7 December 1949 to honor Indian soldiers, airmen, and sailors and support veterans and martyrs' families.", "७ डिसेंबर १९४९ पासून भारतीय लष्कर, नौदल व वायुदलाच्या सैनिकांच्या सन्मानार्थ व कल्याण निधीसाठी साजरा केला जातो.", "7 दिसंबर 1949 से भारतीय सशस्त्र बलों के शहीदों व सैनिकों के सम्मान में मनाया जाता है।", "૭ ડિસેમ્બર ૧૯૪૯થી ભારતીય સશસ્ત્ર દળોના સૈનિકોના સન્માનમાં ઉજવાય છે."),
            examImportance = LocalizedText("Also International Civil Aviation Day (7 Dec, ICAO established by Chicago Convention 1944).", "७ डिसेंबर: आंतरराष्ट्रीय नागरी विमान वाहतूक दिन (ICAO - १९४४ शिकागो करार).", "7 दिसंबर को अंतर्राष्ट्रीय नागरिक उड्डयन दिवस (ICAO) भी मनाया जाता है।", "૭ ડિસેમ્બરે આંતરરાષ્ટ્રીય નાગરિક ઉડ્ડયન દિવસ (ICAO) પણ ઉજવાય છે."),
            subject = LocalizedText("Defence & Static GK", "संरक्षण व सामान्य ज्ञान", "रक्षा एवं सामान्य ज्ञान", "સંરક્ષણ અને સામાન્ય જ્ઞાન"),
            examTags = listOf("SSC", "Railway", "MPSC", "Police Bharti"),
            sourceRef = "Kendriya Sainik Board, Ministry of Defence"
        ),
        DinvisheshEntry(
            id = "dv_12_10", monthDay = "12-10", yearOfEvent = 1948, type = DinvisheshType.NATIONAL_INTERNATIONAL_DAY,
            title = LocalizedText("Human Rights Day", "जागतिक मानवाधिकार दिन", "मानवाधिकार दिवस", "વિશ્વ માનવાધિકાર દિવસ"),
            explanation = LocalizedText("Marks the adoption of the Universal Declaration of Human Rights (UDHR) by the UN General Assembly on 10 December 1948 in Paris.", "१० डिसेंबर १९४८ रोजी संयुक्त राष्ट्रसंघाने मानवी हक्कांचा वैश्विक जाहीरनामा (UDHR) स्वीकारला.", "10 दिसंबर 1948 को संयुक्त राष्ट्र महासभा द्वारा मानवाधिकारों की सार्वभौम घोषणा (UDHR) को अपनाया गया।", "૧૦ ડિસેમ્બર ૧૯૪૮ના રોજ સંયુક્ત રાષ્ટ્રે માનવાધિકારની વૈશ્વિક ઘોષણા (UDHR) અપનાવી."),
            examImportance = LocalizedText("Polity fact: India's National Human Rights Commission (NHRC) was constituted on 12 October 1993 under the Protection of Human Rights Act, 1993.", "राज्यशास्त्र: राष्ट्रीय मानवाधिकार आयोग (NHRC) स्थापना १२ ऑक्टोबर १९९३; UDHR मध्ये ३० कलमे आहेत.", "राजव्यवस्था: राष्ट्रीय मानवाधिकार आयोग (NHRC) की स्थापना 12 अक्टूबर 1993 को हुई।", "રાષ્ટ્રીય માનવાધિકાર આયોગ (NHRC) ની સ્થાપના ૧૨ ઓક્ટોબર ૧૯૯૩ના રોજ થઈ."),
            subject = LocalizedText("Polity & International Relations", "राज्यघटना व आंतरराष्ट्रीय संघटना", "राजव्यवस्था एवं अंतर्राष्ट्रीय संगठन", "બંધારણ અને આંતરરાષ્ટ્રીય સંબંધો"),
            examTags = listOf("UPSC", "MPSC", "SSC", "Banking"),
            sourceRef = "UN OHCHR / NHRC India"
        )
    )

    val dailyQuizQuestions: List<DailyQuizQuestion> = listOf(
        DailyQuizQuestion(
            id = "q1", dateMonthDay = "12-07",
            subject = LocalizedText("Indian Polity", "भारतीय राज्यघटना", "भारतीय राजव्यवस्था", "ભારતીય બંધારણ"),
            question = LocalizedText(
                "Which Article of the Constitution of India establishes the Election Commission of India?",
                "भारतीय संविधानातील कोणत्या कलमान्वये भारतीय निवडणूक आयोगाची तरतूद करण्यात आली आहे?",
                "भारतीय संविधान के किस अनुच्छेद के अंतर्गत भारत निर्वाचन आयोग की स्थापना की गई है?",
                "ભારતીય બંધારણના કયા અનુચ્છેદ હેઠળ ભારતીય ચૂંટણી પંચની સ્થાપના કરવામાં આવી છે?"
            ),
            options = listOf(
                LocalizedText("Article 280", "कलम २८०", "अनुच्छेद 280", "અનુચ્છેદ ૨૮૦"),
                LocalizedText("Article 324", "कलम ३२४", "अनुच्छेद 324", "અનુચ્છેદ ૩૨૪"),
                LocalizedText("Article 315", "कलम ३१५", "अनुच्छेद 315", "અનુચ્છેદ ૩૧૫"),
                LocalizedText("Article 352", "कलम ३५२", "अनुच्छेद 352", "અનુચ્છેદ ૩૫૨")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Article 324 vests superintendence, direction, and control of elections in the Election Commission of India (founded 25 January 1950).",
                "कलम ३२४ नुसार निवडणूक आयोगाची स्थापना २५ जानेवारी १९५० रोजी झाली. (कलम २८०: वित्त आयोग, कलम ३१५: UPSC/MPSC).",
                "अनुच्छेद 324 भारत निर्वाचन आयोग से संबंधित है, जिसकी स्थापना 25 जनवरी 1950 को हुई।",
                "અનુચ્છેદ ૩૨૪ ભારતીય ચૂંટણી પંચ સાથે સંબંધિત છે, જેની સ્થાપના ૨૫ જાન્યુઆરી ૧૯૫૦ના રોજ થઈ."
            ),
            sourceRef = "Constitution of India"
        ),
        DailyQuizQuestion(
            id = "q2", dateMonthDay = "02-28",
            subject = LocalizedText("General Science", "सामान्य विज्ञान", "सामान्य विज्ञान", "સામાન્ય વિજ્ઞાન"),
            question = LocalizedText(
                "National Science Day (28 February) commemorates Sir C. V. Raman's discovery of which physical phenomenon?",
                "राष्ट्रीय विज्ञान दिन (२८ फेब्रुवारी) हा डॉ. सी. व्ही. रमण यांच्या कोणत्या भौतिकशास्त्रीय शोधाच्या स्मरणार्थ साजरा केला जातो?",
                "राष्ट्रीय विज्ञान दिवस (28 फरवरी) सर सी. वी. रमन की किस खोज की स्मृति में मनाया जाता है?",
                "રાષ્ટ્રીય વિજ્ઞાન દિવસ (૨૮ ફેબ્રુઆરી) સર સી. વી. રમનની કઈ શોધની યાદમાં ઉજવાય છે?"
            ),
            options = listOf(
                LocalizedText("Photoelectric Effect", "प्रकाशविद्युत परिणाम", "प्रकाश विद्युत प्रभाव", "ફોટોઇલેક્ટ્રિક અસર"),
                LocalizedText("Inelastic Scattering of Light (Raman Effect)", "प्रकाशाचे विकिरण (रमण परिणाम)", "प्रकाश का प्रकीर्णन (रमन प्रभाव)", "પ્રકાશનું પ્રકીર્ણન (રમન અસર)"),
                LocalizedText("Nuclear Fission", "अणुविखंडन", "नाभिकीय विखंडन", "અણુવિખંડન"),
                LocalizedText("Electromagnetic Induction", "विद्युतचुंबकीय प्रवर्तन", "विद्युत चुंबकीय प्रेरण", "વિદ્યુતચુંબકીય પ્રેરણ")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Sir C. V. Raman discovered the inelastic scattering of light (Raman Effect) on 28 February 1928 and won the 1930 Nobel Prize in Physics.",
                "२८ फेब्रुवारी १९२८ रोजी रमण परिणाम शोधला गेला; याबद्दल १९३० चे भौतिकशास्त्राचे नोबेल पारितोषिक मिळाले.",
                "28 फरवरी 1928 को प्रकाश के अप्रत्यास्थ प्रकीर्णन (रमन प्रभाव) की खोज हुई।",
                "૨૮ ફેબ્રુઆરી ૧૯૨૮ના રોજ રમન અસરની શોધ થઈ, જેના માટે ૧૯૩૦માં નોબેલ પુરસ્કાર મળ્યો."
            ),
            sourceRef = "DST / Nobel Prize Archives"
        ),
        DailyQuizQuestion(
            id = "q3", dateMonthDay = "05-01",
            subject = LocalizedText("State History", "महाराष्ट्र व गुजरात इतिहास", "आधुनिक इतिहास", "રાજ્ય ઇતિહાસ"),
            question = LocalizedText(
                "Under which Act were the states of Maharashtra and Gujarat formed on 1 May 1960?",
                "१ मे १९६० रोजी महाराष्ट्र व गुजरात राज्यांची निर्मिती कोणत्या कायद्याद्वारे झाली?",
                "1 मई 1960 को महाराष्ट्र एवं गुजरात राज्यों का गठन किस अधिनियम के तहत हुआ?",
                "૧ મે ૧૯૬૦ના રોજ ગુજરાત અને મહારાષ્ટ્ર રાજ્યોની રચના કયા કાયદા હેઠળ થઈ?"
            ),
            options = listOf(
                LocalizedText("States Reorganisation Act, 1956", "राज्य पुनर्रचना कायदा, १९५६", "राज्य पुनर्गठन अधिनियम, 1956", "રાજ્ય પુનર્ગઠન અધિનિયમ, ૧૯૫૬"),
                LocalizedText("Bombay Reorganisation Act, 1960", "बॉम्बे पुनर्रचना कायदा, १९६०", "बॉम्बे पुनर्गठन अधिनियम, 1960", "બોમ્બે પુનર્ગઠન અધિનિયમ, ૧૯૬૦"),
                LocalizedText("Government of India Act, 1935", "भारत सरकार कायदा, १९३५", "भारत शासन अधिनियम, 1935", "ભારત સરકાર અધિનિયમ, ૧૯૩૫"),
                LocalizedText("Seventh Constitutional Amendment", "सातवी घटनादुरुस्ती", "सातवां संविधान संशोधन", "સાતમો બંધારણીય સુધારો")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "The Bombay Reorganisation Act, 1960 bifurcated bilingual Bombay State into Marathi-speaking Maharashtra and Gujarati-speaking Gujarat on 1 May 1960.",
                "बॉम्बे पुनर्रचना कायदा, १९६० अन्वये १ मे १९६० रोजी महाराष्ट्र व गुजरात ही दोन राज्ये अस्तित्वात आली.",
                "बॉम्बे पुनर्गठन अधिनियम, 1960 के अंतर्गत 1 मई 1960 को दोनों राज्यों का गठन हुआ।",
                "બોમ્બે પુનર્ગઠન અધિનિયમ, ૧૯૬૦ હેઠળ ૧ મે ૧૯૬૦ના રોજ ગુજરાત અને મહારાષ્ટ્ર અલગ થયા."
            ),
            sourceRef = "India Code / Parliament of India"
        ),
        DailyQuizQuestion(
            id = "q4", dateMonthDay = "11-26",
            subject = LocalizedText("Indian Constitution", "भारतीय राज्यघटना", "भारतीय संविधान", "ભારતીય બંધારણ"),
            question = LocalizedText(
                "On which date was the Constitution of India formally adopted by the Constituent Assembly?",
                "भारतीय संविधान सभेने भारतीय संविधान कोणत्या तारखेस अंगीकृत (स्वीकार) केले?",
                "संविधान सभा द्वारा भारतीय संविधान को किस तिथि को अंगीकृत किया गया था?",
                "બંધારણ સભા દ્વારા ભારતીય બંધારણ કઈ તારીખે અપનાવવામાં આવ્યું હતું?"
            ),
            options = listOf(
                LocalizedText("15 August 1947", "१५ ऑगस्ट १९४७", "15 अगस्त 1947", "૧૫ ઓગસ્ટ ૧૯૪૭"),
                LocalizedText("26 November 1949", "२६ नोव्हेंबर १९४९", "26 नवंबर 1949", "૨૬ નવેમ્બર ૧૯૪૯"),
                LocalizedText("26 January 1950", "२६ जानेवारी १९५०", "26 जनवरी 1950", "૨૬ જાન્યુઆરી ૧૯૫૦"),
                LocalizedText("9 December 1946", "९ डिसेंबर १९४६", "9 दिसंबर 1946", "૯ ડિસેમ્બર ૧૯૪૬")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "Adopted on 26 November 1949 (celebrated as Constitution Day) and came into complete force on 26 January 1950 (Republic Day).",
                "२६ नोव्हेंबर १९४९ रोजी अंगीकृत केले व २६ जानेवारी १९५० पासून पूर्णपणे अंमलात आले.",
                "26 नवंबर 1949 को अंगीकृत और 26 जनवरी 1950 को पूर्ण रूप से लागू हुआ।",
                "૨૬ નવેમ્બર ૧૯૪૯ના રોજ અપનાવાયું અને ૨૬ જાન્યુઆરી ૧૯૫૦ના રોજ અમલમાં આવ્યું."
            ),
            sourceRef = "Preamble, Constitution of India"
        ),
        DailyQuizQuestion(
            id = "q5", dateMonthDay = "12-10",
            subject = LocalizedText("Polity & Human Rights", "मानवाधिकार व राज्यशास्त्र", "मानवाधिकार एवं राजव्यवस्था", "માનવાધિકાર અને બંધારણ"),
            question = LocalizedText(
                "When was the Universal Declaration of Human Rights (UDHR) adopted by the United Nations General Assembly?",
                "संयुक्त राष्ट्र आमसभेने मानवी हक्कांचा वैश्विक जाहीरनामा (UDHR) केव्हा स्वीकारला?",
                "संयुक्त राष्ट्र महासभा ने मानवाधिकारों की सार्वभौम घोषणा (UDHR) कब अपनाई थी?",
                "સંયુક્ત રાષ્ટ્ર મહાસભાએ માનવાધિકારની વૈશ્વિક ઘોષણા (UDHR) ક્યારે અપનાવી હતી?"
            ),
            options = listOf(
                LocalizedText("24 October 1945", "२४ ऑक्टोबर १९४५", "24 अक्टूबर 1945", "૨૪ ઓક્ટોબર ૧૯૪૫"),
                LocalizedText("10 December 1948", "१० डिसेंबर १९४८", "10 दिसंबर 1948", "૧૦ ડિસેમ્બર ૧૯૪૮"),
                LocalizedText("5 June 1972", "५ जून १९७२", "5 जून 1972", "૫ જૂન ૧૯૭૨"),
                LocalizedText("12 October 1993", "१२ ऑक्टोबर १९९३", "12 अक्टूबर 1993", "૧૨ ઓક્ટોબર ૧૯૯૩")
            ),
            correctIndex = 1,
            explanation = LocalizedText(
                "The UNGA adopted the UDHR in Paris on 10 December 1948 (30 Articles), observed globally as Human Rights Day.",
                "१० डिसेंबर १९४८ रोजी पॅरिस येथे संयुक्त राष्ट्रांनी UDHR (३० कलमे) स्वीकारला.",
                "10 दिसंबर 1948 को पेरिस में UDHR (30 अनुच्छेद) अपनाया गया।",
                "૧૦ ડિસેમ્બર ૧૯૪૮ના રોજ પેરિસમાં UDHR અપનાવવામાં આવી હતી."
            ),
            sourceRef = "United Nations"
        )
    )

    // All 12 Rashis with Daily, Weekly, Monthly + Career, Education, Finance, Family, Health guidance
    val rashis: List<RashiInfo> = listOf(
        makeRashi(0, "♈", LocalizedText("Mesha (Aries)", "मेष", "मेष", "મેષ"), LocalizedText("Fire", "अग्नी", "अग्नि", "અગ્નિ"), LocalizedText("Mars", "मंगळ", "मंगल", "મંગળ"), LocalizedText("Saffron Red", "केशरी लाल", "केसरिया लाल", "કેસરી લાલ"), "9",
            LocalizedText("Energetic start; focus on completing one priority task patiently.", "उत्साही सुरुवात; आज एका महत्त्वाच्या कामावर संयमाने लक्ष केंद्रित करा.", "ऊर्जावान दिन; धैर्य के साथ मुख्य कार्य पूर्ण करें।", "ઉત્સાહભર્યો દિવસ; ધીરજથી મુખ્ય કાર્ય પૂર્ણ કરો."),
            LocalizedText("Mid-week brings constructive team discussions and fresh clarity.", "आठवड्याच्या मध्यावर सहकाऱ्यांसोबत सकारात्मक चर्चा होईल.", "सप्ताह के मध्य में कार्यक्षेत्र में नई स्पष्टता मिलेगी।", "અઠવાડિયાના મધ્યમાં કામમાં નવી સ્પષ્ટતા મળશે."),
            LocalizedText("Balanced month for structured skill building and mindful spending.", "कौशल्य विकास आणि नियोजनबद्ध खर्चासाठी अनुकूल महिना.", "कौशल विकास एवं संतुलित व्यय के लिए उत्तम माह।", "કૌશલ્ય વિકાસ અને સંતુલિત ખર્ચ માટે સારો મહિનો.")
        ),
        makeRashi(1, "♉", LocalizedText("Vrishabha (Taurus)", "वृषभ", "वृषभ", "વૃષભ"), LocalizedText("Earth", "पृथ्वी", "पृथ्वी", "પૃથ્વી"), LocalizedText("Venus", "शुक्र", "शुक्र", "શુક્ર"), LocalizedText("Ivory White", "पांढरा", "सफेद", "સફેદ"), "6",
            LocalizedText("Steady rhythm supports practical decisions and home harmony.", "स्थिर व शांत वृत्तीमुळे कौटुंबिक व व्यावसायिक निर्णय अचूक ठरतील.", "स्थिर मनोभाव से पारिवारिक व आर्थिक निर्णय सफल होंगे।", "શાંત સ્વભાવથી કૌટુંબિક અને વ્યવસાયિક નિર્ણયો સફળ થશે."),
            LocalizedText("Financial review and savings discipline reward you this week.", "आर्थिक नियोजन आणि बचतीचा चांगला लाभ या आठवड्यात दिसेल.", "बचत और वित्तीय अनुशासन का लाभ इस सप्ताह मिलेगा।", "બચત અને નાણાકીય આયોજનનો લાભ મળશે."),
            LocalizedText("A harmonious month encouraging long-term learning and wellness.", "दीर्घकालीन शिक्षण आणि आरोग्य सुधारणेसाठी शांत महिना.", "दीर्घकालिक अध्ययन और स्वास्थ्य के लिए शुभ माह।", "લાંબા ગાળાના અભ્યાસ અને આરોગ્ય માટે શુભ મહિનો.")
        ),
        makeRashi(2, "♊", LocalizedText("Mithuna (Gemini)", "मिथुन", "मिथुन", "મિથુન"), LocalizedText("Air", "वायू", "वायु", "વાયુ"), LocalizedText("Mercury", "बुध", "बुध", "બુધ"), LocalizedText("Emerald Green", "हिरवा", "हरा", "લીલો"), "5",
            LocalizedText("Clear communication opens doors; verify written details carefully.", "स्पष्ट संवादामुळे कामे मार्गी लागतील; कागदपत्रे नीट तपासा.", "स्पष्ट संवाद से कार्य बनेंगे; दस्तावेजों की जांच करें।", "સ્પષ્ટ સંવાદથી કામ સરળ બનશે; દસ્તાવેજો ચકાસો."),
            LocalizedText("Strong week for students, writers, and exam preparation.", "विद्यार्थी, लेखक व स्पर्धा परीक्षा अभ्यासासाठी उत्कृष्ट आठवडा.", "विद्यार्थियों व प्रतियोगी परीक्षा की तैयारी के लिए श्रेष्ठ सप्ताह।", "વિદ્યાર્થીઓ અને પરીક્ષાની તૈયારી માટે ઉત્તમ અઠવાડિયું."),
            LocalizedText("Stay organized with priorities to avoid spreading focus too thin.", "अनेक कामांऐवजी प्राधान्यक्रम ठरवून काम केल्यास मोठे यश मिळेल.", "प्राथमिकताएं तय करके काम करने से उत्कृष्ट परिणाम मिलेंगे।", "પ્રાથમિકતા નક્કી કરીને કામ કરવાથી શ્રેષ્ઠ પરિણામ મળશે.")
        ),
        makeRashi(3, "♋", LocalizedText("Karka (Cancer)", "कर्क", "कर्क", "કર્ક"), LocalizedText("Water", "जल", "जल", "જળ"), LocalizedText("Moon", "चंद्र", "चंद्र", "ચંદ્ર"), LocalizedText("Pearl Silver", "मोती पांढरा", "चांदी जैसा सफेद", "મોતી સફેદ"), "2",
            LocalizedText("Warm family conversations uplift your mood; take gentle rest.", "कुटुंबातील सुसंवादामुळे मन प्रसन्न राहील; पुरेशी विश्रांती घ्या.", "पारिवारिक स्नेह से मन प्रसन्न रहेगा; पर्याप्त विश्राम लें।", "પરિવાર સાથેના સંવાદથી મન પ્રસન્ન રહેશે; પૂરતો આરામ લો."),
            LocalizedText("Intuitive judgement helps resolve pending household matters.", "संवेदनशील विचारातून प्रलंबित घरगुती प्रश्न सुटतील.", "विवेकपूर्ण निर्णय से लंबित घरेलू कार्य पूर्ण होंगे।", "સમજદારીપૂર્વકના નિર્ણયથી બાકી ઘરેલુ કામ પૂરા થશે."),
            LocalizedText("Focus on emotional balance, hydration, and steady savings.", "मानसिक शांतता, नियमित व्यायाम आणि सुरक्षित गुंतवणुकीवर भर द्या.", "मानसिक शांति व नियमित दिनचर्या पर ध्यान दें।", "માનસિક શાંતિ અને નિયમિત દિનચર્યા પર ધ્યાન આપો.")
        ),
        makeRashi(4, "♌", LocalizedText("Simha (Leo)", "सिंह", "सिंह", "સિંહ"), LocalizedText("Fire", "अग्नी", "अग्नि", "અગ્નિ"), LocalizedText("Sun", "सूर्य", "सूर्य", "સૂર્ય"), LocalizedText("Golden Amber", "सोनेरी", "सुनहरा", "સોનેરી"), "1",
            LocalizedText("Confident leadership shines; listen generously to elders and peers.", "आत्मविश्वास व नेतृत्वगुण चमकतील; ज्येष्ठांचे मार्गदर्शन उपयुक्त ठरेल.", "आत्मविश्वास बढ़ेगा; वरिष्ठों की सलाह लाभदायक रहेगी।", "આત્મવિશ્વાસ વધશે; વડીલોનું માર્ગદર્શન ઉપયોગી થશે."),
            LocalizedText("Recognition at work or studies rewards consistent discipline.", "कार्यक्षेत्रात किंवा अभ्यासात सातत्याचे कौतुक होईल.", "कार्यक्षेत्र या अध्ययन में निरंतरता की सराहना होगी।", "કાર્યક્ષેત્ર કે અભ્યાસમાં સતત પ્રયાસની પ્રશંસા થશે."),
            LocalizedText("Channel creative energy into meaningful community or family goals.", "सृजनशील ऊर्जा कुटुंब व सामाजिक कार्यासाठी उपयोगात आणा.", "रचनात्मक ऊर्जा को सार्थक लक्ष्यों में लगाएं।", "સર્જનાત્મક ઊર્જાને સાર્થક લક્ષ્યોમાં લગાવો.")
        ),
        makeRashi(5, "♍", LocalizedText("Kanya (Virgo)", "कन्या", "कन्या", "કન્યા"), LocalizedText("Earth", "पृथ्वी", "पृथ्वी", "પૃથ્વી"), LocalizedText("Mercury", "बुध", "बुध", "બુધ"), LocalizedText("Olive Green", "फिकट हिरवा", "हल्का हरा", "આછો લીલો"), "5",
            LocalizedText("Methodical planning makes complex tasks effortless today.", "काटेकोर नियोजनामुळे अवघड कामेही सहज पूर्ण होतील.", "सुव्यवस्थित योजना से कठिन कार्य भी सरलता से पूरे होंगे।", "વ્યવસ્થિત આયોજનથી મુશ્કેલ કામ પણ સરળતાથી પૂર્ણ થશે."),
            LocalizedText("Favorable period for revision, accounting, and health checkups.", "उजळणी, हिशोब व आरोग्य तपासणीसाठी अनुकूल आठवडा.", "रिवीजन, लेखा-जोखा व स्वास्थ्य देखभाल के लिए उत्तम सप्ताह।", "પુનરાવર્તન, હિસાબ અને આરોગ્ય સંભાળ માટે સારું અઠવાડિયું."),
            LocalizedText("Avoid overthinking minor setbacks; steady habits bring growth.", "लहान गोष्टींचा अतिविचार टाळा; नियमित सवयी प्रगती देतील.", "छोटी बातों की चिंता छोड़ नियमित प्रयास जारी रखें।", "નાની બાબતોની ચિંતા છોડી નિયમિત પ્રયાસ ચાલુ રાખો.")
        ),
        makeRashi(6, "♎", LocalizedText("Tula (Libra)", "तुला", "तुला", "તુલા"), LocalizedText("Air", "वायू", "वायु", "વાયુ"), LocalizedText("Venus", "शुक्र", "शुक्र", "શુક્ર"), LocalizedText("Sky Blue", "आकाशी निळा", "आसमानी नीला", "આકાશી વાદળી"), "6",
            LocalizedText("Balanced perspective turns collaboration into smooth progress.", "संतुलित दृष्टिकोनामुळे भागीदारी व सहकार्यातून प्रगती होईल.", "संतुलित दृष्टिकोण से सहयोग व साझेदारी में प्रगति होगी।", "સંતુલિત દ્રષ્ટિકોણથી સહયોગમાં પ્રગતિ થશે."),
            LocalizedText("Art, culture, and diplomacy bring pleasant connections.", "कला, संस्कृती आणि सौहार्दपूर्ण संवादातून नवीन ओळखी होतील.", "कला व सौहार्दपूर्ण संवाद से नए अवसर जुड़ेंगे।", "કલા અને સૌહાર્દપૂર્ણ સંવાદથી નવા સંબંધો બનશે."),
            LocalizedText("Maintain harmony between work ambitions and family time.", "कामाच्या जबाबदाऱ्या आणि कुटुंब यात सुंदर समतोल राखा.", "कार्य और परिवार के बीच सुंदर संतुलन बनाए रखें।", "કામ અને પરિવાર વચ્ચે સુંદર સંતુલન જાળવો.")
        ),
        makeRashi(7, "♏", LocalizedText("Vrishchika (Scorpio)", "वृश्चिक", "वृश्चिक", "વૃશ્ચિક"), LocalizedText("Water", "जल", "जल", "જળ"), LocalizedText("Mars", "मंगळ", "मंगल", "મંગળ"), LocalizedText("Deep Maroon", "गडद लाल", "गहरा लाल", "ઘેરો લાલ"), "9",
            LocalizedText("Deep focus aids research, problem-solving, and strategic work.", "एकाग्रतेमुळे संशोधन व गुंतागुंतीचे प्रश्न सुटतील.", "गहरी एकाग्रता शोध और कठिन समस्याओं के हल में सहायक होगी।", "ઊંડી એકાગ્રતા સંશોધન અને મુશ્કેલ પ્રશ્નોના ઉકેલમાં મદદ કરશે."),
            LocalizedText("Quiet perseverance outperforms impulsive reactions this week.", "घाईच्या प्रतिक्रियेपेक्षा शांत सातत्य अधिक यश देईल.", "जल्दबाजी के बजाय शांत धैर्य इस सप्ताह श्रेष्ठ फल देगा।", "ઉતાવળને બદલે શાંત ધીરજ શ્રેષ્ઠ ફળ આપશે."),
            LocalizedText("Review long-term financial plans and nurture trusted bonds.", "दीर्घकालीन आर्थिक धोरणांचा आढावा घ्या.", "दीर्घकालिक वित्तीय योजनाओं की समीक्षा करें।", "લાંબા ગાળાની નાણાકીય યોજનાઓની સમીક્ષા કરો.")
        ),
        makeRashi(8, "♐", LocalizedText("Dhanu (Sagittarius)", "धनु", "धनु", "ધન"), LocalizedText("Fire", "अग्नी", "अग्नि", "અગ્નિ"), LocalizedText("Jupiter", "गुरू", "बृहस्पति", "ગુરુ"), LocalizedText("Turmeric Yellow", "पिवळा", "पीला", "પીળો"), "3",
            LocalizedText("Optimism and curiosity inspire meaningful learning and travel planning.", "आशावादी दृष्टिकोन आणि जिज्ञासा नवीन शिक्षणास प्रेरणा देईल.", "सकारात्मक सोच और जिज्ञासा नए ज्ञान की ओर ले जाएगी।", "સકારાત્મક વિચાર અને જિજ્ઞાસા નવા જ્ઞાન તરફ દોરી જશે."),
            LocalizedText("Mentors and spiritual reading bring valuable perspective.", "गुरूंचे मार्गदर्शन व उत्तम वाचनातून नवा दृष्टिकोन मिळेल.", "मार्गदर्शकों व सद्साहित्य से नई दिशा प्राप्त होगी।", "માર્ગદર્શકો અને સારા વાંચનથી નવી દિશા મળશે."),
            LocalizedText("Strong month for higher studies, teaching, and disciplined fitness.", "उच्च शिक्षण, अध्यापन आणि आरोग्यासाठी उत्साहवर्धक महिना.", "उच्च शिक्षा और अनुशासित दिनचर्या के लिए उत्तम माह।", "ઉચ્ચ શિક્ષણ અને આરોગ્ય માટે ઉત્સાહજનક મહિનો.")
        ),
        makeRashi(9, "♑", LocalizedText("Makara (Capricorn)", "मकर", "मकर", "મકર"), LocalizedText("Earth", "पृथ्वी", "पृथ्वी", "પૃથ્વી"), LocalizedText("Saturn", "शनी", "शनि", "શનિ"), LocalizedText("Royal Indigo", "गडद निळा", "गहरा नीला", "ઘેરો વાદળી"), "8",
            LocalizedText("Disciplined effort builds durable results; pace yourself wisely.", "शिस्तबद्ध कष्टांना शाश्वत यश मिळेल; आरोग्याकडे दुर्लक्ष करू नका.", "अनुशासित परिश्रम स्थायी सफलता देगा; समय का सदुपयोग करें।", "શિસ્તબદ્ધ મહેનત સ્થાયી સફળતા અપાવશે; આરોગ્યની કાળજી લો."),
            LocalizedText("Structured responsibilities advance steadily toward career milestones.", "कामातील सातत्यामुळे करिअरमध्ये भक्कम प्रगती होईल.", "करियर के लक्ष्यों की ओर ठोस प्रगति होगी।", "કારકિર્દીના લક્ષ્યો તરફ મજબૂત પ્રગતિ થશે."),
            LocalizedText("Patience in financial commitments yields dependable stability.", "आर्थिक व्यवहारात संयम ठेवल्यास स्थैर्य लाभेल.", "आर्थिक निर्णयों में धैर्य से स्थिरता प्राप्त होगी।", "નાણાકીય નિર્ણયોમાં ધીરજ રાખવાથી સ્થિરતા મળશે.")
        ),
        makeRashi(10, "♒", LocalizedText("Kumbha (Aquarius)", "कुंभ", "कुंभ", "કુંભ"), LocalizedText("Air", "वायू", "वायु", "વાયુ"), LocalizedText("Saturn", "शनी", "शनि", "શનિ"), LocalizedText("Teal Blue", "मोरपंखी निळा", "नीला", "વાદળી"), "8",
            LocalizedText("Original ideas spark helpful solutions for community and work.", "नाविन्यपूर्ण कल्पनांतून कामात व समाजकार्यात चांगले उपाय मिळतील.", "नवीन विचारों से कार्यक्षेत्र में सार्थक समाधान मिलेंगे।", "નવીન વિચારોથી કાર્યક્ષેત્રમાં સારા ઉકેલો મળશે."),
            LocalizedText("Group study, networking, and tech skills flourish this week.", "गटचर्चा, तंत्रज्ञान आणि नवीन कौशल्यांमध्ये प्रगती होईल.", "समूह अध्ययन और तकनीकी कौशल में उन्नति होगी।", "સમૂહ અભ્યાસ અને ટેકનિકલ કૌશલ્યમાં પ્રગતિ થશે."),
            LocalizedText("Balance forward-looking plans with grounded daily habits.", "भविष्याच्या योजनांसोबत दैनंदिन शिस्तीचा समतोल साधा.", "भविष्य की योजनाओं के साथ दैनिक अनुशासन बनाए रखें।", "ભવિષ્યના આયોજન સાથે દૈનિક શિસ્ત જાળવો.")
        ),
        makeRashi(11, "♓", LocalizedText("Meena (Pisces)", "मीन", "मीन", "મીન"), LocalizedText("Water", "जल", "जल", "જળ"), LocalizedText("Jupiter", "गुरू", "बृहस्पति", "ગુરુ"), LocalizedText("Saffron Gold", "पिवळा केशरी", "पीला केसरिया", "પીળો કેસરી"), "3",
            LocalizedText("Compassion and calm focus enrich spiritual practice and creative craft.", "संवेदनशीलता व शांत मन आध्यात्मिक व सृजनशील कामास बळ देईल.", "शांति और एकाग्रता आध्यात्मिक व रचनात्मक कार्यों को बल देगी।", "શાંતિ અને એકાગ્રતા આધ્યાત્મિક અને સર્જનાત્મક કાર્યોમાં બળ આપશે."),
            LocalizedText("Helpful support from family and mentors eases workload.", "कुटुंबीय व हितचिंतकांच्या सहकार्यामुळे कामाचा ताण कमी होईल.", "परिवार व शुभचिंतकों के सहयोग से कार्य सुगम होंगे।", "પરિવાર અને શુભચિંતકોના સહકારથી કામ સરળ બનશે."),
            LocalizedText("Prioritize restful sleep, mindful budgeting, and steady learning.", "पुरेशी झोप, नियोजित खर्च आणि सातत्यपूर्ण वाचनावर लक्ष द्या.", "अच्छी नींद, संतुलित बजट और अध्ययन पर ध्यान दें।", "પૂરતી ઊંઘ, સંતુલિત બજેટ અને અભ્યાસ પર ધ્યાન આપો.")
        )
    )

    private fun makeRashi(
        index: Int,
        symbol: String,
        name: LocalizedText,
        element: LocalizedText,
        planet: LocalizedText,
        color: LocalizedText,
        luckyNum: String,
        daily: LocalizedText,
        weekly: LocalizedText,
        monthly: LocalizedText
    ): RashiInfo = RashiInfo(
        index = index,
        symbol = symbol,
        name = name,
        element = element,
        rulingPlanet = planet,
        luckyColor = color,
        luckyNumber = luckyNum,
        dailyGuidance = daily,
        weeklyGuidance = weekly,
        monthlyGuidance = monthly,
        career = LocalizedText("Focus on steady delivery and transparent teamwork.", "कामात सातत्य व सहकाऱ्यांशी पारदर्शक संवाद ठेवा.", "कार्यक्षेत्र में निरंतरता और टीम सहयोग से सफलता मिलेगी।", "કાર્યક્ષેત્રમાં સતત પ્રયાસ અને સહકારથી સફળતા મળશે."),
        education = LocalizedText("Revise core concepts in quiet morning hours.", "सकाळच्या शांत वेळेत मूलभूत संकल्पनांची उजळणी फायदेशीर ठरेल.", "प्रातःकाल शांत मन से अध्ययन व रिवीजन उत्तम रहेगा।", "સવારના શાંત સમયે અભ્યાસ અને પુનરાવર્તન ઉત્તમ રહેશે."),
        finance = LocalizedText("Prefer planned savings over impulsive purchases.", "अनावश्यक खर्चापेक्षा नियोजित बचतीस प्राधान्य द्या.", "अनावश्यक व्यय से बचकर सुनियोजित बचत करें।", "બિનજરૂરી ખર્ચ ટાળી આયોજનબદ્ધ બચત કરો."),
        family = LocalizedText("Spend unhurried time listening to elders and children.", "कुटुंबातील ज्येष्ठ व मुलांसोबत आनंददायी वेळ घालवा.", "परिवार के वरिष्ठों व बच्चों के साथ मधुर समय बिताएं।", "પરિવારના વડીલો અને બાળકો સાથે આનંદમય સમય વિતાવો."),
        health = LocalizedText("Stay hydrated, walk 25 minutes, and follow seasonal diet.", "भरपूर पाणी प्या, नियमित चालण्याचा व्यायाम व ऋतूनुसार आहार घ्या.", "पर्याप्त जल, प्रातः भ्रमण और ऋतु अनुकूल आहार अपनाएं।", "પૂરતું પાણી, નિયમિત ચાલવું અને ઋતુ મુજબ આહાર લો.")
    )

    // Previous Pages (मागील पाने) — Traditional Digital Calendar Magazine Articles
    val heritageArticles: List<HeritageArticle> = listOf(
        HeritageArticle(
            id = "art_hemant_ritucharya", month = 12, category = ArticleCategory.HEALTH,
            title = LocalizedText("Hemant Ritucharya: Winter Wellness & Ayurveda", "हेमंत ऋतुचर्या: हिवाळ्यातील आरोग्य व आयुर्वेद", "हेमंत ऋतुचर्या: शीतकालीन स्वास्थ्य एवं आयुर्वेद", "હેમંત ઋતુચર્યા: શિયાળામાં આરોગ્ય અને આયુર્વેદ"),
            subtitle = LocalizedText("How Indian seasonal wisdom strengthens immunity during Margashirsha & Pausha.", "मार्गशीर्ष व पौष महिन्यात रोगप्रतिकारशक्ती वाढवण्याचे पारंपरिक उपाय.", "मार्गशीर्ष और पौष मास में रोग प्रतिरोधक क्षमता बढ़ाने के आयुर्वेदिक सूत्र।", "માગશર અને પોષ માસમાં રોગપ્રતિકારક શક્તિ વધારવાના આયુર્વેદિક ઉપાયો."),
            body = LocalizedText(
                "According to Charaka Samhita, digestive fire (Jatharagni) is naturally strongest during Hemant Ritu (late November to mid-January). Morning sesame oil Abhyanga (self-massage), warm sunlight exposure, freshly prepared Bajra or Jowar bhakri, white sesame, jaggery, dry ginger, and seasonal green leafy vegetables nourish tissues deeply. Avoid skipping breakfast or drinking chilled beverages early in the morning.",
                "चरक संहितेनुसार हेमंत ऋतूत (मार्गशीर्ष-पौष) शरीरातील जठराग्नी नैसर्गिकरीत्या प्रदीप्त असतो. पहाटे तीळ तेलाने अभ्यंगस्नान, कोवळे ऊन घेणे, बाजरीची भाकरी, तीळ-गूळ, डिंक लाडू, सुंठ, आवळा आणि ताज्या हिरव्या पालेभाज्यांचा आहारात समावेश केल्यास वर्षभराची ऊर्जा व रोगप्रतिकारशक्ती मजबूत होते. थंड पेये व अति उपवास टाळावेत.",
                "चरक संहिता के अनुसार हेमंत ऋतु (मार्गशीर्ष-पौष) में जठराग्नि स्वाभाविक रूप से प्रबल होती है। प्रातः तिल के तेल से अभ्यंग, गुनगुनी धूप, बाजरे की रोटी, तिल-गुड़, आंवला व ताजी हरी सब्जियों का सेवन शरीर को वर्षभर के लिए बल प्रदान करता है।",
                "ચરક સંહિતા મુજબ હેમંત ઋતુમાં જઠરાગ્નિ પ્રબળ હોય છે. સવારે તલના તેલનું અભ્યંગ, તડકાનું સેવન, બાજરીનો રોટલો, તલ-ગોળ, અડદિયા અને લીલા શાકભાજીનું સેવન આખા વર્ષ માટે શક્તિ આપે છે."
            ),
            readMinutes = 3,
            sourceRef = "Ayurveda Classical Texts (Charaka Samhita)"
        ),
        HeritageArticle(
            id = "art_rabi_sheti", month = 12, category = ArticleCategory.AGRICULTURE,
            title = LocalizedText("Rabi Crop Care & Water Conservation in December", "रब्बी हंगाम पिक व्यवस्थापन व जलसंधारण", "रबी फसल प्रबंधन एवं जल संरक्षण", "રવિ પાક વ્યવસ્થાપન અને જળસંરક્ષણ"),
            subtitle = LocalizedText("Practical seasonal guidance for Jowar, Gram (Harbhara), Wheat & Drip Irrigation.", "रब्बी ज्वारी, हरभरा, गहू पिकांची काळजी व ठिबक सिंचन टिप्स.", "रबी ज्वार, चना, गेहूं की देखभाल व सूक्ष्म सिंचाई मार्गदर्शन।", "ઘઉં, ચણા અને જુવારની કાળજી તથા ટપક સિંચાઈ માર્ગદર્શન."),
            body = LocalizedText(
                "During December, cool nights and morning dew benefit Rabi wheat, gram (Chana), and sorghum (Jowar). Apply critical irrigation at crown-root initiation (21 days after sowing) for wheat, while avoiding excess watering in gram during flowering to prevent wilt. Mulching orchard basins with dried crop residue conserves soil moisture by up to 30%.",
                "डिसेंबरमधील थंड रात्री आणि पहाटेचे दव रब्बी गहू, हरभरा आणि ज्वारीसाठी पोषक असतात. गव्हास पेरणीनंतर २१ दिवसांनी मुकुटमुळे फुटण्याच्या अवस्थेत पहिले पाणी द्यावे. हरभरा फुलोऱ्यात असताना अतिरिक्त पाणी टाळावे, जेणेकरून मर रोग होणार नाही. फळबागांमध्ये आच्छादनामुळे (मल्चिंग) जमिनीतील ओलावा ३० टक्क्यांपर्यंत टिकून राहतो.",
                "दिसंबर की ठंडी रातें गेहूं, चना और रबी ज्वार के लिए लाभकारी होती हैं। गेहूं में बुवाई के 21 दिन बाद शीर्ष जड़ अवस्था में सिंचाई आवश्यक है। चने में फूल आते समय अधिक पानी देने से बचें।",
                "ડિસેમ્બરની ઠંડી ઘઉં અને ચણા માટે લાભદાયી છે. ઘઉંમાં વાવણીના ૨૧ દિવસ બાદ પ્રથમ પિયત જરૂરી છે. બાગાયતી પાકોમાં મલ્ચિંગથી જમીનનો ભેજ ૩૦% સુધી જળવાઈ રહે છે."
            ),
            readMinutes = 4,
            sourceRef = "ICAR / Maharashtra Krishi Vibhag Advisory"
        ),
        HeritageArticle(
            id = "art_tilgul_recipe", month = 1, category = ArticleCategory.RECIPE,
            title = LocalizedText("Traditional Til-Gul Ladoo & Bajra Bhakri", "पारंपरिक तीळगुळाचे लाडू व बाजरीची भाकरी", "पारंपरिक तिल-गुड़ लड्डू एवं बाजरा रोटी", "પરંપરાગત તલ-ગોળના લાડુ અને બાજરીનો રોટલો"),
            subtitle = LocalizedText("Nutritious winter recipe rich in calcium, iron, and warming sesame oils.", "कॅल्शियम आणि लोहाने समृद्ध पारंपरिक हिवाळी पाककृती.", "कैल्शियम और आयरन से भरपूर शीतकालीन पारंपरिक व्यंजन।", "કેલ્શિયમ અને આયર્નથી ભરપૂર શિયાળુ પરંપરાગત વાનગી."),
            body = LocalizedText(
                "Dry-roast 1 cup unpolished white sesame seeds on low flame until aromatic and lightly puffed. Roast 1/4 cup crushed peanuts separately. Melt 1 cup sticky Chikicha Gul (jaggery) with 1 tsp pure ghee until soft-ball consistency. Fold in sesame, peanuts, and cardamom powder, then shape warm ladoos with lightly moistened palms.",
                "१ वाटी गावरान पांढरे तीळ मंद आचेवर खमंग भाजून घ्या. पाव वाटी भाजलेल्या शेंगदाण्याचा जाडसर कूट तयार करा. कढईत १ चमचा साजूक तुपावर १ वाटी चिक्कीचा गूळ वितळवून पाक तयार करा. त्यात तीळ, शेंगदाणा कूट व वेलची पूड मिसळून मिश्रण कोमट असतानाच हाताला किंचित पाणी लावून गोल लाडू वळा.",
                "1 कटोरी सफेद तिल को धीमी आंच पर भून लें। 1 चम्मच घी में 1 कटोरी गुड़ पिघलाकर भुने तिल, दरदरी मूंगफली व इलायची पाउडर मिलाएं और हल्के गर्म मिश्रण के लड्डू बनाएं।",
                "૧ વાટકી સફેદ તલને ધીમા તાપે શેકી લો. ૧ ચમચી ઘીમાં ૧ વાટકી ગોળ ઓગાળી શેકેલા તલ, સીંગદાણાનો ભૂકો અને એલચી ભેળવી ગરમાગરમ લાડુ વાળી લો."
            ),
            readMinutes = 2,
            sourceRef = "Kaalyogi Culinary Heritage"
        ),
        HeritageArticle(
            id = "art_saka_calendar", month = 3, category = ArticleCategory.GENERAL_KNOWLEDGE,
            title = LocalizedText("How the Indian National Saka Calendar Works", "भारतीय राष्ट्रीय शक संवत कॅलेंडर कसे कार्य करते?", "भारतीय राष्ट्रीय शक संवत कैलेंडर की वैज्ञानिक पद्धति", "ભારતીય રાષ્ટ્રીય શક સંવત કેલેન્ડર કેવી રીતે કાર્ય કરે છે?"),
            subtitle = LocalizedText("Adopted by Parliament on 22 March 1957 on the recommendation of the Saha Committee.", "डॉ. मेघनाद साहा समितीच्या शिफारशीवरून २२ मार्च १९५७ रोजी स्वीकारलेली कालगणना.", "डॉ. मेघनाद साहा समिति की अनुशंसा पर 22 मार्च 1957 को राष्ट्रीय कैलेंडर स्वीकृत।", "ડૉ. મેઘનાદ સાહા સમિતિની ભલામણથી ૨૨ માર્ચ ૧૯૫૭ના રોજ અપનાવાયેલું કેલેન્ડર."),
            body = LocalizedText(
                "Chaired by astrophysicist Prof. Meghnad Saha, the Calendar Reform Committee standardized the Indian National Calendar alongside the Gregorian calendar on 22 March 1957 (Chaitra 1, Saka 1879). It begins on the vernal equinox (22 March, or 21 March in leap years), keeping solar seasons perfectly aligned while Rashtriya Panchang computes lunar Tithis via modern astronomy (Drik Ganita).",
                "प्रख्यात खगोलशास्त्रज्ञ डॉ. मेघनाद साहा यांच्या अध्यक्षतेखालील समितीच्या शिफारशीवरून २२ मार्च १९५७ (चैत्र १, शके १८७९) रोजी भारतीय राष्ट्रीय पंचांग स्वीकारले गेले. याची सुरुवात वसंत संपाताला (२२ मार्च; लीप वर्षात २१ मार्च) होते, तर धार्मिक सणांसाठी दृक् गणित पद्धतीने चांद्र तिथी मोजल्या जातात.",
                "प्रख्यात वैज्ञानिक डॉ. मेघनाद साहा की अध्यक्षता वाली समिति की सिफारिश पर 22 मार्च 1957 को शक संवत को राष्ट्रीय कैलेंडर के रूप में अपनाया गया। यह विषुव दिवस (22 मार्च, लीप वर्ष में 21 मार्च) से प्रारंभ होता है।",
                "ખગોળશાસ્ત્રી ડૉ. મેઘનાદ સાહા સમિતિની ભલામણ પર ૨૨ માર્ચ ૧૯૫૭ના રોજ ભારતીય રાષ્ટ્રીય કેલેન્ડર (શક સંવત) અપનાવાયું. તેની શરૂઆત ૨૨ માર્ચ (લીપ વર્ષમાં ૨૧ માર્ચ) થી થાય છે."
            ),
            readMinutes = 3,
            sourceRef = "Calendar Reform Committee Report (1955) / IMD"
        ),
        HeritageArticle(
            id = "art_maharashtra_forts", month = 2, category = ArticleCategory.HISTORY,
            title = LocalizedText("Forts of Sahyadri: Maratha Military Architecture", "सह्याद्रीचे गडकोट: स्वराज्याचे अभेद्य दुर्गस्थापत्य", "सह्याद्री के दुर्ग: मराठा सैन्य वास्तुकला", "સહ્યાદ્રિના કિલ્લાઓ: મરાઠા દુર્ગ સ્થાપત્ય"),
            subtitle = LocalizedText("Strategic genius of Raigad, Pratapgad, Sindhudurg & water cistern systems.", "रायगड, प्रतापगड व सिंधुदुर्ग किल्ल्यांचे स्थापत्य आणि जलव्यवस्थापन.", "रायगढ़, प्रतापगढ़ एवं सिंधुदुर्ग की जल संरक्षण व दुर्ग नीति।", "રાયગઢ, પ્રતાપગઢ અને સિંધુદુર્ગ કિલ્લાનું સ્થાપત્ય અને જળવ્યવસ્થાપન."),
            body = LocalizedText(
                "Chhatrapati Shivaji Maharaj placed hill forts (Giridurg) and sea forts (Jaldurg) at the heart of Swarajya defense. Rock-cut cisterns (Taki), hidden bastions (Gomukhi entrances), and self-reliant granaries enabled garrisons to endure long sieges. The royal text Ajnapatra (1715) emphasizes that forts are the very essence of the kingdom.",
                "छत्रपती शिवाजी महाराजांनी गिरीदुर्ग व जलदुर्गांची अभेद्य साखळी उभारली. कातळात कोरलेली पाण्याची टाकी, गोमुखी प्रवेशद्वार रचना आणि धान्यकोठारे यामुळे किल्ले दीर्घकाळ स्वावलंबी राहत. रामचंद्रपंत अमात्य यांच्या 'आज्ञापत्रात' (१७१५) म्हटले आहे — 'संपूर्ण राज्याचे सार ते दुर्ग.'",
                "छत्रपति शिवाजी महाराज की दुर्ग नीति में गिरिदुर्ग और जलदुर्ग केंद्र में थे। चट्टानों को काटकर बनाए गए जल कुंड व गोमुखी प्रवेश द्वार आज भी अद्भुत अभियांत्रिकी के उदाहरण हैं।",
                "છત્રપતિ શિવાજી મહારાજે પર્વતીય અને જળ દુર્ગોની અજેય શૃંખલા બનાવી હતી. પથ્થર કોતરીને બનાવેલા પાણીના ટાંકા અને ગોમુખી પ્રવેશદ્વાર અદભૂત ઇજનેરી કલા છે."
            ),
            readMinutes = 4,
            sourceRef = "Ajnapatra (1715) / ASI Heritage Records"
        )
    )

    fun entriesForDate(month: Int, day: Int): List<DinvisheshEntry> {
        val mmDd = String.format(java.util.Locale.US, "%02d-%02d", month, day)
        return dinvisheshEntries.filter { it.monthDay == mmDd }
    }
}
