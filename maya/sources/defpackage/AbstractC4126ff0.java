package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: ff0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4126ff0 {
    public static final Set a = AbstractC7835uU1.h("get_current_time", "go_to_sleep", "find_tool", "search_web", "set_user_name");
    public static volatile Set b = M30.N;

    public static boolean a(String str) {
        return AbstractC1508Om2.a.contains(str) || a.contains(str) || b.contains(str);
    }

    public static Set b(List list) {
        ArrayList arrayList = new ArrayList(UK.t(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC1564Pa2.s0((String) it.next()).toString().toLowerCase(Locale.ROOT));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            String str = (String) next;
            if (str.length() > 0 && str.length() <= 48) {
                int i = 0;
                while (true) {
                    if (i >= str.length()) {
                        arrayList2.add(next);
                        break;
                    }
                    char charAt = str.charAt(i);
                    if (charAt == '_' || (('a' <= charAt && charAt < '{') || ('0' <= charAt && charAt < ':'))) {
                        i++;
                    }
                }
            }
        }
        return SK.t0(arrayList2);
    }
}
