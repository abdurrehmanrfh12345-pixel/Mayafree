package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/* renamed from: ra2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7110ra2 {
    public static final Set a = AbstractC7835uU1.h("app", "apps", "aip", "application", "applications", "download", "install", "apk", "ka", "ki", "ke", "wala", "wali", "wale", "from", "se", "the", "on", "in");
    public static final C6534pH1 b = new C6534pH1("\\b(from |on |in )?(the )?(google )?play ?store\\b( se| par| pe| me| mein)?", EnumC6784qH1.IGNORE_CASE);

    public static String a(String str) {
        Set set;
        String obj = AbstractC1564Pa2.s0(str).toString();
        String obj2 = AbstractC1564Pa2.s0(b.g(obj, " ")).toString();
        if (obj2.length() == 0) {
            obj2 = obj;
        }
        int i = 0;
        List p = AbstractC8195vw.p("\\s+", 0, obj2);
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : p) {
            if (((String) obj3).length() > 0) {
                arrayList.add(obj3);
            }
        }
        int size = arrayList.size();
        while (true) {
            set = a;
            if (i >= size || !set.contains(b((String) arrayList.get(i)))) {
                break;
            }
            i++;
        }
        while (size > i && set.contains(b((String) arrayList.get(size - 1)))) {
            size--;
        }
        return size - i <= 0 ? obj : SK.R(arrayList.subList(i, size), " ", null, null, null, 62);
    }

    public static String b(String str) {
        return AbstractC1564Pa2.s0(Pattern.compile("[^\\p{L}\\p{N} ]+").matcher(str.toLowerCase(Locale.ROOT)).replaceAll("")).toString();
    }
}
