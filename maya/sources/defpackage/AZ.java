package defpackage;

import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class AZ {
    public static final C6534pH1 a;
    public static final C6534pH1 b;
    public static final C6534pH1 c;
    public static final C6534pH1 d;
    public static final C6534pH1 e;
    public static final C6534pH1 f;
    public static final C6534pH1 g;
    public static final C6534pH1 h;
    public static final C6534pH1 i;
    public static final C6534pH1 j;
    public static final C6534pH1 k;
    public static final char[] l;
    public static final List m;
    public static final List n;
    public static final Set o;

    static {
        EnumC6784qH1 enumC6784qH1 = EnumC6784qH1.IGNORE_CASE;
        a = new C6534pH1("\\b(maine|main ne|mene|mainne)\\b[^.!?\\n]{0,60}?\\b(kar|laga|lagaa|daal|dal|bhej|post|update|share|set|save|khol|chala|play|call|book|add|delete|hata|upload|send|on|off|band|change|lock|unlock|bana|install|baja|badha|kam|ghata|mute|unmute|type|tap|likh|record|cancel|dikha|note|rakh)\\w* ?(kar )?(diya|di|dia|diye|dii|diyaa)\\b(?! ?(tha|thi|the)\\b)", enumC6784qH1);
        b = new C6534pH1("(^|[.!?,\\n] *)((?!ne\\b)\\w+ ){0,3}(kar|laga|lagaa|daal|dal|bhej|post|update|share|set|save|khol|chala|play|call|book|add|delete|hata|upload|send|on|off|band|change|lock|unlock|bana|install|baja|badha|kam|ghata|mute|unmute|type|tap|likh|record|cancel|dikha|note|rakh)\\w* ?(kar )?(diya|di|dia|diye|dii|diyaa)\\b(?! ?(tha|thi|the)\\b)", enumC6784qH1);
        c = new C6534pH1("\\b(maine|main ne|mene|mainne)\\b[^.!?\\n]{0,80}?(?<!\\bnahi )(?<!\\bnahin )(?<!\\bnhi )(?<!\\bna )\\b(dabaya|dabaaya|dabayi|dabaye|dabai|daala|dala|daali|dali|daale|dale|bheja|bheji|bheje|khola|kholi|khole|chalaya|chalayi|chalaye|bajaya|bajayi|bajaye|bhara|bhari|bhare|hataya|hatayi|hataye|(tap|click|type|select|set|on|off|send|post|share|save|call|open|play|install|update|delete|submit|enter|press|search|upload|download|book|add|remove|record|cancel|mute|unmute|lock|unlock|band|chalu|scroll) (kiya|kiye|kia|ki))\\b(?! ?(tha|thi|the)\\b)", enumC6784qH1);
        d = new C6534pH1("\\bi( have|'ve)? (just )?(posted|sent|updated|shared|opened|played|called|saved|uploaded|booked)\\b", enumC6784qH1);
        e = new C6534pH1("\\b(tumne|tune|aapne|usne|unhone|unhonne|inhone|isne|kisne|humne|hamne|sabne)\\b|\\b(?!(main|mai|mein|me) ne\\b)\\w+ ne\\b", enumC6784qH1);
        f = new C6534pH1("\\b(mujhe|mujhko|mujhse)\\b", enumC6784qH1);
        g = new C6534pH1("(^|[^\\p{L}])(मैंने|मैं ने)[^.!?\\n।]{0,60}?(कर|लगा|डाल|भेज|पोस्ट|सेट|सेव|खोल|चला|बजा|बढ़ा|कम|बंद|लॉक|अनलॉक|बना|अपडेट|शेयर|हटा|डिलीट|ऑन|ऑफ|टाइप|टैप|लिख|म्यूट)[\\p{L}\\p{M}]* ?(कर )?(दिया|दी|दिए|दिये)(?![\\p{L}\\p{M}])(?! ?(था|थी|थे)(?!\\p{L}))");
        h = new C6534pH1("(^|[^\\p{L}])(मैंने|मैं ने)[^.!?\\n।]{0,80}?(?<!नहीं )(?<!नही )(?<![\\p{L}\\p{M}])(दबाया|दबाए|डाला|डाले|भेजा|खोला|बजाया|चलाया|(टैप|क्लिक|टाइप|कॉल|बंद|ऑन|ऑफ|सेंड|सेलेक्ट) (किया|किए|की))(?![\\p{L}\\p{M}])(?! ?(था|थी|थे)(?!\\p{L}))");
        i = new C6534pH1("(^|[.!?,\\n।] *)((?!ने(?![\\p{L}\\p{M}]))[\\p{L}\\p{M}]+ ){0,3}(कर|लगा|डाल|भेज|पोस्ट|सेट|सेव|खोल|चला|बजा|बढ़ा|कम|बंद|लॉक|अनलॉक|बना|अपडेट|शेयर|हटा|डिलीट|ऑन|ऑफ|टाइप|टैप|लिख|म्यूट)[\\p{L}\\p{M}]* ?(कर )?(दिया|दी|दिए|दिये)(?![\\p{L}\\p{M}])(?! ?(था|थी|थे)(?!\\p{L}))");
        j = new C6534pH1("(?<![\\p{L}\\p{M}])(तुमने|तूने|आपने|उसने|उन्होंने|इसने|इन्होंने|किसने|हमने|सबने)(?![\\p{L}\\p{M}])|(?<![\\p{L}\\p{M}])(?!मैं )[\\p{L}\\p{M}]+ ने(?![\\p{L}\\p{M}])");
        k = new C6534pH1("(?<![\\p{L}\\p{M}])(मुझे|मुझको)(?![\\p{L}\\p{M}])");
        l = new char[]{'.', '!', '?', '\n', 2404};
        m = TK.m(" rok diya ", " rok dia ", " rok di ", " rok diye ", " rok liya ", " rok li ", " roka ", " rok chuki ", " ruk gaya ", " ruk gayi ", " ruk gai ", " ruk gae ", " ruk gya ", " cancel kar diya ", " cancel kar di ", " cancel kiya ", " cancel ho gaya ", " cancel ho gayi ", " kainsal kar diya ", " kainsal kar di ", " kainsal kiya ", " kainsal ho gaya ", " kainsal ho gayi ", " rehne diya ", " rahne diya ", " rahane diya ", " rehne di ", " rahne di ", " rahane di ", " i stopped ", " stopped it ", " i cancelled ", " i canceled ", " cancelled it ", " canceled it ");
        n = TK.m(" nahi bheja ", " nahin bheja ", " nahi bheji ", " nahin bheji ", " nahi bheje ", " nahi gaya ", " nahin gaya ", " nahi gayi ", " nahin gayi ", " nahi gai ", " nahin gai ", " didn t send ", " did not send ", " not sent ", " wasn t sent ", " was not sent ");
        o = AbstractC7835uU1.h("nahi", "nahin", "na", "not");
    }

    public static boolean a(String str, C3577dT0 c3577dT0, boolean z) {
        int i2 = c3577dT0.b().O + 1;
        char[] cArr = l;
        int M = AbstractC1564Pa2.M(str, cArr, i2, false);
        if (M >= 0 && str.charAt(M) == '?') {
            return false;
        }
        C6534pH1 c6534pH1 = j;
        C6534pH1 c6534pH12 = e;
        if (z) {
            String group = c3577dT0.a.group();
            return !(c6534pH12.a(group) || c6534pH1.a(group));
        }
        int i3 = c3577dT0.b().N;
        if (!AbstractC6140ni.e(cArr, str.charAt(i3))) {
            i3 = AbstractC1564Pa2.Q(str, cArr, i3, false);
        }
        int i4 = i3 + 1;
        if (M < 0) {
            M = str.length();
        }
        String substring = str.substring(i4, M);
        return (c6534pH12.a(substring) || c6534pH1.a(substring) || f.a(substring) || k.a(substring)) ? false : true;
    }

    public static boolean b(String str, String str2) {
        int L = AbstractC1564Pa2.L(str, str2, 0, false, 6);
        while (L >= 0) {
            String obj = AbstractC1564Pa2.w0(str.substring(str2.length() + L)).toString();
            if (!o.contains(AbstractC1564Pa2.l0(obj, ' ', obj))) {
                return true;
            }
            L = AbstractC1564Pa2.L(str, str2, L + 1, false, 4);
        }
        return false;
    }
}
