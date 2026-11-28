package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* renamed from: ik0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4898ik0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ C1727Qp1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4898ik0(String str, C1727Qp1 c1727Qp1, CS cs) {
        super(2, cs);
        this.R = str;
        this.S = c1727Qp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4898ik0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4898ik0(this.R, this.S, cs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0381 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List, java.lang.Iterable] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        char c;
        ?? r1;
        long j;
        boolean z;
        Iterator it;
        boolean z2;
        TimeZone timeZone;
        ArrayList arrayList;
        int i;
        LX2.c(obj);
        Map map = OC0.a;
        C1727Qp1 c1727Qp1 = this.S;
        long longValue = c1727Qp1 != null ? ((Number) c1727Qp1.N).longValue() : 0L;
        long longValue2 = c1727Qp1 != null ? ((Number) c1727Qp1.O).longValue() : 0L;
        TimeZone timeZone2 = TimeZone.getDefault();
        List m = XT1.m(XT1.l(XT1.f(new C0893Io2(AbstractC1564Pa2.R(this.R), C0619Fy0.b0), C0619Fy0.c0), 401));
        boolean z3 = m.size() > 400;
        boolean isEmpty = m.isEmpty();
        H30 h30 = H30.N;
        if (isEmpty) {
            return new MC0(h30, h30, h30, 0, 0, "", false, "File khaali thi");
        }
        Iterator it2 = m.iterator();
        int i2 = 0;
        loop0: while (true) {
            boolean hasNext = it2.hasNext();
            Map map2 = OC0.a;
            if (!hasNext) {
                break;
            }
            int i3 = i2 + 1;
            String str = (String) it2.next();
            if (i2 > 8) {
                break;
            }
            Iterator it3 = TK.m(',', '\t', ';').iterator();
            c = ',';
            int i4 = 0;
            while (it3.hasNext()) {
                char charValue = ((Character) it3.next()).charValue();
                int size = OC0.d(str, charValue).size();
                if (size > i4) {
                    c = charValue;
                    i4 = size;
                }
            }
            r1 = OC0.d(str, c);
            if (r1.size() >= 2 && !r1.isEmpty()) {
                Iterator it4 = r1.iterator();
                while (it4.hasNext()) {
                    if (OC0.a((String) it4.next()) != null) {
                        break loop0;
                    }
                }
            }
            i2 = i3;
        }
        i2 = -1;
        c = ',';
        r1 = h30;
        if (i2 < 0) {
            return new MC0(h30, h30, h30, 0, 0, "", false, "Is file me koi pehchana column nahi mila. Chahiye: spend / amount spent, leads / results, conversions, impressions, clicks, reach, revenue - aur date ho to 2026-09-18 wale format me.");
        }
        ArrayList arrayList2 = new ArrayList(UK.t(r1, 10));
        Iterator it5 = r1.iterator();
        while (it5.hasNext()) {
            arrayList2.add(OC0.a((String) it5.next()));
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int i5 = 0;
        for (Object obj2 : r1) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                TK.s();
                throw null;
            }
            String str2 = (String) obj2;
            LC0 lc0 = (LC0) arrayList2.get(i5);
            if (lc0 instanceof JC0) {
                arrayList3.add(AbstractC1564Pa2.s0(str2).toString() + " -> " + ((JC0) lc0).a.O);
            } else if (lc0 instanceof KC0) {
                arrayList3.add(AbstractC1564Pa2.s0(str2).toString() + " -> period start");
            } else if (lc0 instanceof IC0) {
                arrayList3.add(AbstractC1564Pa2.s0(str2).toString() + " -> period end");
            } else if (lc0 instanceof HC0) {
                arrayList3.add(AbstractC1564Pa2.s0(str2).toString() + " -> date");
            } else if (!AbstractC2396Xa2.p(str2)) {
                AbstractC8195vw.w(str2, arrayList4);
            }
            i5 = i6;
        }
        if (!arrayList2.isEmpty()) {
            Iterator it6 = arrayList2.iterator();
            while (it6.hasNext()) {
                if (((LC0) it6.next()) instanceof JC0) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    HashSet hashSet = new HashSet();
                    int i7 = i2 + 1;
                    int min = Math.min(m.size(), 400);
                    int i8 = 0;
                    int i9 = 0;
                    while (i7 < min) {
                        long j2 = longValue;
                        ArrayList d = OC0.d((String) m.get(i7), c);
                        char c2 = c;
                        if (d.size() < 2) {
                            i8++;
                            timeZone = timeZone2;
                            arrayList = arrayList2;
                            i = 1;
                            j = longValue2;
                        } else {
                            Iterator it7 = d.iterator();
                            int i10 = 0;
                            long j3 = 0;
                            long j4 = 0;
                            long j5 = 0;
                            while (it7.hasNext()) {
                                int i11 = i10 + 1;
                                String str3 = (String) it7.next();
                                LC0 lc02 = (LC0) SK.N(i10, arrayList2);
                                long j6 = longValue2;
                                if (lc02 instanceof KC0) {
                                    Long b = OC0.b(str3, timeZone2);
                                    if (b != null) {
                                        j3 = b.longValue();
                                    }
                                } else if (lc02 instanceof IC0) {
                                    Long b2 = OC0.b(str3, timeZone2);
                                    if (b2 != null) {
                                        j4 = b2.longValue() + 86399999;
                                    }
                                } else if (lc02 instanceof HC0) {
                                    Long b3 = OC0.b(str3, timeZone2);
                                    if (b3 != null) {
                                        j5 = b3.longValue();
                                    }
                                } else {
                                    boolean z4 = lc02 instanceof JC0;
                                }
                                i10 = i11;
                                longValue2 = j6;
                            }
                            j = longValue2;
                            if (j3 <= 0 || j4 <= j3) {
                                if (j5 > 0) {
                                    j4 = j5 + 86399999;
                                    j3 = j5;
                                } else {
                                    j3 = j2;
                                    j4 = j;
                                    z = false;
                                    it = d.iterator();
                                    int i12 = 0;
                                    z2 = false;
                                    while (it.hasNext()) {
                                        int i13 = i12 + 1;
                                        String str4 = (String) it.next();
                                        Object N = SK.N(i12, arrayList2);
                                        TimeZone timeZone3 = timeZone2;
                                        JC0 jc0 = N instanceof JC0 ? (JC0) N : null;
                                        if (jc0 != null) {
                                            String obj3 = AbstractC1564Pa2.s0(str4).toString();
                                            if (obj3.length() != 0 && !obj3.equals("-") && !obj3.equalsIgnoreCase("n/a")) {
                                                Double a = YC0.a(obj3);
                                                if (a == null) {
                                                    i9++;
                                                    i12 = i13;
                                                    timeZone2 = timeZone3;
                                                } else {
                                                    ArrayList arrayList5 = arrayList2;
                                                    C7420sp2 c7420sp2 = new C7420sp2(jc0.a, Long.valueOf(j3), Long.valueOf(j4));
                                                    Double d2 = (Double) linkedHashMap.get(c7420sp2);
                                                    if (d2 == null) {
                                                        d2 = Double.valueOf(0.0d);
                                                    }
                                                    linkedHashMap.put(c7420sp2, Double.valueOf(a.doubleValue() + d2.doubleValue()));
                                                    if (z) {
                                                        hashSet.add(c7420sp2);
                                                    }
                                                    i12 = i13;
                                                    timeZone2 = timeZone3;
                                                    arrayList2 = arrayList5;
                                                    z2 = true;
                                                }
                                            }
                                        }
                                        i12 = i13;
                                        timeZone2 = timeZone3;
                                        arrayList2 = arrayList2;
                                    }
                                    timeZone = timeZone2;
                                    arrayList = arrayList2;
                                    i = 1;
                                    if (z2) {
                                        i8++;
                                    }
                                }
                            }
                            z = true;
                            it = d.iterator();
                            int i122 = 0;
                            z2 = false;
                            while (it.hasNext()) {
                            }
                            timeZone = timeZone2;
                            arrayList = arrayList2;
                            i = 1;
                            if (z2) {
                            }
                        }
                        i7 += i;
                        c = c2;
                        timeZone2 = timeZone;
                        longValue = j2;
                        arrayList2 = arrayList;
                        longValue2 = j;
                    }
                    if (linkedHashMap.isEmpty()) {
                        return new MC0(h30, arrayList3, arrayList4, i8, i9, OC0.c(r1), z3, AbstractC5894mj.i("Column pehchan liye, par kisi bhi line se number nahi padha ja saka (", i8, " lines chhodi)."));
                    }
                    int i14 = i8;
                    List<Map.Entry> l0 = SK.l0(linkedHashMap.entrySet(), 60);
                    ArrayList arrayList6 = new ArrayList(UK.t(l0, 10));
                    for (Map.Entry entry : l0) {
                        C7420sp2 c7420sp22 = (C7420sp2) entry.getKey();
                        arrayList6.add(new NC0((XC0) c7420sp22.N, ((Double) entry.getValue()).doubleValue(), ((Number) c7420sp22.O).longValue(), ((Number) c7420sp22.P).longValue(), hashSet.contains(c7420sp22)));
                    }
                    return new MC0(arrayList6, arrayList3, arrayList4, i14, i9, OC0.c(r1), z3 || linkedHashMap.size() > 60, "");
                }
            }
        }
        return new MC0(h30, h30, h30, 0, 0, "", false, AbstractC1815Rl1.g("Header mila par usme koi number ka column nahi tha (jo mile: ", SK.R(SK.l0(arrayList4, 6), ", ", null, null, null, 62), "). Spend, leads, conversions, impressions, clicks, reach ya revenue wala column chahiye."));
    }
}
