package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: yZ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8856yZ2 {
    public static ArrayList a(String str) {
        List d0 = AbstractC1564Pa2.d0(str, new char[]{','}, 0, 6);
        ArrayList arrayList = new ArrayList(UK.t(d0, 10));
        Iterator it = d0.iterator();
        while (it.hasNext()) {
            arrayList.add(e((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((String) next).length() > 0) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    public static final boolean b(int i, int i2) {
        return i == i2;
    }

    public static int c(String str, String str2) {
        String obj = str != null ? AbstractC1564Pa2.s0(str).toString() : null;
        if (obj == null) {
            obj = "";
        }
        if (obj.length() == 0) {
            return 1;
        }
        if (obj.equalsIgnoreCase(AbstractC1564Pa2.s0(str2).toString())) {
            return 2;
        }
        String e = e(str2);
        if (e.length() == 0) {
            return 3;
        }
        if (e(obj).equals(e)) {
            return 2;
        }
        ArrayList a = a(obj);
        if (a.size() != 1) {
            return 3;
        }
        String str3 = (String) a.get(0);
        if (AbstractC3849eY2.c(str3, e)) {
            return 2;
        }
        return ((AbstractC2396Xa2.m(obj, "…", false) || AbstractC2396Xa2.m(obj, "...", false)) && str3.length() >= 3 && AbstractC2396Xa2.u(e, str3, false)) ? 2 : 3;
    }

    public static String d(String str) {
        List d0 = AbstractC1564Pa2.d0(str.toLowerCase(Locale.ROOT), new char[]{' ', '\t', '\n', 160}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return SK.R(arrayList, " ", null, null, null, 62);
    }

    public static String e(String str) {
        String d = d(str);
        int length = d.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = !Character.isLetterOrDigit(d.charAt(!z ? i : length));
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        return d(d.subSequence(i, length + 1).toString());
    }
}
