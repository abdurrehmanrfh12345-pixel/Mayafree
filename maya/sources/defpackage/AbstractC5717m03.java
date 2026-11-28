package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: m03, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5717m03 {
    public static AbstractC5047jL a(AbstractC5047jL abstractC5047jL) {
        C5519lD2 c5519lD2 = UJ2.b;
        C4804iM1 c4804iM1 = C4804iM1.R;
        if (!AbstractC4045fL.a(abstractC5047jL.b, AbstractC4045fL.a)) {
            return abstractC5047jL;
        }
        C4298gL1 c4298gL1 = (C4298gL1) abstractC5047jL;
        C5519lD2 c5519lD22 = c4298gL1.d;
        if (c(c5519lD22, c5519lD2)) {
            return abstractC5047jL;
        }
        float[] a = c5519lD2.a();
        return new C4298gL1(c4298gL1.a, c4298gL1.h, c5519lD2, f(b((float[]) c4804iM1.O, c5519lD22.a(), a), c4298gL1.i), c4298gL1.k, c4298gL1.n, c4298gL1.e, c4298gL1.f, c4298gL1.g, -1);
    }

    public static final float[] b(float[] fArr, float[] fArr2, float[] fArr3) {
        h(fArr, fArr2);
        h(fArr, fArr3);
        return f(e(fArr), g(new float[]{fArr3[0] / fArr2[0], fArr3[1] / fArr2[1], fArr3[2] / fArr2[2]}, fArr));
    }

    public static final boolean c(C5519lD2 c5519lD2, C5519lD2 c5519lD22) {
        if (c5519lD2 == c5519lD22) {
            return true;
        }
        return Math.abs(c5519lD2.a - c5519lD22.a) < 0.001f && Math.abs(c5519lD2.b - c5519lD22.b) < 0.001f;
    }

    public static final FP d(AbstractC5047jL abstractC5047jL, AbstractC5047jL abstractC5047jL2, int i) {
        if (abstractC5047jL == abstractC5047jL2) {
            return new FP(abstractC5047jL, abstractC5047jL, 1);
        }
        long j = AbstractC4045fL.a;
        return (AbstractC4045fL.a(abstractC5047jL.b, j) && AbstractC4045fL.a(abstractC5047jL2.b, j)) ? new EP((C4298gL1) abstractC5047jL, (C4298gL1) abstractC5047jL2, i) : new FP(abstractC5047jL, abstractC5047jL2, i);
    }

    public static final float[] e(float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[3];
        float f3 = fArr[6];
        float f4 = fArr[1];
        float f5 = fArr[4];
        float f6 = fArr[7];
        float f7 = fArr[2];
        float f8 = fArr[5];
        float f9 = fArr[8];
        float f10 = (f5 * f9) - (f6 * f8);
        float f11 = (f6 * f7) - (f4 * f9);
        float f12 = (f4 * f8) - (f5 * f7);
        float f13 = (f3 * f12) + (f2 * f11) + (f * f10);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f10 / f13;
        fArr2[1] = f11 / f13;
        fArr2[2] = f12 / f13;
        fArr2[3] = ((f3 * f8) - (f2 * f9)) / f13;
        fArr2[4] = ((f9 * f) - (f3 * f7)) / f13;
        fArr2[5] = ((f7 * f2) - (f8 * f)) / f13;
        fArr2[6] = ((f2 * f6) - (f3 * f5)) / f13;
        fArr2[7] = ((f3 * f4) - (f6 * f)) / f13;
        fArr2[8] = ((f * f5) - (f2 * f4)) / f13;
        return fArr2;
    }

    public static final float[] f(float[] fArr, float[] fArr2) {
        float f = fArr[0];
        float f2 = fArr2[0];
        float f3 = fArr[3];
        float f4 = fArr2[1];
        float f5 = fArr[6];
        float f6 = fArr2[2];
        float f7 = (f5 * f6) + (f3 * f4) + (f * f2);
        float f8 = fArr[1];
        float f9 = fArr[4];
        float f10 = fArr[7];
        float f11 = (f10 * f6) + (f9 * f4) + (f8 * f2);
        float f12 = fArr[2];
        float f13 = fArr[5];
        float f14 = fArr[8];
        float f15 = (f6 * f14) + (f4 * f13) + (f2 * f12);
        float f16 = fArr2[3];
        float f17 = fArr2[4];
        float f18 = fArr2[5];
        float f19 = (f5 * f18) + (f3 * f17) + (f * f16);
        float f20 = (f10 * f18) + (f9 * f17) + (f8 * f16);
        float f21 = (f18 * f14) + (f17 * f13) + (f16 * f12);
        float f22 = fArr2[6];
        float f23 = fArr2[7];
        float f24 = (f3 * f23) + (f * f22);
        float f25 = fArr2[8];
        return new float[]{f7, f11, f15, f19, f20, f21, (f5 * f25) + f24, (f10 * f25) + (f9 * f23) + (f8 * f22), (f14 * f25) + (f13 * f23) + (f12 * f22)};
    }

    public static final float[] g(float[] fArr, float[] fArr2) {
        float f = fArr[0];
        float f2 = fArr2[0] * f;
        float f3 = fArr[1];
        float f4 = fArr2[1] * f3;
        float f5 = fArr[2];
        return new float[]{f2, f4, fArr2[2] * f5, fArr2[3] * f, fArr2[4] * f3, fArr2[5] * f5, f * fArr2[6], f3 * fArr2[7], f5 * fArr2[8]};
    }

    public static final void h(float[] fArr, float[] fArr2) {
        float f = fArr2[0];
        float f2 = fArr2[1];
        float f3 = fArr2[2];
        fArr2[0] = (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
        fArr2[1] = (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
        fArr2[2] = (fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f);
    }

    public static final C2663Zp1 i(int i) {
        int i2 = S2.b;
        return new C2663Zp1(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02f9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0169 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C3306cO0 j(C3299cM1 c3299cM1, String str) {
        int i;
        int i2;
        EnumC3550dM1 enumC3550dM1;
        EnumC3550dM1 enumC3550dM12;
        C8060vO0 c8060vO0;
        boolean z;
        int ordinal;
        ZL1 zl1;
        C3056bO0 c3056bO0;
        C3056bO0 c3056bO02;
        Integer valueOf;
        List<RL1> list;
        Iterator it;
        Object obj;
        C8954yy0 it2;
        boolean z2;
        Iterator it3;
        Iterator it4;
        Iterator it5;
        Iterator it6;
        Integer num;
        int intValue;
        Integer i3;
        int intValue2;
        Long l;
        C8954yy0 c8954yy0;
        Object obj2;
        int intValue3;
        String str2;
        Integer k;
        int intValue4;
        String str3;
        String str4;
        int intValue5;
        int l2 = BU2.l(c3299cM1.c.size(), 2, 4);
        String j = c3299cM1.j(str);
        if (j != null) {
            Integer k2 = AbstractC2292Wa2.k(10, AbstractC1564Pa2.s0(j).toString());
            if (k2 == null || (intValue5 = k2.intValue()) < 0 || intValue5 >= 4) {
                k2 = null;
            }
            if (k2 != null) {
                if (k2.intValue() >= l2) {
                    k2 = null;
                }
                if (k2 != null) {
                    i = k2.intValue();
                    i2 = i;
                    C2805aO0 f = AbstractC5467l03.f(c3299cM1);
                    enumC3550dM1 = EnumC3550dM1.P;
                    enumC3550dM12 = c3299cM1.h;
                    boolean z3 = f.b;
                    c8060vO0 = f.a;
                    if (enumC3550dM12 == enumC3550dM1 && i2 >= 0 && z3 && !c8060vO0.e() && c8060vO0.c == i2) {
                        if (!c8060vO0.f.contains(Integer.valueOf(i2))) {
                            String str5 = c3299cM1.e;
                            if (str5.length() == 0 || str5.equals(j)) {
                                z = true;
                                ordinal = enumC3550dM12.ordinal();
                                zl1 = c3299cM1.o;
                                if (ordinal != 0) {
                                    String str6 = "";
                                    String str7 = c3299cM1.j;
                                    if (ordinal == 1) {
                                        if ((zl1 != null ? zl1.a : null) != null) {
                                            c3056bO0 = new C3056bO0(zl1.b, TX2.b(zl1.a, j) ? 1 : 2, false);
                                        } else if (c8060vO0.e()) {
                                            c3056bO0 = new C3056bO0("home", c8060vO0.e == i2 ? 1 : 2, false);
                                        } else {
                                            if (zl1 != null && (str3 = zl1.b) != null) {
                                                str6 = str3;
                                            } else if (str7 != null) {
                                                str6 = str7;
                                            }
                                            c3056bO02 = new C3056bO0(str6, 4, false);
                                        }
                                        c3056bO02 = c3056bO0;
                                    } else if (ordinal != 2) {
                                        if (ordinal != 3) {
                                            throw new RuntimeException();
                                        }
                                        c3056bO02 = null;
                                    } else {
                                        if (zl1 != null && (str4 = zl1.b) != null) {
                                            str6 = str4;
                                        } else if (str7 != null) {
                                            str6 = str7;
                                        }
                                        c3056bO02 = new C3056bO0(str6, 3, false);
                                    }
                                } else {
                                    if (c8060vO0.e() && z3) {
                                        c3056bO0 = new C3056bO0("home", c8060vO0.e == i2 ? 1 : 2, true);
                                        c3056bO02 = c3056bO0;
                                    }
                                    c3056bO02 = null;
                                }
                                if (zl1 != null && (str2 = zl1.a) != null) {
                                    k = AbstractC2292Wa2.k(10, AbstractC1564Pa2.s0(str2).toString());
                                    if (k != null || (intValue4 = k.intValue()) < 0 || intValue4 >= 4) {
                                        k = null;
                                    }
                                    if (k != null) {
                                        if (k.intValue() >= l2) {
                                            k = null;
                                        }
                                        if (k != null) {
                                            valueOf = k;
                                            RL1 g = c3299cM1.g(str);
                                            String str8 = g == null ? g.c : null;
                                            list = c3299cM1.c;
                                            it = list.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    obj = null;
                                                    break;
                                                }
                                                obj = it.next();
                                                if (TX2.b(((RL1) obj).a, str)) {
                                                    break;
                                                }
                                            }
                                            RL1 rl1 = (RL1) obj;
                                            C9204zy0 v = BU2.v(0, l2);
                                            ArrayList arrayList = new ArrayList(UK.t(v, 10));
                                            it2 = v.iterator();
                                            while (it2.P) {
                                                int a = it2.a();
                                                Iterator it7 = list.iterator();
                                                while (true) {
                                                    if (!it7.hasNext()) {
                                                        c8954yy0 = it2;
                                                        obj2 = null;
                                                        break;
                                                    }
                                                    obj2 = it7.next();
                                                    c8954yy0 = it2;
                                                    Iterator it8 = it7;
                                                    Integer k3 = AbstractC2292Wa2.k(10, AbstractC1564Pa2.s0(((RL1) obj2).c).toString());
                                                    Integer num2 = (k3 == null || (intValue3 = k3.intValue()) < 0 || intValue3 >= 4) ? null : k3;
                                                    if (num2 != null && num2.intValue() == a) {
                                                        break;
                                                    }
                                                    it2 = c8954yy0;
                                                    it7 = it8;
                                                }
                                                arrayList.add((RL1) obj2);
                                                it2 = c8954yy0;
                                            }
                                            Set set = c3299cM1.l;
                                            boolean z4 = str8 == null && set.contains(str8);
                                            long longValue = (str8 != null || (l = (Long) c3299cM1.u.get(str8)) == null) ? 0L : l.longValue();
                                            Set set2 = c3299cM1.q;
                                            boolean z5 = j == null && set2.contains(j);
                                            if (!list.isEmpty()) {
                                                for (RL1 rl12 : list) {
                                                    if (!TX2.b(rl12.a, str) && set2.contains(rl12.c)) {
                                                        z2 = true;
                                                        break;
                                                    }
                                                }
                                            }
                                            z2 = false;
                                            boolean d = c3299cM1.d();
                                            Set set3 = c8060vO0.f;
                                            ArrayList arrayList2 = new ArrayList();
                                            it3 = set.iterator();
                                            while (it3.hasNext()) {
                                                Iterator it9 = it3;
                                                Integer k4 = AbstractC2292Wa2.k(10, AbstractC1564Pa2.s0((String) it3.next()).toString());
                                                Integer num3 = (k4 == null || (intValue2 = k4.intValue()) < 0 || intValue2 >= 4) ? null : k4;
                                                if (num3 != null) {
                                                    arrayList2.add(num3);
                                                }
                                                it3 = it9;
                                            }
                                            ArrayList arrayList3 = new ArrayList();
                                            it4 = arrayList2.iterator();
                                            while (it4.hasNext()) {
                                                Object next = it4.next();
                                                Iterator it10 = it4;
                                                if (((Number) next).intValue() < l2) {
                                                    arrayList3.add(next);
                                                }
                                                it4 = it10;
                                            }
                                            Set t0 = SK.t0(arrayList3);
                                            int intValue6 = (z || (i3 = c3299cM1.i(j)) == null) ? 0 : i3.intValue();
                                            ArrayList arrayList4 = new ArrayList();
                                            it5 = set2.iterator();
                                            while (it5.hasNext()) {
                                                Iterator it11 = it5;
                                                Integer k5 = AbstractC2292Wa2.k(10, AbstractC1564Pa2.s0((String) it5.next()).toString());
                                                if (k5 != null && (intValue = k5.intValue()) >= 0) {
                                                    if (intValue < 4) {
                                                        num = k5;
                                                        if (num == null) {
                                                            arrayList4.add(num);
                                                        }
                                                        it5 = it11;
                                                    }
                                                }
                                                num = null;
                                                if (num == null) {
                                                }
                                                it5 = it11;
                                            }
                                            ArrayList arrayList5 = new ArrayList();
                                            it6 = arrayList4.iterator();
                                            while (it6.hasNext()) {
                                                Object next2 = it6.next();
                                                Iterator it12 = it6;
                                                if (((Number) next2).intValue() < l2) {
                                                    arrayList5.add(next2);
                                                }
                                                it6 = it12;
                                            }
                                            return new C3306cO0(c3299cM1.a, c3299cM1.h, j, i2, rl1, g, arrayList, c8060vO0, (ArrayList) f.c, z, f.b, c3056bO02, z4, longValue, z5, z2, c3299cM1.r, d, c3299cM1.m, c3299cM1.f, set3, t0, valueOf, intValue6, SK.t0(arrayList5));
                                        }
                                    }
                                }
                                int i4 = c8060vO0.e;
                                valueOf = i4 >= 0 ? Integer.valueOf(i4) : null;
                                RL1 g2 = c3299cM1.g(str);
                                if (g2 == null) {
                                }
                                list = c3299cM1.c;
                                it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                    }
                                }
                                RL1 rl13 = (RL1) obj;
                                C9204zy0 v2 = BU2.v(0, l2);
                                ArrayList arrayList6 = new ArrayList(UK.t(v2, 10));
                                it2 = v2.iterator();
                                while (it2.P) {
                                }
                                Set set4 = c3299cM1.l;
                                if (str8 == null) {
                                }
                                long longValue2 = (str8 != null || (l = (Long) c3299cM1.u.get(str8)) == null) ? 0L : l.longValue();
                                Set set22 = c3299cM1.q;
                                if (j == null) {
                                }
                                if (!list.isEmpty()) {
                                }
                                z2 = false;
                                boolean d2 = c3299cM1.d();
                                Set set32 = c8060vO0.f;
                                ArrayList arrayList22 = new ArrayList();
                                it3 = set4.iterator();
                                while (it3.hasNext()) {
                                }
                                ArrayList arrayList32 = new ArrayList();
                                it4 = arrayList22.iterator();
                                while (it4.hasNext()) {
                                }
                                Set t02 = SK.t0(arrayList32);
                                if (z) {
                                }
                                ArrayList arrayList42 = new ArrayList();
                                it5 = set22.iterator();
                                while (it5.hasNext()) {
                                }
                                ArrayList arrayList52 = new ArrayList();
                                it6 = arrayList42.iterator();
                                while (it6.hasNext()) {
                                }
                                return new C3306cO0(c3299cM1.a, c3299cM1.h, j, i2, rl13, g2, arrayList6, c8060vO0, (ArrayList) f.c, z, f.b, c3056bO02, z4, longValue2, z5, z2, c3299cM1.r, d2, c3299cM1.m, c3299cM1.f, set32, t02, valueOf, intValue6, SK.t0(arrayList52));
                            }
                        }
                    }
                    z = false;
                    ordinal = enumC3550dM12.ordinal();
                    zl1 = c3299cM1.o;
                    if (ordinal != 0) {
                    }
                    if (zl1 != null) {
                        k = AbstractC2292Wa2.k(10, AbstractC1564Pa2.s0(str2).toString());
                        if (k != null) {
                        }
                        k = null;
                        if (k != null) {
                        }
                    }
                    int i42 = c8060vO0.e;
                    if (i42 >= 0) {
                    }
                    RL1 g22 = c3299cM1.g(str);
                    if (g22 == null) {
                    }
                    list = c3299cM1.c;
                    it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                        }
                    }
                    RL1 rl132 = (RL1) obj;
                    C9204zy0 v22 = BU2.v(0, l2);
                    ArrayList arrayList62 = new ArrayList(UK.t(v22, 10));
                    it2 = v22.iterator();
                    while (it2.P) {
                    }
                    Set set42 = c3299cM1.l;
                    if (str8 == null) {
                    }
                    long longValue22 = (str8 != null || (l = (Long) c3299cM1.u.get(str8)) == null) ? 0L : l.longValue();
                    Set set222 = c3299cM1.q;
                    if (j == null) {
                    }
                    if (!list.isEmpty()) {
                    }
                    z2 = false;
                    boolean d22 = c3299cM1.d();
                    Set set322 = c8060vO0.f;
                    ArrayList arrayList222 = new ArrayList();
                    it3 = set42.iterator();
                    while (it3.hasNext()) {
                    }
                    ArrayList arrayList322 = new ArrayList();
                    it4 = arrayList222.iterator();
                    while (it4.hasNext()) {
                    }
                    Set t022 = SK.t0(arrayList322);
                    if (z) {
                    }
                    ArrayList arrayList422 = new ArrayList();
                    it5 = set222.iterator();
                    while (it5.hasNext()) {
                    }
                    ArrayList arrayList522 = new ArrayList();
                    it6 = arrayList422.iterator();
                    while (it6.hasNext()) {
                    }
                    return new C3306cO0(c3299cM1.a, c3299cM1.h, j, i2, rl132, g22, arrayList62, c8060vO0, (ArrayList) f.c, z, f.b, c3056bO02, z4, longValue22, z5, z2, c3299cM1.r, d22, c3299cM1.m, c3299cM1.f, set322, t022, valueOf, intValue6, SK.t0(arrayList522));
                }
            }
        }
        i = -1;
        i2 = i;
        C2805aO0 f2 = AbstractC5467l03.f(c3299cM1);
        enumC3550dM1 = EnumC3550dM1.P;
        enumC3550dM12 = c3299cM1.h;
        boolean z32 = f2.b;
        c8060vO0 = f2.a;
        if (enumC3550dM12 == enumC3550dM1) {
            if (!c8060vO0.f.contains(Integer.valueOf(i2))) {
            }
        }
        z = false;
        ordinal = enumC3550dM12.ordinal();
        zl1 = c3299cM1.o;
        if (ordinal != 0) {
        }
        if (zl1 != null) {
        }
        int i422 = c8060vO0.e;
        if (i422 >= 0) {
        }
        RL1 g222 = c3299cM1.g(str);
        if (g222 == null) {
        }
        list = c3299cM1.c;
        it = list.iterator();
        while (true) {
            if (it.hasNext()) {
            }
        }
        RL1 rl1322 = (RL1) obj;
        C9204zy0 v222 = BU2.v(0, l2);
        ArrayList arrayList622 = new ArrayList(UK.t(v222, 10));
        it2 = v222.iterator();
        while (it2.P) {
        }
        Set set422 = c3299cM1.l;
        if (str8 == null) {
        }
        long longValue222 = (str8 != null || (l = (Long) c3299cM1.u.get(str8)) == null) ? 0L : l.longValue();
        Set set2222 = c3299cM1.q;
        if (j == null) {
        }
        if (!list.isEmpty()) {
        }
        z2 = false;
        boolean d222 = c3299cM1.d();
        Set set3222 = c8060vO0.f;
        ArrayList arrayList2222 = new ArrayList();
        it3 = set422.iterator();
        while (it3.hasNext()) {
        }
        ArrayList arrayList3222 = new ArrayList();
        it4 = arrayList2222.iterator();
        while (it4.hasNext()) {
        }
        Set t0222 = SK.t0(arrayList3222);
        if (z) {
        }
        ArrayList arrayList4222 = new ArrayList();
        it5 = set2222.iterator();
        while (it5.hasNext()) {
        }
        ArrayList arrayList5222 = new ArrayList();
        it6 = arrayList4222.iterator();
        while (it6.hasNext()) {
        }
        return new C3306cO0(c3299cM1.a, c3299cM1.h, j, i2, rl1322, g222, arrayList622, c8060vO0, (ArrayList) f2.c, z, f2.b, c3056bO02, z4, longValue222, z5, z2, c3299cM1.r, d222, c3299cM1.m, c3299cM1.f, set3222, t0222, valueOf, intValue6, SK.t0(arrayList5222));
    }
}
