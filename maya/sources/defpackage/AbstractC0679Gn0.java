package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: Gn0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0679Gn0 {
    public static final Set a = AbstractC7835uU1.h(",", "aur", "and", "tatha", "evam", "plus", "bhi");
    public static final Set b = AbstractC7835uU1.h("all", "sab", "sabhi", "sabko", "sari", "saari", "sare", "saare", "saara", "sara", "every", "everything", "har", "puri", "poori", "pure", "poore", "jitni", "jitne", "jo", "sb", "saaree");
    public static final Set c = AbstractC7835uU1.h("lights", "fans", "plugs", "bulbs", "switches", "devices", "lighte", "lightein", "lighten", "batti", "battiyan");
    public static final Set d = AbstractC7835uU1.h("the", "my", "mera", "meri", "mere", "wala", "wali", "wale", "ko", "ka", "ki", "ke", "device", "devices", "switch", "please", "plz", "ek", "do", "yeh", "ye", "woh", "wo", "abhi", "jal", "raha", "rahi", "rahe", "hai", "hain");
    public static final List e = TK.m("on", "chalu", "chaalu", "start", "open", "jala", "jalao", "jala do", "shuru", "laga", "lagao", "enable");
    public static final List f = TK.m("off", "band", "bandh", "stop karo", "close", "bujha", "bujhao", "disable", "hata");
    public static final List g = TK.m("toggle", "switch", "palat", "ulta");
    public static final List h = TK.m("blink", "flash", "jhapak", "jhapkao", "jhilmil", "on off", "chalu band", "band chalu");
    public static final List i = TK.m("chase", "party", "disco", "ek ek karke", "one by one", "sequence", "running");
    public static final List j = TK.m("cancel", "stop pattern", "pattern stop", "stop timer", "timer cancel", "rok do pattern");

    public static long a(double d2, double d3) {
        double d4 = d2 > 0.0d ? d2 : d3;
        if (d4 <= 0.0d) {
            return 0L;
        }
        return AbstractC4078fT0.f(BU2.j(d4, 0.3d, 3600.0d) * 1000);
    }

    public static ArrayList b(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = lowerCase.charAt(i2);
            if (Character.isLetterOrDigit(charAt)) {
                sb.append(charAt);
            } else if (charAt == ',' || charAt == '&' || charAt == '+' || charAt == '/' || charAt == ';') {
                c(sb, arrayList);
                arrayList.add(",");
            } else {
                c(sb, arrayList);
            }
        }
        c(sb, arrayList);
        return arrayList;
    }

    public static final void c(StringBuilder sb, ArrayList arrayList) {
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
            sb.setLength(0);
        }
    }

    public static ArrayList d(String str) {
        ArrayList b2 = b(str);
        ArrayList arrayList = new ArrayList();
        Iterator it = b2.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String str2 = (String) next;
            if (!TX2.b(str2, ",") && str2.length() > 1) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }
}
