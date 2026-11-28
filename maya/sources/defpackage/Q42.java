package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class Q42 {
    public static final C6534pH1 a = new C6534pH1("[\\s\\-_&.,'+]+");
    public static final C6534pH1 b = new C6534pH1("sa+n?p");
    public static final C6534pH1 c = new C6534pH1("s(ee|i)d?h?i");

    public static boolean a(String str) {
        String g = a.g(str.toLowerCase(Locale.ROOT), "");
        if (g.equals("snakes") || AbstractC1564Pa2.x(g, "snake", false) || AbstractC1564Pa2.x(g, "साँप", false) || AbstractC1564Pa2.x(g, "सांप", false) || AbstractC1564Pa2.x(g, "सीढ़ी", false) || AbstractC1564Pa2.x(g, "सीढी", false)) {
            return true;
        }
        return b.a(g) && c.a(g);
    }

    public static Integer b(C3299cM1 c3299cM1) {
        ArrayList arrayList = new ArrayList();
        List list = c3299cM1.c;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer d = d(((RL1) it.next()).c);
            if (d != null) {
                arrayList.add(d);
            }
        }
        Set t0 = SK.t0(arrayList);
        int size = list.size();
        if (2 > size || size >= 5 || !t0.equals(SK.t0(BU2.v(0, size)))) {
            return null;
        }
        return Integer.valueOf(size);
    }

    public static Integer c(String str) {
        Object rk1;
        try {
            rk1 = new JSONObject(str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        if (jSONObject == null) {
            return null;
        }
        Object opt = jSONObject.opt("roll");
        Number number = opt instanceof Number ? (Number) opt : null;
        if (number == null) {
            return null;
        }
        double doubleValue = number.doubleValue();
        if (doubleValue != Math.floor(doubleValue)) {
            return null;
        }
        int i = (int) doubleValue;
        Integer valueOf = Integer.valueOf(i);
        if (1 > i || i >= 7) {
            return null;
        }
        return valueOf;
    }

    public static Integer d(String str) {
        int intValue;
        Integer k = AbstractC2292Wa2.k(10, AbstractC1564Pa2.s0(str).toString());
        if (k == null || (intValue = k.intValue()) < 0 || intValue >= 4) {
            return null;
        }
        return k;
    }
}
