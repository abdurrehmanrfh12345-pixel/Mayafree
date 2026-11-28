package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: bb2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3110bb2 {
    public static final List a = TK.m("unable to resolve host", "failed to connect", "no address associated", "network is unreachable", "connection refused", "timeout", "timed out", "software caused connection abort");
    public static final List b = TK.m("resource_exhausted", "quota", "exceeded", "rate limit", "insufficient", "credit", "billing", "payment");

    public static int a(String str, int i, boolean z) {
        int i2 = 3;
        if (i != 402 && i != 429) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            List list = b;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (AbstractC1564Pa2.x(lowerCase, (String) it.next(), false)) {
                        return 3;
                    }
                }
            }
            i2 = 2;
            if (i != 401 && i != 403) {
                if (z) {
                    return 1;
                }
                List list2 = a;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (AbstractC1564Pa2.x(lowerCase, (String) it2.next(), false)) {
                            return 4;
                        }
                    }
                }
            }
        }
        return i2;
    }
}
