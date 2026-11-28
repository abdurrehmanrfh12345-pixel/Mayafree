package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: l03, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5467l03 {
    public static C8060vO0 a(C8060vO0 c8060vO0, Set set) {
        Iterator it = SK.j0(set).iterator();
        while (it.hasNext()) {
            c8060vO0 = c8060vO0.k(((Number) it.next()).intValue());
        }
        return c8060vO0;
    }

    public static final int b(int i, int[] iArr) {
        int length = iArr.length - 1;
        int i2 = 0;
        while (i2 <= length) {
            int i3 = (i2 + length) >>> 1;
            int i4 = iArr[i3];
            if (i > i4) {
                i2 = i3 + 1;
            } else {
                if (i >= i4) {
                    return i3;
                }
                length = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static float[] c() {
        return new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f};
    }

    public static int d(C3299cM1 c3299cM1, String str) {
        if (c3299cM1 == null || !TX2.b(c3299cM1.b, "ludo")) {
            return 1;
        }
        String j = c3299cM1.j(str);
        if (j == null) {
            return 2;
        }
        if (c3299cM1.h != EnumC3550dM1.P || c3299cM1.x.contains(j)) {
            return 3;
        }
        String str2 = c3299cM1.e;
        return (str2.length() <= 0 || str2.equals(j)) ? 0 : 4;
    }

    public static AbstractC5216k03 e(C3299cM1 c3299cM1, String str, C5307kN0 c5307kN0, boolean z) {
        int d;
        int intValue;
        if (z) {
            d = d(c3299cM1, str);
            if (d == 0) {
                d = c3299cM1.d() ? 8 : 0;
            }
        } else {
            d = d(c3299cM1, str);
        }
        if (d != 0) {
            return new ZN0(d);
        }
        Integer k = AbstractC2292Wa2.k(10, AbstractC1564Pa2.s0(c3299cM1.j(str)).toString());
        if (k == null || (intValue = k.intValue()) < 0 || intValue >= 4) {
            k = null;
        }
        if (k == null) {
            return new ZN0(2);
        }
        int intValue2 = k.intValue();
        C2805aO0 f = f(c3299cM1);
        if (!f.b) {
            return new ZN0(7);
        }
        C8060vO0 c8060vO0 = f.a;
        if (c8060vO0.e()) {
            return new ZN0(3);
        }
        if (c8060vO0.c != intValue2) {
            return new ZN0(4);
        }
        C1727Qp1 a = c8060vO0.a(c5307kN0);
        if (a == null) {
            return new ZN0(6);
        }
        C8060vO0 c8060vO02 = (C8060vO0) a.N;
        C5807mN0 c5807mN0 = (C5807mN0) a.O;
        int i = c3299cM1.f + 1;
        boolean z2 = c5307kN0.c;
        int i2 = c5307kN0.a;
        return new YN0(c3299cM1.a, i, z2 ? AbstractC5894mj.i("{\"roll\":", i2, ",\"pass\":true}") : AbstractC5894mj.m(AbstractC1815Rl1.h("{\"roll\":", i2, ",\"token\":"), c5307kN0.b, "}"), c8060vO02.f(), c8060vO02.e() ? new C0740Hc1(String.valueOf(c8060vO02.e), "home") : null, String.valueOf(c5807mN0.f), c5807mN0, z, c8060vO02);
    }

    public static C2805aO0 f(C3299cM1 c3299cM1) {
        int intValue;
        int l = BU2.l(c3299cM1.c.size(), 2, 4);
        Set set = c3299cM1.x;
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Integer k = AbstractC2292Wa2.k(10, AbstractC1564Pa2.s0((String) it.next()).toString());
            if (k == null || (intValue = k.intValue()) < 0 || intValue >= 4) {
                k = null;
            }
            if (k != null) {
                arrayList.add(k);
            }
        }
        Set t0 = SK.t0(arrayList);
        Set set2 = C8060vO0.g;
        C8060vO0 t = C0555Fi0.t(l);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : t0) {
            int intValue2 = ((Number) obj).intValue();
            if (intValue2 >= 0 && intValue2 < l) {
                arrayList2.add(obj);
            }
        }
        Set s0 = SK.s0(arrayList2);
        List list = c3299cM1.g;
        ArrayList arrayList3 = new ArrayList(list.size());
        for (OL1 ol1 : SK.k0(list, new C4528hG0(7))) {
            C5307kN0 e = AbstractC6467p03.e(ol1.c);
            if (e == null) {
                return new C2805aO0(a(t, s0), false, arrayList3);
            }
            String str = ol1.b;
            Integer f = AbstractC6467p03.f(str);
            while (f != null) {
                if (f.intValue() == t.c) {
                    break;
                }
                int i = t.c;
                if (!s0.contains(Integer.valueOf(i))) {
                    break;
                }
                s0.remove(Integer.valueOf(i));
                t = t.k(i);
            }
            if (f != null) {
                if (f.intValue() != t.c) {
                    return new C2805aO0(a(t, s0), false, arrayList3);
                }
            }
            C1727Qp1 a = t.a(e);
            if (a == null) {
                return new C2805aO0(a(t, s0), false, arrayList3);
            }
            t = (C8060vO0) a.N;
            C5807mN0 c5807mN0 = (C5807mN0) a.O;
            if (str.length() == 0) {
                str = String.valueOf(c5807mN0.a);
            }
            arrayList3.add(new XN0(c5807mN0, ol1.a, str, ol1.e));
        }
        return new C2805aO0(a(t, s0), true, arrayList3);
    }
}
