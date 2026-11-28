package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: dG1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3526dG1 {
    public static final Set a = AbstractC7835uU1.h("latest", "newest", "last", "recent", "new", "naya", "nayi", "nai", "nya", "sabse", "abhi", "abhi-abhi", "aakhri", "akhri", "pichhli", "pichli");
    public static final Set b = AbstractC7835uU1.h("video", "videos", "reel", "clip", "wali", "wala", "waali", "waala", "the", "my", "meri", "mera", "most", "one", "jo", "bani", "banayi", "hai", "ko", "ki", "ka");
    public static final Set c = Collections.singleton("clip");

    public static boolean a(String str) {
        List d0 = AbstractC1564Pa2.d0(str.toLowerCase(Locale.ROOT), new char[]{' ', '\t', ',', '.'}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        boolean isEmpty = arrayList.isEmpty();
        Set set = a;
        if (!isEmpty) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (!set.contains(str2) && !b.contains(str2)) {
                    return false;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (set.contains((String) it2.next())) {
                    break;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                if (c.contains((String) it3.next())) {
                    return false;
                }
            }
        }
        return true;
    }
}
