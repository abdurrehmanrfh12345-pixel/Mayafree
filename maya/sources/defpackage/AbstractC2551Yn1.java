package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: Yn1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2551Yn1 {
    public static final List a = TK.m("sahi hai", "sahi kiya", "bilkul sahi", "ekdum sahi", "perfect hai", "badhiya", "bahut badhiya", "shabash", "wah", "mast", "zabardast", "thank you", "thanks", "shukriya", "dhanyavaad", "ho gaya", "hogaya", "mil gaya", "milgaya", "kaam ho gaya", "kaam hogaya", "yes", "yep", "yeah", "haan", "haa", "hanji", "haanji", "ji haan", "theek hai", "thik hai", "ok", "okay", "achha", "acha", "great", "good", "sahi", "correct", "nice", "हाँ", "हां", "सही", "ठीक है", "बढ़िया", "धन्यवाद", "शुक्रिया");
    public static final List b = TK.m("nahi chahiye", "nahi karna", "mat karo", "rehne do", "rahne do", "chhodo", "chodo", "band karo", "ruko", "ruk jao", "stop", "kaun bola", "maine nahi bola", "kisne bola", "no", "nope", "dont", "don't", "cancel", "forget it", "never mind", "nahi", "nah", "na", "नहीं", "मत करो", "रहने दो", "बंद करो", "रुको");
    public static final List c = TK.m("galat", "galat hai", "wrong", "not that", "wo nahi", "ye nahi", "dobara", "phir se", "fir se", "again", "retry", "maine kaha tha", "maine bola tha", "i said", "matlab", "actually", "arre nahi", "गलत", "दोबारा", "फिर से", "वो नहीं");
    public static final List d = TK.m("undo", "wapas", "wapas karo", "vapas", "revert", "hata do", "hatado", "delete karo", "cancel karo", "ulta karo", "वापस", "हटा दो", "रद्द");
    public static final Set e = AbstractC7835uU1.h("nahi", "nahin", "na", "mat", "no", "not", "dont", "don't", "never", "नहीं", "मत", "ना");
    public static final List f = TK.m(" ab ", " aur ", " phir ", " fir ", " next ", " now ", " then ", " अब ", " और ", " फिर ");

    /* JADX WARN: Removed duplicated region for block: B:25:0x0049 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[LOOP:0: B:8:0x0010->B:27:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(String str, ArrayList arrayList, List list) {
        boolean x;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!AbstractC1564Pa2.y(str2, ' ') && str2.length() < 5) {
                for (int i = 0; i < str2.length(); i++) {
                    if (str2.charAt(i) <= 127) {
                    }
                }
                x = arrayList.contains(str2);
                if (!x) {
                    return true;
                }
            }
            x = AbstractC1564Pa2.x(str, str2, false);
            if (!x) {
            }
        }
        return false;
    }
}
