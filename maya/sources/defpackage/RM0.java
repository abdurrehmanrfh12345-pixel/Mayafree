package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class RM0 {
    public static final C5040jJ0 a;

    static {
        C5040jJ0 c5040jJ0 = new C5040jJ0();
        for (int i = 1; i < 6; i++) {
            c5040jJ0.add(new C1727Qp1(6, Integer.valueOf(i)));
        }
        for (int i2 = 5; -1 < i2; i2--) {
            c5040jJ0.add(new C1727Qp1(Integer.valueOf(i2), 6));
        }
        c5040jJ0.add(new C1727Qp1(0, 7));
        c5040jJ0.add(new C1727Qp1(0, 8));
        for (int i3 = 1; i3 < 6; i3++) {
            c5040jJ0.add(new C1727Qp1(Integer.valueOf(i3), 8));
        }
        for (int i4 = 9; i4 < 15; i4++) {
            c5040jJ0.add(new C1727Qp1(6, Integer.valueOf(i4)));
        }
        c5040jJ0.add(new C1727Qp1(7, 14));
        c5040jJ0.add(new C1727Qp1(8, 14));
        for (int i5 = 13; 8 < i5; i5--) {
            c5040jJ0.add(new C1727Qp1(8, Integer.valueOf(i5)));
        }
        for (int i6 = 9; i6 < 15; i6++) {
            c5040jJ0.add(new C1727Qp1(Integer.valueOf(i6), 8));
        }
        c5040jJ0.add(new C1727Qp1(14, 7));
        c5040jJ0.add(new C1727Qp1(14, 6));
        for (int i7 = 13; 8 < i7; i7--) {
            c5040jJ0.add(new C1727Qp1(Integer.valueOf(i7), 6));
        }
        for (int i8 = 5; -1 < i8; i8--) {
            c5040jJ0.add(new C1727Qp1(8, Integer.valueOf(i8)));
        }
        c5040jJ0.add(new C1727Qp1(7, 0));
        c5040jJ0.add(new C1727Qp1(6, 0));
        a = AbstractC4716i03.e(c5040jJ0);
    }

    public static C1727Qp1 a(PM0 pm0, int i, int i2) {
        if (i == -1) {
            C1727Qp1 c = c(pm0);
            return new C1727Qp1(Float.valueOf(((Number) c.N).intValue() + (i2 / 2 == 0 ? 1.75f : 4.25f)), Float.valueOf(((Number) c.O).intValue() + (i2 % 2 == 0 ? 1.75f : 4.25f)));
        }
        if (i != 56) {
            if (i >= 51) {
                C1727Qp1 c1727Qp1 = (C1727Qp1) b(pm0).get(i - 51);
                return new C1727Qp1(Float.valueOf(((Number) c1727Qp1.N).intValue() + 0.5f), Float.valueOf(((Number) c1727Qp1.O).intValue() + 0.5f));
            }
            Set set = C8060vO0.g;
            C1727Qp1 c1727Qp12 = (C1727Qp1) a.get(C0555Fi0.a(pm0, i));
            return new C1727Qp1(Float.valueOf(((Number) c1727Qp12.N).intValue() + 0.5f), Float.valueOf(((Number) c1727Qp12.O).intValue() + 0.5f));
        }
        float f = (i2 - 1.5f) * 0.42f;
        int ordinal = pm0.ordinal();
        if (ordinal == 0) {
            return new C1727Qp1(Float.valueOf(f + 7.5f), Float.valueOf(6.55f));
        }
        if (ordinal == 1) {
            return new C1727Qp1(Float.valueOf(6.55f), Float.valueOf(f + 7.5f));
        }
        if (ordinal == 2) {
            return new C1727Qp1(Float.valueOf(f + 7.5f), Float.valueOf(8.45f));
        }
        if (ordinal == 3) {
            return new C1727Qp1(Float.valueOf(8.45f), Float.valueOf(f + 7.5f));
        }
        throw new RuntimeException();
    }

    public static ArrayList b(PM0 pm0) {
        ArrayList arrayList;
        int ordinal = pm0.ordinal();
        if (ordinal == 0) {
            C8704xy0 c8704xy0 = new C8704xy0(1, 5, 1);
            arrayList = new ArrayList(UK.t(c8704xy0, 10));
            Iterator it = c8704xy0.iterator();
            while (((C8954yy0) it).P) {
                arrayList.add(new C1727Qp1(7, Integer.valueOf(((AbstractC7704ty0) it).a())));
            }
        } else if (ordinal == 1) {
            C8704xy0 c8704xy02 = new C8704xy0(1, 5, 1);
            arrayList = new ArrayList(UK.t(c8704xy02, 10));
            Iterator it2 = c8704xy02.iterator();
            while (((C8954yy0) it2).P) {
                arrayList.add(new C1727Qp1(Integer.valueOf(((AbstractC7704ty0) it2).a()), 7));
            }
        } else if (ordinal == 2) {
            C8704xy0 c8704xy03 = new C8704xy0(13, 9, -1);
            arrayList = new ArrayList(UK.t(c8704xy03, 10));
            Iterator it3 = c8704xy03.iterator();
            while (((C8954yy0) it3).P) {
                arrayList.add(new C1727Qp1(7, Integer.valueOf(((AbstractC7704ty0) it3).a())));
            }
        } else {
            if (ordinal != 3) {
                throw new RuntimeException();
            }
            C8704xy0 c8704xy04 = new C8704xy0(13, 9, -1);
            arrayList = new ArrayList(UK.t(c8704xy04, 10));
            Iterator it4 = c8704xy04.iterator();
            while (((C8954yy0) it4).P) {
                arrayList.add(new C1727Qp1(Integer.valueOf(((AbstractC7704ty0) it4).a()), 7));
            }
        }
        return arrayList;
    }

    public static C1727Qp1 c(PM0 pm0) {
        int ordinal = pm0.ordinal();
        if (ordinal == 0) {
            return new C1727Qp1(0, 0);
        }
        if (ordinal == 1) {
            return new C1727Qp1(0, 9);
        }
        if (ordinal == 2) {
            return new C1727Qp1(9, 9);
        }
        if (ordinal == 3) {
            return new C1727Qp1(9, 0);
        }
        throw new RuntimeException();
    }
}
