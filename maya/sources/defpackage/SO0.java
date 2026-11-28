package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class SO0 {
    public static final C6534pH1 a = new C6534pH1("[^\\p{L}\\p{M}\\p{N}]+");
    public static final C6534pH1 b = new C6534pH1("[^\\p{L}\\p{N}]+");

    public static Set a(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        ArrayList d0 = SK.d0(b.h(0, lowerCase), a.h(0, lowerCase));
        ArrayList arrayList = new ArrayList();
        Iterator it = d0.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((String) next).length() > 2) {
                arrayList.add(next);
            }
        }
        return SK.t0(arrayList);
    }
}
