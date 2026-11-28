package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class EC0 {
    public static final Set a = AbstractC7835uU1.h("the", "and", "for", "service", "services", "best", "near");
    public static final Set b = AbstractC7835uU1.h("how", "what", "why", "when", "which", "can", "is", "does", "kya", "kaise", "kyu", "kyun", "kab", "kaun");
    public static final Set c = AbstractC7835uU1.h("kaise", "tips", "guide", "meaning", "matlab", "process", "steps", "benefits", "fayde", "side", "effects", "diy");
    public static final Set d = AbstractC7835uU1.h("vs", "versus", "review", "reviews", "comparison", "compare", "alternative", "alternatives", "rating");
    public static final Set e = AbstractC7835uU1.h("best", "top", "price", "cost", "charges", "charge", "rate", "rates", "fees", "fee", "quote", "quotation", "book", "booking", "buy", "hire", "contact", "number", "dealer", "dealers", "shop", "company", "agency", "package", "packages", "kitna", "daam", "kimat", "keemat", "offer", "discount", "emi", "cheap", "affordable", "sasta");

    public static ArrayList a(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        ArrayList arrayList = new ArrayList(lowerCase.length());
        int i = 0;
        while (true) {
            char c2 = ' ';
            if (i >= lowerCase.length()) {
                break;
            }
            char charAt = lowerCase.charAt(i);
            if (Character.isLetterOrDigit(charAt)) {
                c2 = charAt;
            }
            arrayList.add(Character.valueOf(c2));
            i++;
        }
        List d0 = AbstractC1564Pa2.d0(SK.R(arrayList, "", null, null, null, 62), new char[]{' '}, 0, 6);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : d0) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }
}
