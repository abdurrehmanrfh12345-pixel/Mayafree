package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* renamed from: Br1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0176Br1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0176Br1(int i, Object obj, Object obj2) {
        super(2);
        this.O = i;
        this.P = obj;
        this.Q = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:201:0x05c5  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x061f  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x063f  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0657  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0690  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0685  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x064b  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0628  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0601  */
    /* JADX WARN: Type inference failed for: r1v23, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List, java.util.Collection] */
    @Override // defpackage.InterfaceC0959Jf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(Object obj, Object obj2) {
        List list;
        int i;
        String str;
        boolean z;
        boolean z2;
        LinkedHashMap linkedHashMap;
        C3677ds1 c3677ds1;
        boolean z3;
        EnumC5932ms1 enumC5932ms1;
        C1727Qp1 c1727Qp1;
        int i2;
        C3677ds1 c3677ds12;
        C3677ds1 c3677ds13;
        String str2;
        ?? l0;
        H30 h30;
        C2464Xr2 c2464Xr2;
        ?? r1;
        boolean z4;
        EnumC5932ms1 enumC5932ms12;
        String str3;
        String f;
        String h;
        String str4;
        C0767Hj0 c0767Hj0 = OO.a;
        String str5 = null;
        boolean z5 = false;
        z5 = false;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj3 = this.Q;
        Object obj4 = this.P;
        switch (this.O) {
            case 0:
                return new C1727Qp1(C1631Pr1.a((C1631Pr1) obj4, (C6682ps1) obj, ((C7108ra0) obj3).a, ((Number) obj2).longValue()), Boolean.TRUE);
            case 1:
                C3928es1 c3928es1 = (C3928es1) obj;
                long longValue = ((Number) obj2).longValue();
                C5255kA0 c5255kA0 = (C5255kA0) obj4;
                String str6 = c5255kA0.a;
                if (AbstractC2396Xa2.p(str6)) {
                    c2464Xr2 = new C2464Xr2(null, null, false, "no-id");
                } else {
                    int i3 = c5255kA0.b;
                    C1727Qp1 c1727Qp12 = new C1727Qp1(str6, Integer.valueOf(i3));
                    EnumC5932ms1 c = AbstractC4072fR2.c(c5255kA0.c);
                    if (c == null) {
                        c2464Xr2 = new C2464Xr2(c1727Qp12, null, false, "unknown-state");
                    } else {
                        LinkedHashMap linkedHashMap2 = c3928es1.a;
                        C3677ds1 c3677ds14 = (C3677ds1) linkedHashMap2.get(str6);
                        if (c3677ds14 != null) {
                            if (c3677ds14.l.contains(Integer.valueOf(i3))) {
                                c2464Xr2 = new C2464Xr2(c1727Qp12, null, false, "dup");
                            }
                        }
                        H30 h302 = H30.N;
                        if (c3677ds14 == null || (list = c3677ds14.l) == null) {
                            list = h302;
                        }
                        List m0 = SK.m0(16, SK.e0(Integer.valueOf(i3), list));
                        EnumC5932ms1 enumC5932ms13 = EnumC5932ms1.P;
                        int i4 = c5255kA0.d;
                        List list2 = c5255kA0.e;
                        String str7 = c5255kA0.i;
                        if (c != enumC5932ms13) {
                            EnumC5932ms1 enumC5932ms14 = EnumC5932ms1.V;
                            EnumC5932ms1 enumC5932ms15 = EnumC5932ms1.U;
                            if (c3677ds14 != null) {
                                EnumC5932ms1 enumC5932ms16 = c3677ds14.c;
                                i = i4;
                                if (!enumC5932ms16.O && enumC5932ms16 != enumC5932ms15 && enumC5932ms16 != enumC5932ms14) {
                                    linkedHashMap2.put(str6, C3677ds1.a(c3677ds14, null, null, 0, null, 0L, 0L, null, 0.0d, false, m0, false, null, null, 30719));
                                    c2464Xr2 = new C2464Xr2(c1727Qp12, null, false, "second-end");
                                }
                            } else {
                                i = i4;
                            }
                            String str8 = c5255kA0.j;
                            String obj5 = str8 != null ? AbstractC1564Pa2.s0(str8).toString() : null;
                            if (obj5 == null) {
                                obj5 = "";
                            }
                            LinkedHashSet linkedHashSet = c3928es1.b;
                            boolean z6 = c5255kA0.h;
                            boolean z7 = z6 && obj5.length() > 0 && !linkedHashSet.contains(obj5) && ((Boolean) ((InterfaceC0543Ff0) obj3).l(obj5)).booleanValue();
                            if (!z6 ? false : (obj5.length() == 0 || linkedHashSet.contains(obj5)) ? true : z7) {
                                str = obj5;
                            } else {
                                if (c3677ds14 != null) {
                                    str = obj5;
                                    if (c3677ds14.k) {
                                        z4 = true;
                                        if (z4 || (enumC5932ms12 = c3677ds14.c) == enumC5932ms15 || enumC5932ms12 == enumC5932ms14) {
                                            z = false;
                                            if (c3677ds14 == null) {
                                                linkedHashMap = linkedHashMap2;
                                                c3677ds1 = c3677ds14;
                                                z2 = z;
                                                z3 = z6;
                                                i2 = i;
                                                c3677ds12 = null;
                                                enumC5932ms1 = c;
                                                c1727Qp1 = c1727Qp12;
                                                c3677ds13 = new C3677ds1(c5255kA0.a, AbstractC1564Pa2.p0(200, str7), c, 0, null, longValue, longValue, null, null, null, 32664);
                                            } else {
                                                z2 = z;
                                                linkedHashMap = linkedHashMap2;
                                                c3677ds1 = c3677ds14;
                                                z3 = z6;
                                                enumC5932ms1 = c;
                                                c1727Qp1 = c1727Qp12;
                                                i2 = i;
                                                c3677ds12 = null;
                                                c3677ds13 = c3677ds1;
                                            }
                                            if (c3677ds1 != null || (str2 = c3677ds1.b) == null) {
                                                str2 = "";
                                            }
                                            String p0 = AbstractC2396Xa2.p(str2) ? AbstractC1564Pa2.p0(200, str7) : str2;
                                            int max = Math.max(c3677ds1 != null ? c3677ds1.d : 0, i2);
                                            l0 = SK.l0(list2, 6);
                                            if (l0.isEmpty()) {
                                                if (c3677ds1 != null && (r1 = c3677ds1.e) != 0) {
                                                    h302 = r1;
                                                }
                                                h30 = h302;
                                            } else {
                                                h30 = l0;
                                            }
                                            C3677ds1 a = C3677ds1.a(c3677ds13, p0, enumC5932ms1, max, h30, longValue, longValue, AbstractC1564Pa2.p0(4000, c5255kA0.f), c5255kA0.g, true, m0, false, null, z7 ? str : "", 8225);
                                            linkedHashMap.put(str6, a);
                                            String str9 = !z2 ? z3 ? "end-told-unproven" : "end" : z7 ? "end-told-waiting" : "end-told";
                                            if (z2) {
                                                a = c3677ds12;
                                            }
                                            c2464Xr2 = new C2464Xr2(c1727Qp1, a, true, str9);
                                        }
                                    }
                                } else {
                                    str = obj5;
                                }
                                z4 = false;
                                if (z4) {
                                }
                                z = false;
                                if (c3677ds14 == null) {
                                }
                                if (c3677ds1 != null) {
                                }
                                str2 = "";
                                if (AbstractC2396Xa2.p(str2)) {
                                }
                                int max2 = Math.max(c3677ds1 != null ? c3677ds1.d : 0, i2);
                                l0 = SK.l0(list2, 6);
                                if (l0.isEmpty()) {
                                }
                                C3677ds1 a2 = C3677ds1.a(c3677ds13, p0, enumC5932ms1, max2, h30, longValue, longValue, AbstractC1564Pa2.p0(4000, c5255kA0.f), c5255kA0.g, true, m0, false, null, z7 ? str : "", 8225);
                                linkedHashMap.put(str6, a2);
                                if (!z2) {
                                }
                                if (z2) {
                                }
                                c2464Xr2 = new C2464Xr2(c1727Qp1, a2, true, str9);
                            }
                            z = true;
                            if (c3677ds14 == null) {
                            }
                            if (c3677ds1 != null) {
                            }
                            str2 = "";
                            if (AbstractC2396Xa2.p(str2)) {
                            }
                            int max22 = Math.max(c3677ds1 != null ? c3677ds1.d : 0, i2);
                            l0 = SK.l0(list2, 6);
                            if (l0.isEmpty()) {
                            }
                            C3677ds1 a22 = C3677ds1.a(c3677ds13, p0, enumC5932ms1, max22, h30, longValue, longValue, AbstractC1564Pa2.p0(4000, c5255kA0.f), c5255kA0.g, true, m0, false, null, z7 ? str : "", 8225);
                            linkedHashMap.put(str6, a22);
                            if (!z2) {
                            }
                            if (z2) {
                            }
                            c2464Xr2 = new C2464Xr2(c1727Qp1, a22, true, str9);
                        } else if (c3677ds14 == null) {
                            String p02 = AbstractC1564Pa2.p0(200, str7);
                            List l02 = SK.l0(list2, 6);
                            String str10 = c5255kA0.a;
                            linkedHashMap2.put(str10, new C3677ds1(str10, p02, enumC5932ms13, c5255kA0.d, l02, longValue, longValue, null, m0, null, 30592));
                            c2464Xr2 = new C2464Xr2(c1727Qp12, null, true, "running-new");
                        } else if (c3677ds14.c.O) {
                            int max3 = Math.max(c3677ds14.d, i4);
                            List l03 = SK.l0(list2, 6);
                            if (l03.isEmpty()) {
                                l03 = c3677ds14.e;
                            }
                            List list3 = l03;
                            String str11 = c3677ds14.b;
                            if (AbstractC2396Xa2.p(str11)) {
                                str11 = AbstractC1564Pa2.p0(200, str7);
                            }
                            linkedHashMap2.put(str6, C3677ds1.a(c3677ds14, str11, null, max3, list3, longValue, 0L, null, 0.0d, false, m0, false, null, null, 30629));
                            c2464Xr2 = new C2464Xr2(c1727Qp12, null, true, "running");
                        } else {
                            linkedHashMap2.put(str6, C3677ds1.a(c3677ds14, null, null, 0, null, 0L, 0L, null, 0.0d, false, m0, false, null, null, 30719));
                            c2464Xr2 = new C2464Xr2(c1727Qp12, null, false, "running-after-end");
                        }
                    }
                }
                return new C1727Qp1(c2464Xr2, Boolean.valueOf(c2464Xr2.c));
            case 2:
                float floatValue = ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                RG1 rg1 = (RG1) obj4;
                float f2 = rg1.N;
                rg1.N = ((ZP1) obj3).a(floatValue - f2) + f2;
                return c0589Fq2;
            case 3:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
                    to.V();
                } else {
                    ((InterfaceC0959Jf0) obj4).j(to, 0);
                    C8827yS1 c8827yS1 = (C8827yS1) obj3;
                    if (c8827yS1.g() && c8827yS1.d()) {
                        WR1 e = c8827yS1.e();
                        if (!(e == null ? true : TX2.b(e.a, e.b))) {
                            to.b0(-882227523);
                            WR1 e2 = c8827yS1.e();
                            if (e2 == null) {
                                to.b0(-882188681);
                            } else {
                                to.b0(-882188680);
                                to.b0(1495564482);
                                List m = TK.m(Boolean.TRUE, Boolean.FALSE);
                                int size = m.size();
                                int i5 = 0;
                                while (i5 < size) {
                                    boolean booleanValue = ((Boolean) m.get(i5)).booleanValue();
                                    boolean h2 = to.h(booleanValue);
                                    Object Q = to.Q();
                                    Object obj6 = Q;
                                    if (h2 || Q == c0767Hj0) {
                                        C8327wS1 c8327wS1 = new C8327wS1(booleanValue, c8827yS1);
                                        to.l0(c8327wS1);
                                        obj6 = c8327wS1;
                                    }
                                    InterfaceC2640Zj2 interfaceC2640Zj2 = (InterfaceC2640Zj2) obj6;
                                    boolean h3 = to.h(booleanValue);
                                    Object Q2 = to.Q();
                                    if (h3 || Q2 == c0767Hj0) {
                                        Q2 = booleanValue ? new C2822aS1(c8827yS1, z5 ? 1 : 0) : new C2822aS1(c8827yS1, 1);
                                        to.l0(Q2);
                                    }
                                    InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) Q2;
                                    EnumC6546pK1 enumC6546pK1 = booleanValue ? e2.a.a : e2.b.a;
                                    C3323cS1 c3323cS1 = new C3323cS1(interfaceC0439Ef0);
                                    C9113zb1 c9113zb1 = C9113zb1.b;
                                    boolean i6 = to.i(interfaceC2640Zj2);
                                    Object Q3 = to.Q();
                                    if (i6 || Q3 == c0767Hj0) {
                                        Q3 = new ZR1(interfaceC2640Zj2, null);
                                        to.l0(Q3);
                                    }
                                    VS2.h(c3323cS1, booleanValue, enumC6546pK1, e2.c, 0L, AbstractC8372wd2.a(c9113zb1, interfaceC2640Zj2, (InterfaceC0959Jf0) Q3), to, 0);
                                    i5++;
                                    z5 = false;
                                }
                                to.r(z5);
                            }
                            to.r(z5);
                            to.r(z5);
                        }
                    }
                    to.b0(-880741817);
                    to.r(false);
                }
                return c0589Fq2;
            case 4:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    to2.b0(-366098986);
                    InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) obj4;
                    boolean g = to2.g(interfaceC1367Nd1) | to2.g(C7797uL.a);
                    Object Q4 = to2.Q();
                    if (g || Q4 == c0767Hj0) {
                        Q4 = new C5982n41(27, interfaceC1367Nd1, (C1466Oc0) obj3);
                        to2.l0(Q4);
                    }
                    to2.r(false);
                    LU2.a((InterfaceC0439Ef0) Q4, null, false, null, null, RN.a, to2, 196608, 30);
                }
                return c0589Fq2;
            case 5:
                TO to3 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to3.F()) {
                    to3.V();
                } else {
                    to3.b0(434042318);
                    String str12 = (String) obj4;
                    if (TX2.b(str12, "male")) {
                        f = AT0.f(to3, 1398774261, R.string.settings_core_personal_gender_male, to3, false);
                    } else if (TX2.b(str12, "female")) {
                        f = AT0.f(to3, 1398777463, R.string.settings_core_personal_gender_female, to3, false);
                    } else {
                        to3.b0(1398779778);
                        to3.r(false);
                        str3 = (String) obj3;
                        to3.r(false);
                        AbstractC2020Tk2.b(str3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to3, 0, 0, 131070);
                    }
                    str3 = f;
                    to3.r(false);
                    AbstractC2020Tk2.b(str3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to3, 0, 0, 131070);
                }
                return c0589Fq2;
            case 6:
                TO to4 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to4.F()) {
                    to4.V();
                } else {
                    C8105vZ1 c8105vZ1 = (C8105vZ1) obj4;
                    int i7 = c8105vZ1.i;
                    String str13 = c8105vZ1.b;
                    if (i7 > 0) {
                        to4.b0(-1804628765);
                        int i8 = c8105vZ1.i;
                        h = p13.h(R.string.toolsui_sites_offline_body_n, new Object[]{str13, AbstractC8320wQ2.g((Context) obj3, R.plurals.toolsui_sites_entries, i8, String.valueOf(i8))}, to4);
                        to4.r(false);
                    } else {
                        to4.b0(-1804348432);
                        h = p13.h(R.string.toolsui_sites_offline_body, new Object[]{str13}, to4);
                        to4.r(false);
                    }
                    AbstractC2020Tk2.b(h, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to4, 0, 0, 131070);
                }
                return c0589Fq2;
            case 7:
                float floatValue2 = ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                C7891ui1 c7891ui1 = new C7891ui1(C0767Hj0.q(floatValue2, (List) obj4));
                List list4 = AbstractC7478t32.a;
                ((InterfaceC1367Nd1) obj3).setValue(c7891ui1);
                return c0589Fq2;
            case 8:
                TO to5 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to5.F()) {
                    to5.V();
                } else {
                    EnumC4655hm enumC4655hm = (EnumC4655hm) obj4;
                    AbstractC8324wR2.c(enumC4655hm, 56, ((EnumC4655hm) obj3) == enumC4655hm, null, to5, 48);
                }
                return c0589Fq2;
            case 9:
                TO to6 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to6.F()) {
                    to6.V();
                } else {
                    List list5 = AbstractC2514Ye0.a;
                    ArrayList arrayList = AbstractC1444Nw2.a;
                    if (AbstractC2514Ye0.c((String) ((InterfaceC1367Nd1) obj3).getValue())) {
                        str5 = AT0.f(to6, -1465793847, R.string.settings_voice_brain_model_auto_hint, to6, false);
                    } else {
                        to6.b0(1805119258);
                        S7 s7 = (S7) obj4;
                        if (s7 != null && (str4 = s7.Q) != null && !AbstractC2396Xa2.p(str4)) {
                            str5 = str4;
                        }
                        if (str5 == null) {
                            str5 = p13.g(R.string.settings_voice_brain_model_id_hint, to6);
                        }
                        to6.r(false);
                    }
                    AbstractC2020Tk2.b(str5, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to6, 0, 0, 131070);
                }
                return c0589Fq2;
            default:
                TO to7 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to7.F()) {
                    to7.V();
                } else {
                    AbstractC2020Tk2.b(AS2.h((C6675pq2) obj4, (String) obj3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to7, 0, 0, 131070);
                }
                return c0589Fq2;
        }
    }
}
