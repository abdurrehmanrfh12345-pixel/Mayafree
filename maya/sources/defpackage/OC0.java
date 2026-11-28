package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* loaded from: classes.dex */
public abstract class OC0 {
    public static final Map a;
    public static final List b;
    public static final List c;
    public static final List d;

    static {
        XC0 xc0 = XC0.X;
        C1727Qp1 c1727Qp1 = new C1727Qp1("amount spent", xc0);
        C1727Qp1 c1727Qp12 = new C1727Qp1("amount spent inr", xc0);
        C1727Qp1 c1727Qp13 = new C1727Qp1("spend", xc0);
        C1727Qp1 c1727Qp14 = new C1727Qp1("cost", xc0);
        C1727Qp1 c1727Qp15 = new C1727Qp1("ad spend", xc0);
        C1727Qp1 c1727Qp16 = new C1727Qp1("total spend", xc0);
        XC0 xc02 = XC0.V;
        C1727Qp1 c1727Qp17 = new C1727Qp1("results", xc02);
        C1727Qp1 c1727Qp18 = new C1727Qp1("leads", xc02);
        C1727Qp1 c1727Qp19 = new C1727Qp1("website leads", xc02);
        C1727Qp1 c1727Qp110 = new C1727Qp1("on-facebook leads", xc02);
        XC0 xc03 = XC0.W;
        C1727Qp1 c1727Qp111 = new C1727Qp1("conversions", xc03);
        C1727Qp1 c1727Qp112 = new C1727Qp1("all conv", xc03);
        C1727Qp1 c1727Qp113 = new C1727Qp1("conv", xc03);
        C1727Qp1 c1727Qp114 = new C1727Qp1("purchases", xc03);
        XC0 xc04 = XC0.S;
        C1727Qp1 c1727Qp115 = new C1727Qp1("impressions", xc04);
        C1727Qp1 c1727Qp116 = new C1727Qp1("impr", xc04);
        XC0 xc05 = XC0.U;
        C1727Qp1 c1727Qp117 = new C1727Qp1("clicks", xc05);
        C1727Qp1 c1727Qp118 = new C1727Qp1("link clicks", xc05);
        C1727Qp1 c1727Qp119 = new C1727Qp1("sessions", xc05);
        C1727Qp1 c1727Qp120 = new C1727Qp1("users", xc05);
        XC0 xc06 = XC0.R;
        C1727Qp1 c1727Qp121 = new C1727Qp1("reach", xc06);
        C1727Qp1 c1727Qp122 = new C1727Qp1("accounts reached", xc06);
        XC0 xc07 = XC0.T;
        C1727Qp1 c1727Qp123 = new C1727Qp1("post engagement", xc07);
        C1727Qp1 c1727Qp124 = new C1727Qp1("engagements", xc07);
        XC0 xc08 = XC0.Y;
        a = CP0.f(c1727Qp1, c1727Qp12, c1727Qp13, c1727Qp14, c1727Qp15, c1727Qp16, c1727Qp17, c1727Qp18, c1727Qp19, c1727Qp110, c1727Qp111, c1727Qp112, c1727Qp113, c1727Qp114, c1727Qp115, c1727Qp116, c1727Qp117, c1727Qp118, c1727Qp119, c1727Qp120, c1727Qp121, c1727Qp122, c1727Qp123, c1727Qp124, new C1727Qp1("revenue", xc08), new C1727Qp1("conv value", xc08), new C1727Qp1("purchase conversion value", xc08), new C1727Qp1("total revenue", xc08));
        b = TK.m("reporting starts", "start date", "week starting", "date start");
        c = TK.m("reporting ends", "end date", "date end");
        d = TK.m("date", "day", "reporting date");
    }

    public static LC0 a(String str) {
        Object obj;
        Object obj2;
        Object obj3;
        String obj4 = AbstractC1564Pa2.s0(AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(str).toString(), '\"').toLowerCase(Locale.ROOT).replace('_', ' ')).toString();
        if (obj4.length() == 0) {
            return null;
        }
        String v0 = AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(AbstractC1564Pa2.l0(obj4, '(', obj4)).toString(), '.', ':');
        Iterator it = b.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (TX2.b((String) obj, v0)) {
                break;
            }
        }
        if (((String) obj) != null) {
            return KC0.a;
        }
        Iterator it2 = c.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it2.next();
            if (TX2.b((String) obj2, v0)) {
                break;
            }
        }
        if (((String) obj2) != null) {
            return IC0.a;
        }
        Iterator it3 = d.iterator();
        while (true) {
            if (!it3.hasNext()) {
                obj3 = null;
                break;
            }
            obj3 = it3.next();
            if (TX2.b((String) obj3, v0)) {
                break;
            }
        }
        if (((String) obj3) != null) {
            return HC0.a;
        }
        XC0 xc0 = (XC0) a.get(v0);
        if (xc0 != null) {
            return new JC0(xc0);
        }
        XC0.Q.getClass();
        XC0 p = C2366Wt0.p(v0);
        if (p != null) {
            return new JC0(p);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0056, code lost:
    
        if (r12.size() == 3) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0058, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0059, code lost:
    
        r2 = defpackage.AbstractC2292Wa2.k(10, (java.lang.String) r12.get(0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0065, code lost:
    
        if (r2 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0067, code lost:
    
        r6 = r2.intValue();
        r2 = defpackage.AbstractC2292Wa2.k(10, (java.lang.String) r12.get(1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0075, code lost:
    
        if (r2 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0077, code lost:
    
        r2 = r2.intValue();
        r12 = defpackage.AbstractC2292Wa2.k(10, (java.lang.String) r12.get(2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0086, code lost:
    
        if (r12 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0088, code lost:
    
        r8 = r12.intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x008e, code lost:
    
        if (r6 < 2000) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0092, code lost:
    
        if (r6 > 2100) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0094, code lost:
    
        if (1 > r2) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0098, code lost:
    
        if (r2 >= 13) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x009a, code lost:
    
        if (1 > r8) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009c, code lost:
    
        if (r8 >= 32) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x009e, code lost:
    
        r12 = java.util.Calendar.getInstance(r13);
        r12.clear();
        r12.set(r6, r2 - 1, r8, 0, 0, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b6, code lost:
    
        return java.lang.Long.valueOf(r12.getTimeInMillis());
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x003a, code lost:
    
        if (r12.charAt(4) == '/') goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002b, code lost:
    
        if (r12.charAt(4) == '-') goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003c, code lost:
    
        r12 = defpackage.AbstractC1564Pa2.l0(r12, ' ', r12);
        r12 = defpackage.AbstractC1564Pa2.d0(defpackage.AbstractC1564Pa2.l0(r12, 'T', r12), new char[]{r5}, 0, 6);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Long b(String str, TimeZone timeZone) {
        String t0 = AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(str).toString(), '\"');
        if (t0.length() < 8) {
            return null;
        }
        char c2 = t0.length() > 4 ? '-' : '/';
        if (t0.length() > 4) {
        }
        return null;
    }

    public static String c(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!AbstractC2396Xa2.p((String) obj)) {
                arrayList.add(obj);
            }
        }
        String R = SK.R(SK.l0(arrayList, 3), ", ", null, null, C0619Fy0.a0, 30);
        return AbstractC2396Xa2.p(R) ? "CSV" : R;
    }

    public static ArrayList d(String str, char c2) {
        int i;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        boolean z = false;
        while (i2 < str.length()) {
            char charAt = str.charAt(i2);
            if (z && charAt == '\"' && (i = i2 + 1) < str.length() && str.charAt(i) == '\"') {
                sb.append('\"');
                i2 = i;
            } else if (charAt == '\"') {
                z = !z;
            } else if (charAt != c2 || z) {
                sb.append(charAt);
            } else {
                arrayList.add(sb.toString());
                sb.setLength(0);
            }
            i2++;
        }
        arrayList.add(sb.toString());
        return arrayList;
    }
}
