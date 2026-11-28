package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class SU1 {
    public static final HashSet h;
    public final String[] a;
    public final String[] b;
    public final String[] c;
    public final String[] d;
    public final PU1[] e;
    public final int[][] f;
    public final JQ1 g;

    static {
        List m = TK.m("ka", "ki", "ke", "ko", "se", "me", "mein", "main", "mai", "pe", "par", "hai", "hain", "h", "he", "ho", "kaha", "kahan", "kahaan", "kidhar", "kaise", "kese", "kaisa", "kya", "kyu", "kyun", "kaun", "kon", "karu", "karun", "karo", "kar", "karna", "kare", "karte", "do", "de", "dena", "dijiye", "dikhao", "batao", "bata", "chahiye", "khol", "kholo", "kholna", "khulega", "milega", "milta", "mile", "wala", "wali", "wale", "mera", "meri", "mere", "mujhe", "muje", "apna", "apni", "ye", "yeh", "wo", "woh", "aur", "ya", "bhi", "to", "toh", "na", "ab", "abhi", "please", "plz", "pls", "band", "chalu", "badal", "badlo", "badalna", "badalni", "badle", "chahta", "chahti", "chahte", "dekhna", "dekho", "dikha", "lagao", "lagana", "karni", "karne", "kahi", "kidhar", "wahan", "yahan", "kar", "rakho", "rakhna", "the", "a", "an", "of", "in", "on", "off", "for", "where", "is", "are", "how", "my", "i", "can", "change", "set", "open", "find", "show", "turn", "enable", "disable", "setting", "settings", "want", "need", "go", "page", "option", "options", "where's", "wheres", "do", "does", "it", "me", "please", "maya");
        Set set = ZQ1.a;
        ArrayList arrayList = new ArrayList(UK.t(m, 10));
        Iterator it = m.iterator();
        while (it.hasNext()) {
            arrayList.add(ZQ1.b((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((String) next).length() > 0) {
                arrayList2.add(next);
            }
        }
        h = SK.o0(arrayList2);
    }

    public SU1(String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4, PU1[] pu1Arr, int[][] iArr, JQ1 jq1) {
        this.a = strArr;
        this.b = strArr2;
        this.c = strArr3;
        this.d = strArr4;
        this.e = pu1Arr;
        this.f = iArr;
        this.g = jq1;
    }

    public static float a(float[] fArr, PU1 pu1) {
        float f = 0.0f;
        for (int i : pu1.a) {
            float f2 = fArr[i];
            if (f2 > f) {
                f = f2;
            }
        }
        for (int i2 : pu1.b) {
            float f3 = fArr[i2];
            if (f3 > f) {
                f = f3;
            }
        }
        return f;
    }

    public final float[] b(String str, String str2, boolean z) {
        String str3 = null;
        if (z) {
            String h2 = ZQ1.h(str);
            if (h2.length() >= 3) {
                str3 = h2;
            }
        }
        HashMap hashMap = new HashMap();
        String[] strArr = this.b;
        int length = strArr.length;
        float[] fArr = new float[length];
        for (int i = 0; i < length; i++) {
            String str4 = strArr[i];
            Object obj = hashMap.get(str4);
            if (obj == null) {
                obj = Float.valueOf(AbstractC5607lZ2.h(str, strArr[i], str3, this.c[i]));
                hashMap.put(str4, obj);
            }
            float floatValue = ((Number) obj).floatValue();
            String str5 = this.d[i];
            if (floatValue > 0.0f && str2.length() != 0) {
                if (floatValue >= 1.0f && !str2.equals(str5)) {
                    floatValue = 0.93f;
                }
                if (floatValue < 0.96f && str2.length() >= 3 && str5.length() > str2.length() && AbstractC2396Xa2.u(str5, str2, false)) {
                    floatValue = 0.96f;
                }
            }
            fArr[i] = floatValue;
        }
        return fArr;
    }
}
