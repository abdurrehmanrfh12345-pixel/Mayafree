package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class ZE2 {
    public static final C1711Ql1 a = new C1711Ql1("provider");
    public static final C1711Ql1 b = new C1711Ql1("provider");
    public static final C1711Ql1 c = new C1711Ql1("compositionLocalMap");
    public static final C1711Ql1 d = new C1711Ql1("providers");
    public static final C1711Ql1 e = new C1711Ql1("reference");
    public static final C4356ga f = new C4356ga(1);
    public static C1854Rv0 g;
    public static C1854Rv0 h;

    public static final void a(List list, int i, int i2) {
        int f2 = f(i, list);
        if (f2 < 0) {
            f2 = -(f2 + 1);
        }
        while (f2 < list.size() && ((C0207Bz0) list.get(f2)).b < i2) {
            list.remove(f2);
        }
    }

    public static final void b(C5971n12 c5971n12, ArrayList arrayList, int i) {
        int[] iArr = c5971n12.b;
        if (PZ2.l(i, iArr)) {
            arrayList.add(c5971n12.i(i));
            return;
        }
        int i2 = PZ2.i(i, iArr) + i;
        for (int i3 = i + 1; i3 < i2; i3 += iArr[(i3 * 5) + 3]) {
            b(c5971n12, arrayList, i3);
        }
    }

    public static final void c(String str) {
        throw new CO(AbstractC1815Rl1.g("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final void d(String str) {
        throw new CO(AbstractC1815Rl1.g("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final void e(C6721q12 c6721q12, XO xo) {
        int i;
        int i2;
        int i3;
        int i4 = c6721q12.t;
        int i5 = c6721q12.u;
        while (i4 < i5) {
            Object y = c6721q12.y(i4);
            if (y instanceof BO) {
                BO bo = (BO) y;
                xo.j(bo, c6721q12.o() - c6721q12.H(c6721q12.p(i4), c6721q12.b), -1, -1);
            }
            int H = c6721q12.H(c6721q12.p(i4), c6721q12.b);
            int i6 = i4 + 1;
            int f2 = c6721q12.f(c6721q12.p(i6), c6721q12.b);
            int i7 = H;
            while (i7 < f2) {
                int i8 = i7 - H;
                Object obj = c6721q12.c[c6721q12.g(i7)];
                boolean z = obj instanceof JI1;
                C0767Hj0 c0767Hj0 = OO.a;
                if (z) {
                    JI1 ji1 = (JI1) obj;
                    II1 ii1 = ji1.a;
                    if (ii1 instanceof QO) {
                        i = i5;
                    } else {
                        int g2 = c6721q12.g(c6721q12.I(i4, i8));
                        Object[] objArr = c6721q12.c;
                        i = i5;
                        Object obj2 = objArr[g2];
                        objArr[g2] = c0767Hj0;
                        if (obj != obj2) {
                            c("Slot table is out of sync");
                            throw null;
                        }
                        int o = c6721q12.o() - i8;
                        C3245c9 c3245c9 = ji1.b;
                        if (c3245c9 == null || !c3245c9.a()) {
                            i2 = -1;
                            i3 = -1;
                        } else {
                            i2 = c6721q12.c(c3245c9);
                            i3 = c6721q12.o() - c6721q12.f(c6721q12.p(c6721q12.q(i2) + i2), c6721q12.b);
                        }
                        xo.j(ii1, o, i2, i3);
                    }
                } else {
                    i = i5;
                    if (obj instanceof C5276kF1) {
                        int g3 = c6721q12.g(c6721q12.I(i4, i8));
                        Object[] objArr2 = c6721q12.c;
                        Object obj3 = objArr2[g3];
                        objArr2[g3] = c0767Hj0;
                        if (obj != obj3) {
                            c("Slot table is out of sync");
                            throw null;
                        }
                        ((C5276kF1) obj).c();
                    } else {
                        continue;
                    }
                }
                i7++;
                i5 = i;
            }
            i4 = i6;
        }
    }

    public static final int f(int i, List list) {
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            int c2 = TX2.c(((C0207Bz0) list.get(i3)).b, i);
            if (c2 < 0) {
                i2 = i3 + 1;
            } else {
                if (c2 <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final int g(Cursor cursor, String str) {
        String str2;
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex < 0) {
            columnIndex = cursor.getColumnIndex("`" + str + '`');
            if (columnIndex < 0) {
                columnIndex = -1;
            }
        }
        if (columnIndex >= 0) {
            return columnIndex;
        }
        try {
            str2 = AbstractC6140ni.A(cursor.getColumnNames(), null, 63);
        } catch (Exception unused) {
            str2 = "unknown";
        }
        throw new IllegalArgumentException(AbstractC3830eU.k("column '", str, "' does not exist. Available columns: ", str2));
    }

    public static final Object h(Object obj, Long l, Integer num) {
        C6505pA0 c6505pA0 = obj instanceof C6505pA0 ? (C6505pA0) obj : null;
        if (c6505pA0 == null) {
            return null;
        }
        Object obj2 = c6505pA0.a;
        boolean b2 = TX2.b(obj2, l);
        Object obj3 = c6505pA0.b;
        if ((!b2 || !TX2.b(obj3, num)) && (obj = h(obj2, l, num)) == null) {
            obj = h(obj3, l, num);
        }
        return obj;
    }

    public static final void i(C6721q12 c6721q12, XO xo) {
        int i;
        int[] iArr = c6721q12.b;
        int i2 = c6721q12.t;
        int f2 = c6721q12.f(c6721q12.p(c6721q12.q(i2) + i2), iArr);
        for (int f3 = c6721q12.f(c6721q12.p(c6721q12.t), c6721q12.b); f3 < f2; f3++) {
            Object obj = c6721q12.c[c6721q12.g(f3)];
            int i3 = -1;
            if (obj instanceof BO) {
                int o = c6721q12.o() - f3;
                BO bo = (BO) obj;
                C1056Kd1 c1056Kd1 = (C1056Kd1) xo.g;
                if (c1056Kd1 == null) {
                    int i4 = XN1.a;
                    c1056Kd1 = new C1056Kd1();
                    xo.g = c1056Kd1;
                }
                c1056Kd1.b[c1056Kd1.d(bo)] = bo;
                xo.j(bo, o, -1, -1);
            }
            if (obj instanceof JI1) {
                int o2 = c6721q12.o() - f3;
                JI1 ji1 = (JI1) obj;
                C3245c9 c3245c9 = ji1.b;
                if (c3245c9 == null || !c3245c9.a()) {
                    i = -1;
                } else {
                    i3 = c6721q12.c(c3245c9);
                    i = c6721q12.o() - c6721q12.f(c6721q12.p(c6721q12.q(i3) + i3), c6721q12.b);
                }
                xo.j(ji1.a, o2, i3, i);
            }
            if (obj instanceof C5276kF1) {
                ((C5276kF1) obj).c();
            }
        }
        c6721q12.C();
    }

    public static final void j(boolean z) {
        if (z) {
            return;
        }
        c("Check failed");
        throw null;
    }
}
