package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class YC0 {
    public static final List a = TK.m("rs.", "rs", "inr", "₹", "$");
    public static final List b = TK.m("rupees", "rupaye", "rupay", "rs.", "rs", "inr");
    public static final List c = TK.m(new C1727Qp1("crores", Double.valueOf(1.0E7d)), new C1727Qp1("crore", Double.valueOf(1.0E7d)), new C1727Qp1("cr", Double.valueOf(1.0E7d)), new C1727Qp1("lakhs", Double.valueOf(100000.0d)), new C1727Qp1("lakh", Double.valueOf(100000.0d)), new C1727Qp1("lacs", Double.valueOf(100000.0d)), new C1727Qp1("lac", Double.valueOf(100000.0d)), new C1727Qp1("million", Double.valueOf(1000000.0d)), new C1727Qp1("mn", Double.valueOf(1000000.0d)), new C1727Qp1("thousand", Double.valueOf(1000.0d)), new C1727Qp1("hazaar", Double.valueOf(1000.0d)), new C1727Qp1("k", Double.valueOf(1000.0d)));

    public static Double a(String str) {
        int i;
        double d;
        Double j;
        String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
        if (lowerCase.length() == 0) {
            return null;
        }
        Iterator it = a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            if (AbstractC2396Xa2.u(lowerCase, str2, false)) {
                lowerCase = AbstractC1564Pa2.s0(AbstractC1564Pa2.X(str2, lowerCase)).toString();
                break;
            }
        }
        Iterator it2 = b.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            String str3 = (String) it2.next();
            if (AbstractC2396Xa2.m(lowerCase, str3, false)) {
                lowerCase = AbstractC1564Pa2.s0(AbstractC1564Pa2.B(str3.length(), lowerCase)).toString();
                break;
            }
        }
        Iterator it3 = c.iterator();
        while (true) {
            if (!it3.hasNext()) {
                d = 1.0d;
                break;
            }
            C1727Qp1 c1727Qp1 = (C1727Qp1) it3.next();
            String str4 = (String) c1727Qp1.N;
            d = ((Number) c1727Qp1.O).doubleValue();
            if (AbstractC2396Xa2.m(lowerCase, str4, false)) {
                lowerCase = AbstractC1564Pa2.s0(AbstractC1564Pa2.B(str4.length(), lowerCase)).toString();
                break;
            }
        }
        StringBuilder sb = new StringBuilder();
        int length = lowerCase.length();
        int i2 = 0;
        for (i = 0; i < length; i++) {
            char charAt = lowerCase.charAt(i);
            if (Character.isDigit(charAt)) {
                sb.append(charAt);
            } else if (charAt == ',') {
                continue;
            } else {
                if (charAt != '.' || (i2 = i2 + 1) > 1) {
                    return null;
                }
                sb.append('.');
            }
        }
        if (sb.length() == 0 || TX2.b(sb.toString(), ".") || (j = AbstractC2188Va2.j(sb.toString())) == null) {
            return null;
        }
        double doubleValue = j.doubleValue() * d;
        if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue) || doubleValue < 0.0d) {
            return null;
        }
        return Double.valueOf(doubleValue);
    }
}
