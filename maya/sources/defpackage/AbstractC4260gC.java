package defpackage;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* renamed from: gC, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4260gC {
    public static final List a = SK.q0(new C8704xy0(1, 8, 1));
    public static final C7314sP0 b;
    public static final C7314sP0 c;

    static {
        C7314sP0 c7314sP0 = new C7314sP0();
        b(c7314sP0, 0, "zero", "shunya", "shoonya", "sunya", "शून्य", "शुन्य", "সূন্য", "শূন্য");
        b(c7314sP0, 1, "one", "won", "ek", "ekk", "एक", "এক");
        b(c7314sP0, 2, "two", "to", "too", "do", "doh", "दो", "दुई", "dui", "দুই", "দু");
        b(c7314sP0, 3, "three", "tree", "teen", "tin", "तीन", "তিন");
        b(c7314sP0, 4, "four", "for", "char", "chaar", "चार", "চার");
        b(c7314sP0, 5, "five", "paanch", "panch", "paach", "पांच", "पाच", "পাঁচ", "পাংচ", "পাচ");
        b(c7314sP0, 6, "six", "chhe", "che", "chhah", "chah", "chhai", "chha", "chhoy", "chhay", "छह", "छः", "छे", "छै", "छ", "छय", "ছয়", "ছয়", "ছয়");
        b(c7314sP0, 7, "seven", "saat", "sat", "सात", "সাত");
        b(c7314sP0, 8, "eight", "aath", "ath", "aat", "आठ", "আট");
        b = c7314sP0.b();
        C7314sP0 c7314sP02 = new C7314sP0();
        a(c7314sP02, EnumC3758eC.O, "red", "laal", "lal", "लाल", "লাল", "rato", "रातो");
        a(c7314sP02, EnumC3758eC.P, "blue", "neela", "nila", "neeli", "nili", "neela", "नीला", "नीली", "निला", "নীল", "নীলা", "নিল", "निलो");
        a(c7314sP02, EnumC3758eC.Q, "green", "hara", "hari", "harra", "हरा", "हरी", "সবুজ", "sobuj", "sabuj", "हरियो");
        a(c7314sP02, EnumC3758eC.R, "yellow", "peela", "pila", "peeli", "pili", "पीला", "पीली", "पिला", "হলুদ", "holud", "halud", "पहेंलो", "पहेलो");
        a(c7314sP02, EnumC3758eC.S, "white", "safed", "safaid", "sufed", "सफेद", "सफ़ेद", "सफैद", "সাদা", "shada", "sada", "सेतो");
        a(c7314sP02, EnumC3758eC.T, "black", "kaala", "kala", "kaali", "kali", "काला", "काली", "কালো", "kalo", "कालो");
        c = c7314sP02.b();
    }

    public static final void a(C7314sP0 c7314sP0, EnumC3758eC enumC3758eC, String... strArr) {
        for (String str : strArr) {
            c7314sP0.put(c(str), enumC3758eC);
        }
    }

    public static final void b(C7314sP0 c7314sP0, int i, String... strArr) {
        for (String str : strArr) {
            c7314sP0.put(c(str), Integer.valueOf(i));
        }
    }

    public static String c(String str) {
        return AbstractC2396Xa2.s(AbstractC2396Xa2.s(Normalizer.normalize(str, Normalizer.Form.NFC).toLowerCase(Locale.ROOT), "़", "", false), "়", "", false).replace((char) 2305, (char) 2306).replace((char) 2433, (char) 2434);
    }

    public static C4009fC d(DE1 de1, C4009fC c4009fC) {
        C4009fC c4009fC2;
        do {
            List r0 = SK.r0(a);
            for (int l = TK.l(r0); l > 0; l--) {
                int f = de1.f(l + 1);
                ArrayList arrayList = (ArrayList) r0;
                arrayList.set(f, arrayList.set(l, arrayList.get(f)));
            }
            List l0 = SK.l0(r0, 3);
            C2980b50 c2980b50 = EnumC3758eC.V;
            c4009fC2 = new C4009fC(l0, (EnumC3758eC) c2980b50.get(de1.f(c2980b50.d())));
        } while (c4009fC2.equals(c4009fC));
        return c4009fC2;
    }
}
