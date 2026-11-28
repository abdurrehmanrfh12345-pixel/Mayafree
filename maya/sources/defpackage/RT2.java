package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class RT2 {
    public static C1854Rv0 a;

    public static String a(String str) {
        return AbstractC1564Pa2.s0(AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(str).toString(), '\"', 8220, 8221)).toString();
    }

    public static final int b(int i, int i2, int i3) {
        if (i3 > 0) {
            if (i >= i2) {
                return i2;
            }
            int i4 = i2 % i3;
            if (i4 < 0) {
                i4 += i3;
            }
            int i5 = i % i3;
            if (i5 < 0) {
                i5 += i3;
            }
            int i6 = (i4 - i5) % i3;
            if (i6 < 0) {
                i6 += i3;
            }
            return i2 - i6;
        }
        if (i3 >= 0) {
            throw new IllegalArgumentException("Step is zero.");
        }
        if (i <= i2) {
            return i2;
        }
        int i7 = -i3;
        int i8 = i % i7;
        if (i8 < 0) {
            i8 += i7;
        }
        int i9 = i2 % i7;
        if (i9 < 0) {
            i9 += i7;
        }
        int i10 = (i8 - i9) % i7;
        if (i10 < 0) {
            i10 += i7;
        }
        return i2 + i10;
    }

    public static String c(HashMap hashMap, Set set) {
        String str;
        Iterator it = set.iterator();
        do {
            str = null;
            if (!it.hasNext()) {
                break;
            }
            StringBuilder sb = (StringBuilder) hashMap.get((String) it.next());
            if (sb != null) {
                str = sb.toString();
            }
        } while (str == null);
        return str == null ? "" : str;
    }

    public static String d(String str) {
        int K;
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (!AbstractC2396Xa2.u(obj, "```", false) || (K = AbstractC1564Pa2.K(obj, '\n', 0, false, 6)) < 0) {
            return obj;
        }
        int O = AbstractC1564Pa2.O(6, obj, "```", false);
        return O <= K ? AbstractC1564Pa2.s0(obj.substring(K + 1)).toString() : AbstractC1564Pa2.s0(obj.substring(K + 1, O)).toString();
    }

    public static String e(ED2 ed2, String str, String str2, ArrayList arrayList, List list) {
        String c;
        String R;
        String obj = AbstractC1564Pa2.s0(str2).toString();
        if (AbstractC2396Xa2.p(obj)) {
            C6909qm2 c6909qm2 = C6909qm2.a;
            obj = C6909qm2.c("wikiEmptyPage", new C1727Qp1[0]);
            if (obj == null) {
                return null;
            }
        }
        if (list.isEmpty()) {
            c = "";
        } else {
            C6909qm2 c6909qm22 = C6909qm2.a;
            c = C6909qm2.c("wikiFacts", new C1727Qp1("lines", SK.R(list, "\n", null, null, C4514hC2.a0, 30)));
            if (c == null) {
                return null;
            }
        }
        if (arrayList.isEmpty()) {
            C6909qm2 c6909qm23 = C6909qm2.a;
            R = C6909qm2.c("wikiNoEvidence", new C1727Qp1[0]);
            if (R == null) {
                return null;
            }
        } else {
            R = SK.R(arrayList, "\n", null, null, C4514hC2.Z, 30);
        }
        C6909qm2 c6909qm24 = C6909qm2.a;
        String c2 = C6909qm2.c("wikiUser", new C1727Qp1("key", ed2.N), new C1727Qp1("title", ed2.O), new C1727Qp1("brief", ed2.P), new C1727Qp1("callName", str), new C1727Qp1("current", obj), new C1727Qp1("facts", c), new C1727Qp1("evidence", R));
        if (c2 != null) {
            return AbstractC1564Pa2.s0(c2).toString();
        }
        return null;
    }
}
