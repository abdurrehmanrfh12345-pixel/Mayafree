package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/* renamed from: Hv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0814Hv {
    public static final List a = TK.m("speaker", "spikar", "spiker", "speakar", "spikr", "speeker", "speekar", "speker", "spekar", "sipikar", "handsfree", "स्पीकर", "स्पिकर", "सपीकर");
    public static final Set b = AbstractC7835uU1.h("loud", "लाउड");
    public static final Set c = AbstractC7835uU1.h("normal", "normally", "earpiece", "नॉर्मल");
    public static final Set d = AbstractC7835uU1.h("kaan", "kan", "कान");
    public static final Set e = AbstractC7835uU1.h("pe", "par", "per", "pr", "se", "पर", "पे", "से");
    public static final Set f;
    public static final LinkedHashSet g;
    public static final Set h;
    public static final LinkedHashSet i;
    public static final Set j;
    public static final LinkedHashSet k;
    public static final Set l;

    static {
        Set h2 = AbstractC7835uU1.h("pe", "par", "per", "pr", "p", "se", "me", "mein", "ko", "ke", "on", "पर", "पे", "से", "में", "को", "के");
        Set h3 = AbstractC7835uU1.h("na", "naa", "ना", "न");
        f = h3;
        LinkedHashSet f2 = AbstractC7835uU1.f(h3, AbstractC7835uU1.h("mat", "nahi", "nahin", "nhi", "off", "band", "bina", "मत", "नहीं", "ऑफ", "ऑफ़", "बंद", "बिना"));
        g = f2;
        Set h4 = AbstractC7835uU1.h("bina", "binaa", "bagair", "without", "no", "not", "बिना");
        h = h4;
        i = AbstractC7835uU1.f(h4, AbstractC7835uU1.h("on", "the", "to", "in", "open"));
        Set h5 = AbstractC7835uU1.h("kar", "karo", "karna", "karke", "kardo", "karde", "kardena", "kariye", "kijiye", "karen", "do", "de", "dena", "dedo", "dijiye", "daal", "dal", "dalo", "daalo", "dalna", "daalna", "daaldo", "daldo", "daalde", "dalde", "daliye", "daaliye", "daalke", "dalke", "rakh", "rakho", "rakhna", "rakhdo", "rakhde", "rakhiye", "rakhke", "laga", "lagao", "lagana", "lagado", "lagade", "lagaiye", "lagake", "khol", "kholo", "kholna", "kholdo", "कर", "करो", "करना", "करके", "करें", "कीजिए", "दो", "दे", "देना", "दीजिए", "डाल", "डालो", "डालना", "डालदो", "डालिए", "रख", "रखो", "रखना", "रखिए", "लगा", "लगाओ", "लगाना", "लगाइए", "खोल", "खोलो");
        j = h5;
        k = AbstractC7835uU1.f(AbstractC7835uU1.f(AbstractC7835uU1.f(h2, f2), h5), AbstractC7835uU1.h("mode", "phone", "wala", "wale", "chalu", "chaalu", "open", "hi", "bhi", "मोड", "ऑन", "चालू", "ही", "भी"));
        l = AbstractC7835uU1.h("isko", "ise", "isse", "usko", "use", "ye", "yeh", "wo", "woh", "it", "this", "that", "call", "phone", "fone", "put", "please", "pls", "plz", "aur", "or", "and", "then", "phir", "fir", "to", "toh", "bhi", "hi", "yaar", "yar", "bhai", "boss", "maya", "ab", "jaldi", "zara", "jara", "ko", "ke", "le", "leke", "lekar", "lo", "is", "us", "ये", "यह", "वो", "इस", "उसे", "उसको", "इसको", "इसे", "कॉल", "फोन", "फ़ोन", "और", "तो", "भी", "ही", "यार", "भाई", "अब", "जल्दी", "को", "के", "ले", "लेके", "लो");
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0117, code lost:
    
        if (r8 == r5) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0125, code lost:
    
        if (defpackage.AbstractC0814Hv.e.contains(r3.get(r5 + 1)) != false) goto L129;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01c3 A[LOOP:4: B:80:0x01c3->B:82:0x01c7, LOOP_START, PHI: r6
      0x01c3: PHI (r6v5 int) = (r6v3 int), (r6v6 int) binds: [B:79:0x01c1, B:82:0x01c7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x018c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0606Fv a(String str) {
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5;
        Iterable v;
        C8954yy0 it;
        boolean z2;
        Iterable c8704xy0;
        C8954yy0 it2;
        int i6 = 0;
        List d0 = AbstractC1564Pa2.d0(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC1564Pa2.s0(Pattern.compile("\\s+").matcher(AbstractC1815Rl1.l("[^\\p{L}\\p{M}\\p{Nd}' ]", AbstractC2396Xa2.s(AbstractC2396Xa2.s(str.toLowerCase(Locale.ROOT), "\u200c", "", false), "\u200d", "", false), " ")).replaceAll(" ")).toString(), "loud speaker", "loudspeaker", false), "speaker phone", "speakerphone", false), "hands free", "handsfree", false), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            if (!AbstractC2396Xa2.p((String) obj)) {
                arrayList.add(obj);
            }
        }
        boolean isEmpty = arrayList.isEmpty();
        EnumC0710Gv enumC0710Gv = EnumC0710Gv.P;
        if (isEmpty) {
            return new C0606Fv(enumC0710Gv, str);
        }
        boolean[] zArr = new boolean[arrayList.size()];
        int i7 = 0;
        EnumC0710Gv enumC0710Gv2 = enumC0710Gv;
        while (i7 < arrayList.size()) {
            if (!b.contains(arrayList.get(i7))) {
                List list = a;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        if (AbstractC1564Pa2.x((CharSequence) arrayList.get(i7), (String) it3.next(), false)) {
                        }
                    }
                }
                z = false;
                boolean z3 = z && c.contains(arrayList.get(i7));
                boolean z4 = z && !z3 && d.contains(arrayList.get(i7));
                if (!z || z3 || z4) {
                    i2 = i7;
                    while (true) {
                        i3 = i2 + 1;
                        if (i3 >= arrayList.size() || i2 - i7 >= 7 || !k.contains(arrayList.get(i3))) {
                            break;
                        }
                        i2 = i3;
                    }
                    i4 = i7;
                    while (true) {
                        i5 = i4 - 1;
                        if (i5 < 0 || i7 - i4 >= 3 || zArr[i5] || !i.contains(arrayList.get(i5))) {
                            break;
                        }
                        i4--;
                    }
                    v = BU2.v(i4, i7);
                    if ((v instanceof Collection) || !((Collection) v).isEmpty()) {
                        it = v.iterator();
                        while (it.P) {
                            if (h.contains(arrayList.get(it.a()))) {
                                break;
                            }
                        }
                    }
                    c8704xy0 = new C8704xy0(i7 + 1, i2, 1);
                    if ((c8704xy0 instanceof Collection) || !((Collection) c8704xy0).isEmpty()) {
                        it2 = c8704xy0.iterator();
                        while (it2.P) {
                            int a2 = it2.a();
                            String str2 = (String) arrayList.get(a2);
                            if (!g.contains(str2) || (f.contains(str2) && a2 > 0 && j.contains(arrayList.get(a2 - 1)))) {
                            }
                            z2 = true;
                        }
                    }
                    z2 = false;
                    EnumC0710Gv enumC0710Gv3 = z == z2 ? EnumC0710Gv.N : EnumC0710Gv.O;
                    if (i4 <= i2) {
                        while (true) {
                            zArr[i4] = true;
                            if (i4 == i2) {
                                break;
                            }
                            i4++;
                        }
                    }
                    enumC0710Gv2 = enumC0710Gv3;
                    i7 = i3;
                }
                i7++;
            }
            z = true;
            if (z) {
            }
            if (z) {
            }
            if (!z) {
            }
            i2 = i7;
            while (true) {
                i3 = i2 + 1;
                if (i3 >= arrayList.size()) {
                    break;
                }
                break;
                i2 = i3;
            }
            i4 = i7;
            while (true) {
                i5 = i4 - 1;
                if (i5 < 0) {
                    break;
                }
                break;
                i4--;
            }
            v = BU2.v(i4, i7);
            if (v instanceof Collection) {
            }
            it = v.iterator();
            while (it.P) {
            }
            c8704xy0 = new C8704xy0(i7 + 1, i2, 1);
            if (c8704xy0 instanceof Collection) {
            }
            it2 = c8704xy0.iterator();
            while (it2.P) {
            }
            z2 = false;
            if (z == z2) {
            }
            if (i4 <= i2) {
            }
            enumC0710Gv2 = enumC0710Gv3;
            i7 = i3;
        }
        if (enumC0710Gv2 == enumC0710Gv) {
            return new C0606Fv(enumC0710Gv, str);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            Object next = it4.next();
            int i8 = i6 + 1;
            if (i6 < 0) {
                TK.s();
                throw null;
            }
            if (!zArr[i6]) {
                arrayList2.add(next);
            }
            i6 = i8;
        }
        return new C0606Fv(enumC0710Gv2, SK.R(arrayList2, " ", null, null, null, 62));
    }
}
