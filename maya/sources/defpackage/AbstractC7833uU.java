package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* renamed from: uU, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7833uU {
    public static final Set a;
    public static final Set b;
    public static final LinkedHashSet c;
    public static final Set d;

    static {
        Set h = AbstractC7835uU1.h("chup", "chupp", "chuup", "khamosh", "khamoosh", "khaamosh", "quiet", "shh", "shhh", "shhhh", "silence");
        a = h;
        b = AbstractC7835uU1.h("bolo", "bol", "bolna", "bolana", "boliye", "bolie");
        c = AbstractC7835uU1.f(AbstractC7835uU1.h("ruk", "ruko", "rukna", "rukana", "rukiye", "rukie", "rukja", "rukjao", "wait", "abort", "hold", "bas", "stop", "staap", "stap", "enough", "chhodo", "chodo", "rehne", "rahne", "rahane", "band", "bandh", "cancel", "shut", "up"), h);
        d = AbstractC7835uU1.h("arre", "are", "arey", "abe", "oye", "oy", "hey", "maya", "yaar", "yar", "bhai", "jaan", "babu", "baby", "please", "plz", "pliz", "ok", "okay", "achha", "acha", "accha", "haan", "han", "ha", "ab", "abhi", "zara", "jara", "thoda", "ek", "second", "sekand", "minute", "minat", "min", "na", "naa", "to", "toh", "ho", "jao", "ja", "jaa", "jaao", "karo", "kar", "kardo", "do", "de", "dijiye", "it", "now", "this", "that", "on", "ye", "yeh", "sab", "tum", "tu", "aap", "hi", "bilkul", "ekdum", "please", "re", "ji");
    }

    public static int a(String str) {
        int i = 0;
        List d0 = AbstractC1564Pa2.d0(AbstractC5749m82.h(AbstractC5749m82.e(str)), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            boolean c2 = S91.c(str);
            Set set = d;
            Set set2 = b;
            if (!c2) {
                for (int i2 = 0; i2 < arrayList.size() && i2 <= 4; i2++) {
                    String str2 = (String) arrayList.get(i2);
                    if (!a.contains(str2) && ((!TX2.b(str2, "shut") || !TX2.b(SK.N(i2 + 1, arrayList), "up")) && (!TX2.b(str2, "mat") || !SK.D(set2, SK.N(i2 + 1, arrayList))))) {
                        if (!set.contains(str2)) {
                            break;
                        }
                    }
                }
            }
            while (i < arrayList.size()) {
                String str3 = (String) arrayList.get(i);
                if (TX2.b(str3, "mat") && SK.D(set2, SK.N(i + 1, arrayList))) {
                    i += 2;
                } else if (c.contains(str3) || set.contains(str3)) {
                    i++;
                }
            }
            return 2;
        }
        return 1;
    }
}
