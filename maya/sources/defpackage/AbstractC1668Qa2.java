package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: Qa2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC1668Qa2 extends AbstractC9107za {
    public static String h(String str) {
        int i;
        List S = AbstractC1564Pa2.S(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : S) {
            if (!AbstractC2396Xa2.p((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int length = str2.length();
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                }
                if (!AbstractC5857mZ2.c(str2.charAt(i))) {
                    break;
                }
                i++;
            }
            if (i == -1) {
                i = str2.length();
            }
            arrayList2.add(Integer.valueOf(i));
        }
        Integer num = (Integer) SK.Z(arrayList2);
        int intValue = num != null ? num.intValue() : 0;
        int length2 = str.length();
        S.size();
        int l = TK.l(S);
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = S.iterator();
        while (true) {
            if (!it2.hasNext()) {
                StringBuilder sb = new StringBuilder(length2);
                SK.Q(arrayList3, sb, "\n", null, 124);
                return sb.toString();
            }
            Object next = it2.next();
            int i2 = i + 1;
            if (i < 0) {
                TK.s();
                throw null;
            }
            String str3 = (String) next;
            String A = ((i == 0 || i == l) && AbstractC2396Xa2.p(str3)) ? null : AbstractC1564Pa2.A(intValue, str3);
            if (A != null) {
                arrayList3.add(A);
            }
            i = i2;
        }
    }

    public static String i(String str) {
        if (!(!AbstractC2396Xa2.p("|"))) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
        }
        List S = AbstractC1564Pa2.S(str);
        int length = str.length();
        S.size();
        int l = TK.l(S);
        ArrayList arrayList = new ArrayList();
        Iterator it = S.iterator();
        int i = 0;
        while (true) {
            String str2 = null;
            if (!it.hasNext()) {
                StringBuilder sb = new StringBuilder(length);
                SK.Q(arrayList, sb, "\n", null, 124);
                return sb.toString();
            }
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                TK.s();
                throw null;
            }
            String str3 = (String) next;
            if ((i != 0 && i != l) || !AbstractC2396Xa2.p(str3)) {
                int length2 = str3.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        i3 = -1;
                        break;
                    }
                    if (!AbstractC5857mZ2.c(str3.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                if (i3 != -1 && str3.startsWith("|", i3)) {
                    str2 = str3.substring(i3 + 1);
                }
                if (str2 == null) {
                    str2 = str3;
                }
            }
            if (str2 != null) {
                arrayList.add(str2);
            }
            i = i2;
        }
    }
}
