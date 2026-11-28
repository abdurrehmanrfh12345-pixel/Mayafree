package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: hU2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4586hU2 {
    public static C1854Rv0 a;
    public static C1854Rv0 b;

    public static IE2 a(Context context) {
        Object rk1;
        List m0;
        try {
            rk1 = context.getApplicationContext().getSharedPreferences("maya_barge_words_only", 0).getString("state", null);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        String str = (String) rk1;
        if (str == null || AbstractC2396Xa2.p(str)) {
            return null;
        }
        List d0 = AbstractC1564Pa2.d0(str, new char[]{';'}, 0, 6);
        if (d0.size() != 8 || !TX2.b(d0.get(0), "1")) {
            return null;
        }
        try {
            if (((CharSequence) d0.get(7)).length() == 0) {
                m0 = H30.N;
            } else {
                List d02 = AbstractC1564Pa2.d0((CharSequence) d0.get(7), new char[]{','}, 0, 6);
                ArrayList arrayList = new ArrayList(UK.t(d02, 10));
                Iterator it = d02.iterator();
                while (it.hasNext()) {
                    List d03 = AbstractC1564Pa2.d0((String) it.next(), new char[]{'.'}, 0, 6);
                    if (d03.size() != 3) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    arrayList.add(new HE2(Integer.parseInt((String) d03.get(0)), Integer.parseInt((String) d03.get(1)), TX2.b(d03.get(2), "1")));
                }
                m0 = SK.m0(6, arrayList);
            }
            List list = m0;
            boolean b2 = TX2.b(d0.get(1), "1");
            long parseLong = Long.parseLong((String) d0.get(2));
            int parseInt = Integer.parseInt((String) d0.get(3));
            int i = parseInt < 0 ? 0 : parseInt;
            int parseInt2 = Integer.parseInt((String) d0.get(4));
            int i2 = parseInt2 < 0 ? 0 : parseInt2;
            float parseFloat = TX2.b(d0.get(5), "-") ? Float.NaN : Float.parseFloat((String) d0.get(5));
            int parseInt3 = Integer.parseInt((String) d0.get(6));
            return new IE2(b2, parseLong, i, i2, parseFloat, parseInt3 < 0 ? 0 : parseInt3, list);
        } catch (Exception unused) {
            return null;
        }
    }

    public static C6510pB1 b(C0868Ii1 c0868Ii1, PJ1 pj1) {
        Object rk1;
        Object obj = null;
        try {
            JK1 f = c0868Ii1.b(pj1).f();
            try {
                Integer valueOf = Integer.valueOf(f.Q);
                try {
                    YE1 ye1 = f.T;
                    rk1 = ye1 != null ? ye1.y() : null;
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (rk1 instanceof RK1) {
                    rk1 = null;
                }
                C6510pB1 c6510pB1 = new C6510pB1(9, valueOf, (String) rk1);
                PZ2.s(f, null);
                return c6510pB1;
            } finally {
            }
        } catch (Exception unused) {
            return new C6510pB1(9, obj, obj);
        }
    }
}
