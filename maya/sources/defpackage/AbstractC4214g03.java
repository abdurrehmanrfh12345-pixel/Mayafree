package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;

/* renamed from: g03, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4214g03 {
    public static C5307kN0 a(C8060vO0 c8060vO0, int i, MF2 mf2) {
        int i2;
        List h = c8060vO0.h(i);
        if (h.isEmpty()) {
            return new C5307kN0(i, -1, true);
        }
        if (h.size() == 1) {
            return new C5307kN0(i, ((Number) h.get(0)).intValue(), false);
        }
        ArrayList arrayList = new ArrayList(UK.t(h, 10));
        Iterator it = h.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            i2 = c8060vO0.c;
            if (!hasNext) {
                break;
            }
            int intValue = ((Number) it.next()).intValue();
            C1727Qp1 a = c8060vO0.a(new C5307kN0(i, intValue, false));
            C8060vO0 c8060vO02 = (C8060vO0) a.N;
            C5807mN0 c5807mN0 = (C5807mN0) a.O;
            arrayList.add(new OM0(intValue, c8060vO0.j(i2, intValue), c5807mN0.d, c8060vO02, c5807mN0));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (!((OM0) next).e.e.isEmpty()) {
                arrayList2.add(next);
            }
        }
        if (!arrayList2.isEmpty()) {
            Iterator it3 = arrayList2.iterator();
            if (!it3.hasNext()) {
                throw new NoSuchElementException();
            }
            Iterator it4 = ((OM0) it3.next()).e.e.iterator();
            if (!it4.hasNext()) {
                throw new NoSuchElementException();
            }
            C1727Qp1 c1727Qp1 = (C1727Qp1) it4.next();
            int j = c8060vO0.j(((Number) c1727Qp1.N).intValue(), ((Number) c1727Qp1.O).intValue());
            while (it4.hasNext()) {
                C1727Qp1 c1727Qp12 = (C1727Qp1) it4.next();
                int j2 = c8060vO0.j(((Number) c1727Qp12.N).intValue(), ((Number) c1727Qp12.O).intValue());
                if (j < j2) {
                    j = j2;
                }
            }
            while (it3.hasNext()) {
                Iterator it5 = ((OM0) it3.next()).e.e.iterator();
                if (!it5.hasNext()) {
                    throw new NoSuchElementException();
                }
                C1727Qp1 c1727Qp13 = (C1727Qp1) it5.next();
                int j3 = c8060vO0.j(((Number) c1727Qp13.N).intValue(), ((Number) c1727Qp13.O).intValue());
                while (it5.hasNext()) {
                    C1727Qp1 c1727Qp14 = (C1727Qp1) it5.next();
                    int j4 = c8060vO0.j(((Number) c1727Qp14.N).intValue(), ((Number) c1727Qp14.O).intValue());
                    if (j3 < j4) {
                        j3 = j4;
                    }
                }
                if (j < j3) {
                    j = j3;
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it6 = arrayList2.iterator();
            while (it6.hasNext()) {
                Object next2 = it6.next();
                Iterator it7 = ((OM0) next2).e.e.iterator();
                if (!it7.hasNext()) {
                    throw new NoSuchElementException();
                }
                C1727Qp1 c1727Qp15 = (C1727Qp1) it7.next();
                int j5 = c8060vO0.j(((Number) c1727Qp15.N).intValue(), ((Number) c1727Qp15.O).intValue());
                while (it7.hasNext()) {
                    C1727Qp1 c1727Qp16 = (C1727Qp1) it7.next();
                    int j6 = c8060vO0.j(((Number) c1727Qp16.N).intValue(), ((Number) c1727Qp16.O).intValue());
                    if (j5 < j6) {
                        j5 = j6;
                    }
                }
                if (j5 == j) {
                    arrayList3.add(next2);
                }
            }
            return b(i, mf2, arrayList3);
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it8 = arrayList.iterator();
        while (it8.hasNext()) {
            Object next3 = it8.next();
            if (((OM0) next3).c == 56) {
                arrayList4.add(next3);
            }
        }
        C5307kN0 b = b(i, mf2, arrayList4);
        if (b != null) {
            return b;
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it9 = arrayList.iterator();
        while (it9.hasNext()) {
            Object next4 = it9.next();
            OM0 om0 = (OM0) next4;
            int i3 = om0.b;
            if (i3 >= 0 && c(c8060vO0, i2, i3) && !c(om0.d, i2, om0.c)) {
                arrayList5.add(next4);
            }
        }
        C5307kN0 b2 = b(i, mf2, arrayList5);
        if (b2 != null) {
            return b2;
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator it10 = arrayList.iterator();
        while (it10.hasNext()) {
            Object next5 = it10.next();
            if (((OM0) next5).b == -1) {
                arrayList6.add(next5);
            }
        }
        C5307kN0 b3 = b(i, mf2, arrayList6);
        if (b3 != null) {
            return b3;
        }
        ArrayList arrayList7 = new ArrayList();
        Iterator it11 = arrayList.iterator();
        while (it11.hasNext()) {
            Object next6 = it11.next();
            OM0 om02 = (OM0) next6;
            if (!c(om02.d, i2, om02.c)) {
                arrayList7.add(next6);
            }
        }
        if (!arrayList7.isEmpty()) {
            Iterator it12 = arrayList7.iterator();
            if (!it12.hasNext()) {
                throw new NoSuchElementException();
            }
            int i4 = ((OM0) it12.next()).b;
            while (it12.hasNext()) {
                int i5 = ((OM0) it12.next()).b;
                if (i4 < i5) {
                    i4 = i5;
                }
            }
            ArrayList arrayList8 = new ArrayList();
            Iterator it13 = arrayList7.iterator();
            while (it13.hasNext()) {
                Object next7 = it13.next();
                if (((OM0) next7).b == i4) {
                    arrayList8.add(next7);
                }
            }
            return b(i, mf2, arrayList8);
        }
        Iterator it14 = arrayList.iterator();
        if (!it14.hasNext()) {
            throw new NoSuchElementException();
        }
        int i6 = ((OM0) it14.next()).b;
        while (it14.hasNext()) {
            int i7 = ((OM0) it14.next()).b;
            if (i6 < i7) {
                i6 = i7;
            }
        }
        ArrayList arrayList9 = new ArrayList();
        Iterator it15 = arrayList.iterator();
        while (it15.hasNext()) {
            Object next8 = it15.next();
            if (((OM0) next8).b == i6) {
                arrayList9.add(next8);
            }
        }
        return b(i, mf2, arrayList9);
    }

    public static final C5307kN0 b(int i, MF2 mf2, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C5307kN0(i, ((OM0) arrayList.get(mf2.g(0, arrayList.size()))).a, false);
    }

    public static boolean c(C8060vO0 c8060vO0, int i, int i2) {
        if (i2 >= 0 && i2 < 51) {
            Set set = C8060vO0.g;
            int a = C0555Fi0.a(c8060vO0.c(i), i2);
            if (C8060vO0.h.contains(Integer.valueOf(a))) {
                return false;
            }
            for (int i3 = 0; i3 < c8060vO0.a; i3++) {
                if (i3 != i) {
                    PM0 c = c8060vO0.c(i3);
                    for (int i4 = 0; i4 < 4; i4++) {
                        int j = c8060vO0.j(i3, i4);
                        if (j >= 0 && j < 51) {
                            Set set2 = C8060vO0.g;
                            int a2 = ((a - C0555Fi0.a(c, j)) + 52) % 52;
                            if (1 <= a2 && a2 < 7 && j + a2 <= 50) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00c7, code lost:
    
        if (r3.equals(java.lang.String.valueOf(r7.intValue())) != false) goto L49;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01f2 A[LOOP:5: B:97:0x01ec->B:99:0x01f2, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C7482t42 d(C3299cM1 c3299cM1, String str) {
        Integer b;
        String str2;
        List list;
        boolean z;
        int ordinal;
        C7232s42 c7232s42;
        Iterator it;
        Iterator it2;
        Iterator it3;
        Set set;
        Iterator it4;
        int i;
        Iterator it5;
        int i2;
        Iterator it6;
        Iterator it7;
        Integer num;
        String str3;
        String str4;
        String str5;
        String str6;
        Object obj;
        String str7;
        String str8 = null;
        if (!TX2.b(c3299cM1.b, "snakes") || (b = Q42.b(c3299cM1)) == null) {
            return null;
        }
        int intValue = b.intValue();
        String j = c3299cM1.j(str);
        Integer d = j != null ? Q42.d(j) : null;
        int i3 = 0;
        C9204zy0 v = BU2.v(0, intValue);
        ArrayList arrayList = new ArrayList(UK.t(v, 10));
        C8954yy0 it8 = v.iterator();
        while (true) {
            boolean z2 = it8.P;
            str2 = "";
            list = c3299cM1.c;
            if (!z2) {
                break;
            }
            int a = it8.a();
            Iterator it9 = list.iterator();
            while (true) {
                if (!it9.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it9.next();
                C6534pH1 c6534pH1 = Q42.a;
                Integer d2 = Q42.d(((RL1) obj).c);
                if (d2 != null && d2.intValue() == a) {
                    break;
                }
            }
            RL1 rl1 = (RL1) obj;
            if (rl1 != null) {
                str7 = rl1.b;
                if (AbstractC2396Xa2.p(str7)) {
                    str7 = rl1.a;
                }
            } else {
                str7 = null;
            }
            if (str7 != null) {
                str2 = str7;
            }
            arrayList.add(str2);
        }
        C6982r42 e = AbstractC3211c03.e(intValue, c3299cM1.g, AbstractC3211c03.b(c3299cM1));
        EnumC3550dM1 enumC3550dM1 = EnumC3550dM1.P;
        EnumC3550dM1 enumC3550dM12 = c3299cM1.h;
        boolean z3 = e.d;
        A42 a42 = e.a;
        if (enumC3550dM12 == enumC3550dM1 && d != null && z3 && !a42.b()) {
            if (a42.c == d.intValue() && !a42.g.contains(d)) {
                String str9 = c3299cM1.e;
                if (str9.length() != 0) {
                    C6534pH1 c6534pH12 = Q42.a;
                }
                z = true;
                ordinal = enumC3550dM12.ordinal();
                String str10 = "hundred";
                if (ordinal == 0) {
                    String str11 = c3299cM1.j;
                    ZL1 zl1 = c3299cM1.o;
                    if (ordinal == 1) {
                        if (zl1 == null || (str5 = zl1.a) == null || (num = Q42.d(str5)) == null) {
                            num = a42.e;
                        }
                        if (num != null) {
                            r12 = num.equals(d) ? 1 : 2;
                            if (zl1 != null && (str4 = zl1.b) != null) {
                                str10 = str4;
                            }
                            c7232s42 = new C7232s42(r12, str10, num, false);
                        } else {
                            if (zl1 != null && (str3 = zl1.b) != null) {
                                str2 = str3;
                            } else if (str11 != null) {
                                str2 = str11;
                            }
                            c7232s42 = new C7232s42(4, str2, null, false);
                            i3 = 0;
                        }
                    } else if (ordinal == 2) {
                        if (zl1 != null && (str6 = zl1.b) != null) {
                            str2 = str6;
                        } else if (str11 != null) {
                            str2 = str11;
                        }
                        c7232s42 = new C7232s42(3, str2, null, false);
                    } else {
                        if (ordinal != 3) {
                            throw new RuntimeException();
                        }
                        c7232s42 = null;
                    }
                    i3 = 0;
                } else {
                    Integer num2 = a42.e;
                    if (num2 != null) {
                        if (!z3) {
                            num2 = null;
                        }
                        if (num2 != null) {
                            int intValue2 = num2.intValue();
                            if (d != null && intValue2 == d.intValue()) {
                                r12 = 1;
                            }
                            c7232s42 = new C7232s42(r12, "hundred", Integer.valueOf(intValue2), true);
                        }
                    }
                    c7232s42 = null;
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : list) {
                    if (!TX2.b(((RL1) obj2).a, str)) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                it = arrayList2.iterator();
                while (it.hasNext()) {
                    RL1 rl12 = (RL1) it.next();
                    C6534pH1 c6534pH13 = Q42.a;
                    Integer d3 = Q42.d(rl12.c);
                    if (d3 != null) {
                        arrayList3.add(d3);
                    }
                }
                Set t0 = SK.t0(arrayList3);
                Set set2 = c3299cM1.l;
                ArrayList arrayList4 = new ArrayList();
                it2 = set2.iterator();
                while (it2.hasNext()) {
                    Integer d4 = Q42.d((String) it2.next());
                    if (d4 != null) {
                        arrayList4.add(d4);
                    }
                }
                Set t02 = SK.t0(arrayList4);
                List list2 = e.c;
                ArrayList arrayList5 = new ArrayList(UK.t(list2, 10));
                it3 = list2.iterator();
                while (it3.hasNext()) {
                    arrayList5.add(Boolean.valueOf(((OL1) it3.next()).e));
                }
                set = t0;
                ArrayList arrayList6 = new ArrayList();
                it4 = set.iterator();
                while (it4.hasNext()) {
                    int intValue3 = ((Number) it4.next()).intValue();
                    C6534pH1 c6534pH14 = Q42.a;
                    Long l = (Long) c3299cM1.u.get(String.valueOf(intValue3));
                    if (l != null) {
                        arrayList6.add(l);
                    }
                }
                Long l2 = (Long) SK.Z(arrayList6);
                long longValue = l2 == null ? l2.longValue() : 0L;
                Set set3 = c3299cM1.q;
                if (d != null) {
                    C6534pH1 c6534pH15 = Q42.a;
                    if (set3.contains(String.valueOf(d.intValue()))) {
                        i = 1;
                        if ((set instanceof Collection) || !set.isEmpty()) {
                            it5 = set.iterator();
                            while (it5.hasNext()) {
                                int intValue4 = ((Number) it5.next()).intValue();
                                C6534pH1 c6534pH16 = Q42.a;
                                if (set3.contains(String.valueOf(intValue4))) {
                                    i2 = 1;
                                    break;
                                }
                            }
                        }
                        i2 = i3;
                        boolean d5 = c3299cM1.d();
                        Set set4 = a42.g;
                        if (z) {
                            if (d != null) {
                                int intValue5 = d.intValue();
                                C6534pH1 c6534pH17 = Q42.a;
                                str8 = String.valueOf(intValue5);
                            }
                            Integer i4 = c3299cM1.i(str8);
                            if (i4 != null) {
                                i3 = i4.intValue();
                            }
                        }
                        ArrayList arrayList7 = new ArrayList();
                        it6 = set3.iterator();
                        while (it6.hasNext()) {
                            Integer d6 = Q42.d((String) it6.next());
                            if (d6 != null) {
                                arrayList7.add(d6);
                            }
                        }
                        ArrayList arrayList8 = new ArrayList();
                        it7 = arrayList7.iterator();
                        while (it7.hasNext()) {
                            Object next = it7.next();
                            if (((Number) next).intValue() < intValue) {
                                arrayList8.add(next);
                            }
                        }
                        return new C7482t42(c3299cM1.a, c3299cM1.h, intValue, d, arrayList, a42, (ArrayList) e.b, arrayList5, z, e.d, c7232s42, t02, longValue, i, i2, c3299cM1.r, d5, set4, i3, SK.t0(arrayList8));
                    }
                }
                i = i3;
                if (set instanceof Collection) {
                }
                it5 = set.iterator();
                while (it5.hasNext()) {
                }
                i2 = i3;
                boolean d52 = c3299cM1.d();
                Set set42 = a42.g;
                if (z) {
                }
                ArrayList arrayList72 = new ArrayList();
                it6 = set3.iterator();
                while (it6.hasNext()) {
                }
                ArrayList arrayList82 = new ArrayList();
                it7 = arrayList72.iterator();
                while (it7.hasNext()) {
                }
                return new C7482t42(c3299cM1.a, c3299cM1.h, intValue, d, arrayList, a42, (ArrayList) e.b, arrayList5, z, e.d, c7232s42, t02, longValue, i, i2, c3299cM1.r, d52, set42, i3, SK.t0(arrayList82));
            }
        }
        z = false;
        ordinal = enumC3550dM12.ordinal();
        String str102 = "hundred";
        if (ordinal == 0) {
        }
        ArrayList arrayList22 = new ArrayList();
        while (r4.hasNext()) {
        }
        ArrayList arrayList32 = new ArrayList();
        it = arrayList22.iterator();
        while (it.hasNext()) {
        }
        Set t03 = SK.t0(arrayList32);
        Set set22 = c3299cM1.l;
        ArrayList arrayList42 = new ArrayList();
        it2 = set22.iterator();
        while (it2.hasNext()) {
        }
        Set t022 = SK.t0(arrayList42);
        List list22 = e.c;
        ArrayList arrayList52 = new ArrayList(UK.t(list22, 10));
        it3 = list22.iterator();
        while (it3.hasNext()) {
        }
        set = t03;
        ArrayList arrayList62 = new ArrayList();
        it4 = set.iterator();
        while (it4.hasNext()) {
        }
        Long l22 = (Long) SK.Z(arrayList62);
        long longValue2 = l22 == null ? l22.longValue() : 0L;
        Set set32 = c3299cM1.q;
        if (d != null) {
        }
        i = i3;
        if (set instanceof Collection) {
        }
        it5 = set.iterator();
        while (it5.hasNext()) {
        }
        i2 = i3;
        boolean d522 = c3299cM1.d();
        Set set422 = a42.g;
        if (z) {
        }
        ArrayList arrayList722 = new ArrayList();
        it6 = set32.iterator();
        while (it6.hasNext()) {
        }
        ArrayList arrayList822 = new ArrayList();
        it7 = arrayList722.iterator();
        while (it7.hasNext()) {
        }
        return new C7482t42(c3299cM1.a, c3299cM1.h, intValue, d, arrayList, a42, (ArrayList) e.b, arrayList52, z, e.d, c7232s42, t022, longValue2, i, i2, c3299cM1.r, d522, set422, i3, SK.t0(arrayList822));
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:13:0x00ec. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0101 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x040f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C7543tK e(String str) {
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        C3577dT0 b;
        ArrayList arrayList5;
        int i;
        int i2;
        String f;
        int i3;
        ArrayList arrayList6;
        String f2;
        String str2;
        String f3;
        ArrayList b2 = AbstractC7483t5.b(str);
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        ArrayList arrayList16 = new ArrayList();
        ArrayList arrayList17 = new ArrayList();
        ArrayList arrayList18 = new ArrayList();
        List e0 = AbstractC1564Pa2.e0(AbstractC2396Xa2.s(str, "\r\n", "\n", false), new String[]{"\n"});
        boolean z2 = false;
        boolean z3 = false;
        String str3 = null;
        String str4 = null;
        ArrayList arrayList19 = null;
        C6794qK c6794qK = null;
        int i4 = 0;
        while (i4 < e0.size()) {
            String str5 = (String) e0.get(i4);
            int i5 = i4 + 1;
            if (C7543tK.s.e(str5)) {
                z2 = true;
            } else if (C7543tK.t.e(str5)) {
                z2 = false;
            } else {
                if (!z2 && (b = C6534pH1.b(C7543tK.v, str5)) != null) {
                    z = z2;
                    String upperCase = ((String) ((C3076bT0) b.a()).get(1)).toUpperCase(Locale.ROOT);
                    String obj = AbstractC1564Pa2.s0(AbstractC1564Pa2.t0(AbstractC1564Pa2.s0((String) ((C3076bT0) b.a()).get(2)).toString(), '`', '\"', '\'', '*')).toString();
                    ArrayList arrayList20 = arrayList12;
                    ArrayList arrayList21 = arrayList17;
                    switch (upperCase.hashCode()) {
                        case -224082915:
                            arrayList = arrayList9;
                            arrayList2 = arrayList11;
                            arrayList3 = arrayList21;
                            if (upperCase.equals("SEARCH_WEB")) {
                                arrayList4 = arrayList20;
                                if (!AbstractC2396Xa2.p(obj)) {
                                    arrayList4.add(obj);
                                    break;
                                }
                            }
                            arrayList4 = arrayList20;
                            break;
                        case -134269675:
                            arrayList = arrayList9;
                            arrayList2 = arrayList11;
                            if (upperCase.equals("STEP_DONE")) {
                                C1486Oh0 c1486Oh0 = new C1486Oh0(C6534pH1.c(C7543tK.y, obj));
                                while (c1486Oh0.hasNext()) {
                                    Integer k = AbstractC2292Wa2.k(10, ((C3577dT0) c1486Oh0.next()).a.group());
                                    if (k != null) {
                                        arrayList6 = arrayList21;
                                        arrayList6.add(Integer.valueOf(k.intValue()));
                                    } else {
                                        arrayList6 = arrayList21;
                                    }
                                    arrayList21 = arrayList6;
                                }
                                arrayList3 = arrayList21;
                                arrayList4 = arrayList20;
                                break;
                            }
                            arrayList4 = arrayList20;
                            arrayList3 = arrayList21;
                        case -83620058:
                            arrayList = arrayList9;
                            arrayList2 = arrayList11;
                            arrayList5 = arrayList14;
                            if (upperCase.equals("READ_URL")) {
                                if (AbstractC2396Xa2.u(obj, "http://", false) || AbstractC2396Xa2.u(obj, "https://", false)) {
                                    arrayList14 = arrayList5;
                                    arrayList14.add(obj);
                                    arrayList4 = arrayList20;
                                    arrayList3 = arrayList21;
                                    break;
                                } else {
                                    arrayList4 = arrayList20;
                                    arrayList3 = arrayList21;
                                    arrayList14 = arrayList5;
                                }
                            }
                            arrayList4 = arrayList20;
                            arrayList3 = arrayList21;
                            arrayList14 = arrayList5;
                            break;
                        case 65113:
                            arrayList = arrayList9;
                            arrayList2 = arrayList11;
                            arrayList5 = arrayList14;
                            if (upperCase.equals("ASK") && str3 == null && AbstractC1564Pa2.y(obj, '?')) {
                                i4 = i5;
                                str3 = obj;
                                z2 = z;
                                arrayList12 = arrayList20;
                                arrayList17 = arrayList21;
                                arrayList11 = arrayList2;
                                arrayList9 = arrayList;
                                arrayList14 = arrayList5;
                                break;
                            }
                            arrayList4 = arrayList20;
                            arrayList3 = arrayList21;
                            arrayList14 = arrayList5;
                            break;
                        case 81515:
                            arrayList = arrayList9;
                            arrayList2 = arrayList11;
                            arrayList5 = arrayList14;
                            if (upperCase.equals("RUN") && (!AbstractC2396Xa2.p(obj))) {
                                arrayList15.add(obj);
                            }
                            arrayList4 = arrayList20;
                            arrayList3 = arrayList21;
                            arrayList14 = arrayList5;
                            break;
                        case 2104194:
                            arrayList = arrayList9;
                            arrayList2 = arrayList11;
                            arrayList5 = arrayList14;
                            if (upperCase.equals("DONE") && str4 == null) {
                                i4 = i5;
                                str4 = obj;
                                z2 = z;
                                arrayList12 = arrayList20;
                                arrayList17 = arrayList21;
                                arrayList11 = arrayList2;
                                arrayList9 = arrayList;
                                arrayList14 = arrayList5;
                                break;
                            }
                            arrayList4 = arrayList20;
                            arrayList3 = arrayList21;
                            arrayList14 = arrayList5;
                            break;
                        case 2196182:
                            arrayList = arrayList9;
                            arrayList2 = arrayList11;
                            arrayList5 = arrayList14;
                            if (upperCase.equals("GREP") && (!AbstractC2396Xa2.p(obj))) {
                                arrayList8.add(obj);
                            }
                            arrayList4 = arrayList20;
                            arrayList3 = arrayList21;
                            arrayList14 = arrayList5;
                            break;
                        case 2336926:
                            arrayList = arrayList9;
                            arrayList2 = arrayList11;
                            arrayList5 = arrayList14;
                            if (!upperCase.equals("LIST")) {
                                arrayList4 = arrayList20;
                                arrayList3 = arrayList21;
                                arrayList14 = arrayList5;
                                break;
                            } else {
                                i4 = i5;
                                z2 = z;
                                arrayList12 = arrayList20;
                                arrayList17 = arrayList21;
                                arrayList11 = arrayList2;
                                arrayList9 = arrayList;
                                arrayList14 = arrayList5;
                                z3 = true;
                                break;
                            }
                        case 2342559:
                            arrayList = arrayList9;
                            arrayList2 = arrayList11;
                            arrayList5 = arrayList14;
                            if (upperCase.equals("LOOK")) {
                                arrayList16.add(obj);
                            }
                            arrayList4 = arrayList20;
                            arrayList3 = arrayList21;
                            arrayList14 = arrayList5;
                            break;
                        case 2402290:
                            arrayList = arrayList9;
                            arrayList2 = arrayList11;
                            arrayList5 = arrayList14;
                            if (upperCase.equals("NOTE") && (!AbstractC2396Xa2.p(obj))) {
                                arrayList10.add(obj);
                            }
                            arrayList4 = arrayList20;
                            arrayList3 = arrayList21;
                            arrayList14 = arrayList5;
                            break;
                        case 2458409:
                            arrayList = arrayList9;
                            arrayList2 = arrayList11;
                            arrayList5 = arrayList14;
                            if (!upperCase.equals("PLAN")) {
                                arrayList4 = arrayList20;
                                arrayList3 = arrayList21;
                                arrayList14 = arrayList5;
                                break;
                            } else {
                                ArrayList arrayList22 = new ArrayList();
                                if (AbstractC1564Pa2.y(obj, '|')) {
                                    List d0 = AbstractC1564Pa2.d0(obj, new char[]{'|'}, 0, 6);
                                    ArrayList arrayList23 = new ArrayList(UK.t(d0, 10));
                                    Iterator it = d0.iterator();
                                    while (it.hasNext()) {
                                        AbstractC8195vw.w((String) it.next(), arrayList23);
                                    }
                                    ArrayList arrayList24 = new ArrayList();
                                    Iterator it2 = arrayList23.iterator();
                                    while (it2.hasNext()) {
                                        Object next = it2.next();
                                        if (((String) next).length() > 0) {
                                            arrayList24.add(next);
                                        }
                                    }
                                    Iterator it3 = arrayList24.iterator();
                                    while (it3.hasNext()) {
                                        arrayList22.add((String) it3.next());
                                    }
                                    i = 1;
                                } else {
                                    i = 1;
                                    if (!AbstractC2396Xa2.p(obj)) {
                                        arrayList22.add(obj);
                                    }
                                }
                                int i6 = !arrayList22.isEmpty() ? 1 : 0;
                                int i7 = i5;
                                while (i7 < e0.size()) {
                                    String str6 = (String) e0.get(i7);
                                    if (!AbstractC2396Xa2.p(str6)) {
                                        C3577dT0 b3 = C6534pH1.b(C7543tK.x, str6);
                                        if (b3 == null) {
                                            i2 = i;
                                        } else {
                                            String obj2 = AbstractC1564Pa2.s0((String) ((C3076bT0) b3.a()).get(i)).toString();
                                            char[] cArr = new char[i];
                                            cArr[0] = '*';
                                            String obj3 = AbstractC1564Pa2.s0(AbstractC1564Pa2.t0(obj2, cArr)).toString();
                                            if (C6534pH1.b(C7543tK.v, str6) != null) {
                                                i2 = 1;
                                                if (!((String) ((C3076bT0) r6.a()).get(1)).toUpperCase(Locale.ROOT).equals("PLAN")) {
                                                }
                                            } else {
                                                i2 = 1;
                                            }
                                            if (obj3.length() > 0) {
                                                arrayList22.add(obj3);
                                            }
                                            i7 += i2;
                                            i = i2;
                                            i6 = i;
                                        }
                                    } else if (i6 == 0) {
                                        i7 += i;
                                    } else {
                                        i2 = i;
                                    }
                                    if (((arrayList22.isEmpty() ? 1 : 0) ^ i2) == 0) {
                                        ArrayList arrayList25 = new ArrayList(SK.l0(arrayList22, 20));
                                        i4 = i7;
                                        arrayList19 = arrayList25;
                                    } else {
                                        i4 = i7;
                                    }
                                    z2 = z;
                                    arrayList12 = arrayList20;
                                    arrayList17 = arrayList21;
                                    arrayList11 = arrayList2;
                                    arrayList9 = arrayList;
                                    arrayList14 = arrayList5;
                                    break;
                                }
                                i2 = i;
                                if (((arrayList22.isEmpty() ? 1 : 0) ^ i2) == 0) {
                                }
                                z2 = z;
                                arrayList12 = arrayList20;
                                arrayList17 = arrayList21;
                                arrayList11 = arrayList2;
                                arrayList9 = arrayList;
                                arrayList14 = arrayList5;
                            }
                        case 2511254:
                            arrayList = arrayList9;
                            arrayList2 = arrayList11;
                            arrayList5 = arrayList14;
                            if (upperCase.equals("READ") && (f2 = BI.f(obj)) != null) {
                                arrayList7.add(new C7043rK(f2, 0, 0));
                            }
                            arrayList4 = arrayList20;
                            arrayList3 = arrayList21;
                            arrayList14 = arrayList5;
                            break;
                        case 72439519:
                            arrayList = arrayList9;
                            arrayList2 = arrayList11;
                            arrayList5 = arrayList14;
                            if (upperCase.equals("LINES")) {
                                C3577dT0 b4 = C6534pH1.b(C7543tK.w, obj);
                                Set set = BI.a;
                                if (b4 != null && (str2 = (String) ((C3076bT0) b4.a()).get(1)) != null) {
                                    obj = str2;
                                }
                                String f4 = BI.f(obj);
                                if (f4 != null) {
                                    if (b4 == null) {
                                        arrayList7.add(new C7043rK(f4, 0, 0));
                                    } else {
                                        Integer k2 = AbstractC2292Wa2.k(10, (String) ((C3076bT0) b4.a()).get(2));
                                        int intValue = k2 != null ? k2.intValue() : 0;
                                        Integer k3 = AbstractC2292Wa2.k(10, (String) ((C3076bT0) b4.a()).get(3));
                                        arrayList7.add(new C7043rK(f4, intValue, k3 != null ? k3.intValue() : 0));
                                    }
                                }
                            }
                            arrayList4 = arrayList20;
                            arrayList3 = arrayList21;
                            arrayList14 = arrayList5;
                            break;
                        case 82862015:
                            if (!upperCase.equals("WRITE")) {
                                arrayList = arrayList9;
                                arrayList2 = arrayList11;
                                arrayList4 = arrayList20;
                                arrayList3 = arrayList21;
                                break;
                            }
                            f = BI.f(obj);
                            if (f == null) {
                                int i8 = i5;
                                while (i8 < e0.size() && AbstractC2396Xa2.p((CharSequence) e0.get(i8))) {
                                    i8++;
                                }
                                if (i8 < e0.size()) {
                                    arrayList2 = arrayList11;
                                    if (C7543tK.u.a((CharSequence) e0.get(i8))) {
                                        int i9 = i8 + 1;
                                        ArrayList arrayList26 = new ArrayList();
                                        boolean z4 = false;
                                        int i10 = 0;
                                        while (true) {
                                            if (i9 < e0.size()) {
                                                String str7 = (String) e0.get(i9);
                                                arrayList = arrayList9;
                                                int i11 = i9 + 1;
                                                if (C7543tK.u.a(str7)) {
                                                    i3 = i11;
                                                    arrayList5 = arrayList14;
                                                    if (AbstractC1564Pa2.s0(AbstractC1564Pa2.x0(AbstractC1564Pa2.s0(str7).toString(), '`')).toString().length() > 0) {
                                                        i10++;
                                                    } else if (i10 > 0) {
                                                        i10--;
                                                    } else {
                                                        z4 = true;
                                                    }
                                                    if (z4) {
                                                        i9 = i3;
                                                    }
                                                } else {
                                                    i3 = i11;
                                                    arrayList5 = arrayList14;
                                                }
                                                arrayList26.add(str7);
                                                i9 = i3;
                                                arrayList9 = arrayList;
                                                arrayList14 = arrayList5;
                                            } else {
                                                arrayList = arrayList9;
                                                arrayList5 = arrayList14;
                                            }
                                        }
                                        boolean equals = upperCase.equals("APPEND");
                                        if (z4) {
                                            String R = SK.R(arrayList26, "", null, null, EG.f0, 30);
                                            if (equals) {
                                                arrayList18.add(new C7293sK(f, R));
                                            } else {
                                                arrayList13.add(new C7293sK(f, R));
                                            }
                                        } else {
                                            List G = SK.G(arrayList26);
                                            if (!G.isEmpty()) {
                                                Iterator it4 = G.iterator();
                                                while (true) {
                                                    if (it4.hasNext()) {
                                                        if (!AbstractC2396Xa2.p((String) it4.next())) {
                                                            c6794qK = new C6794qK(f, SK.R(G, "", null, null, EG.e0, 30), equals);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        i4 = i9;
                                        z2 = z;
                                        arrayList12 = arrayList20;
                                        arrayList17 = arrayList21;
                                        arrayList11 = arrayList2;
                                        arrayList9 = arrayList;
                                        arrayList14 = arrayList5;
                                        break;
                                    } else {
                                        arrayList = arrayList9;
                                        arrayList4 = arrayList20;
                                        arrayList3 = arrayList21;
                                    }
                                }
                            }
                            arrayList = arrayList9;
                            arrayList2 = arrayList11;
                            arrayList4 = arrayList20;
                            arrayList3 = arrayList21;
                        case 260298381:
                            if (upperCase.equals("REMEMBER") && (!AbstractC2396Xa2.p(obj))) {
                                arrayList11.add(obj);
                            }
                            arrayList = arrayList9;
                            arrayList2 = arrayList11;
                            arrayList4 = arrayList20;
                            arrayList3 = arrayList21;
                            break;
                        case 1937228570:
                            if (!upperCase.equals("APPEND")) {
                                arrayList = arrayList9;
                                arrayList2 = arrayList11;
                                arrayList4 = arrayList20;
                                arrayList3 = arrayList21;
                                break;
                            }
                            f = BI.f(obj);
                            if (f == null) {
                            }
                            arrayList = arrayList9;
                            arrayList2 = arrayList11;
                            arrayList4 = arrayList20;
                            arrayList3 = arrayList21;
                            break;
                        case 2012838315:
                            if (upperCase.equals("DELETE") && (f3 = BI.f(obj)) != null) {
                                arrayList9.add(f3);
                            }
                            arrayList = arrayList9;
                            arrayList2 = arrayList11;
                            arrayList4 = arrayList20;
                            arrayList3 = arrayList21;
                            break;
                        default:
                            i4 = i5;
                            arrayList = arrayList9;
                            arrayList2 = arrayList11;
                            arrayList5 = arrayList14;
                            z2 = z;
                            arrayList12 = arrayList20;
                            arrayList17 = arrayList21;
                            arrayList11 = arrayList2;
                            arrayList9 = arrayList;
                            arrayList14 = arrayList5;
                            break;
                    }
                } else {
                    z = z2;
                    arrayList = arrayList9;
                    arrayList2 = arrayList11;
                    ArrayList arrayList27 = arrayList12;
                    arrayList3 = arrayList17;
                    arrayList4 = arrayList27;
                }
                i4 = i5;
                z2 = z;
                arrayList11 = arrayList2;
                arrayList9 = arrayList;
                ArrayList arrayList28 = arrayList3;
                arrayList12 = arrayList4;
                arrayList17 = arrayList28;
            }
            i4 = i5;
        }
        return new C7543tK(b2, arrayList7, arrayList8, arrayList9, arrayList10, arrayList11, str3, str4, z3, arrayList12, arrayList13, arrayList14, arrayList15, arrayList16, arrayList19, arrayList17, arrayList18, c6794qK);
    }
}
