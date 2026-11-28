package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* renamed from: es1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3928es1 {
    public final LinkedHashMap a = new LinkedHashMap();
    public final LinkedHashSet b = new LinkedHashSet();

    public final boolean a(C2078Tz0 c2078Tz0, String str, String str2, long j) {
        String str3;
        LinkedHashMap linkedHashMap;
        C3677ds1 c3677ds1;
        C3677ds1 c3677ds12;
        EnumC5932ms1 c = AbstractC4072fR2.c(c2078Tz0.b);
        if (c != null && !c.O) {
            String str4 = c2078Tz0.a;
            if (!AbstractC2396Xa2.p(str4)) {
                LinkedHashMap linkedHashMap2 = this.a;
                C3677ds1 c3677ds13 = (C3677ds1) linkedHashMap2.get(str4);
                if (c3677ds13 != null) {
                    EnumC5932ms1 enumC5932ms1 = c3677ds13.c;
                    if (!enumC5932ms1.O && enumC5932ms1 != EnumC5932ms1.U && enumC5932ms1 != EnumC5932ms1.V) {
                        return false;
                    }
                }
                String str5 = c2078Tz0.a;
                if (c3677ds13 == null) {
                    str3 = str5;
                    linkedHashMap = linkedHashMap2;
                    c3677ds1 = new C3677ds1(str5, AbstractC1564Pa2.p0(200, str), c, 0, null, j, j, null, null, null, 32664);
                    c3677ds12 = c3677ds13;
                } else {
                    str3 = str5;
                    linkedHashMap = linkedHashMap2;
                    c3677ds1 = c3677ds13;
                    c3677ds12 = c3677ds1;
                }
                linkedHashMap.put(str3, C3677ds1.a(c3677ds1, null, c, Math.max(c3677ds12 != null ? c3677ds12.d : 0, c2078Tz0.c), null, j, j, AbstractC1564Pa2.p0(4000, str2), 0.0d, true, null, false, null, null, 27187));
                return true;
            }
        }
        return false;
    }

    public final boolean b(C2078Tz0 c2078Tz0, String str, String str2, long j) {
        String str3 = c2078Tz0.a;
        if (AbstractC2396Xa2.p(str3)) {
            return false;
        }
        LinkedHashMap linkedHashMap = this.a;
        C3677ds1 c3677ds1 = (C3677ds1) linkedHashMap.get(str3);
        int i = c2078Tz0.c;
        if (c3677ds1 == null) {
            String p0 = AbstractC1564Pa2.p0(200, str);
            EnumC5932ms1 enumC5932ms1 = EnumC5932ms1.P;
            int i2 = i < 0 ? 0 : i;
            String p02 = AbstractC1564Pa2.p0(4000, str2);
            String c = AbstractC3571dR2.c(str);
            String str4 = c2078Tz0.a;
            linkedHashMap.put(str4, new C3677ds1(str4, p0, enumC5932ms1, i2, null, j, j, p02, null, c, 24208));
            return true;
        }
        if (!c3677ds1.c.O) {
            return false;
        }
        String str5 = c3677ds1.b;
        if (AbstractC2396Xa2.p(str5)) {
            str5 = AbstractC1564Pa2.p0(200, str);
        }
        int max = Math.max(c3677ds1.d, i);
        String p03 = AbstractC1564Pa2.p0(4000, str2);
        if (AbstractC2396Xa2.p(p03)) {
            p03 = c3677ds1.i;
        }
        String str6 = p03;
        String str7 = c3677ds1.n;
        linkedHashMap.put(str3, C3677ds1.a(c3677ds1, str5, null, max, null, j, 0L, str6, 0.0d, false, null, false, AbstractC2396Xa2.p(str7) ? AbstractC3571dR2.c(str) : str7, null, 24245));
        return true;
    }

    public final boolean c(long j) {
        LinkedHashMap linkedHashMap = this.a;
        boolean z = false;
        for (Map.Entry entry : SK.q0(linkedHashMap.entrySet())) {
            String str = (String) entry.getKey();
            C3677ds1 c3677ds1 = (C3677ds1) entry.getValue();
            if (!c3677ds1.c.O || j - c3677ds1.g <= 172800000) {
                linkedHashMap = linkedHashMap;
            } else {
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                linkedHashMap2.put(str, C3677ds1.a(c3677ds1, null, EnumC5932ms1.U, 0, null, 0L, j, null, 0.0d, true, null, false, null, null, 31611));
                linkedHashMap = linkedHashMap2;
                z = true;
            }
        }
        LinkedHashMap linkedHashMap3 = linkedHashMap;
        Collection values = linkedHashMap3.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : values) {
            C3677ds1 c3677ds12 = (C3677ds1) obj;
            if (!c3677ds12.c.O && j - Math.max(c3677ds12.h, c3677ds12.g) > 259200000) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C3677ds1) it.next()).a);
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            linkedHashMap3.remove((String) it2.next());
        }
        boolean z2 = z || (arrayList2.isEmpty() ^ true);
        Collection values2 = linkedHashMap3.values();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : values2) {
            if (!((C3677ds1) obj2).c.O) {
                arrayList3.add(obj2);
            }
        }
        List k0 = SK.k0(arrayList3, new C8403wl1(3));
        int size = linkedHashMap3.size() - 40;
        if (size <= 0) {
            return z2;
        }
        Iterator it3 = SK.l0(k0, size).iterator();
        while (it3.hasNext()) {
            linkedHashMap3.remove(((C3677ds1) it3.next()).a);
        }
        return true;
    }

    public final boolean d(String str) {
        LinkedHashMap linkedHashMap = this.a;
        C3677ds1 c3677ds1 = (C3677ds1) linkedHashMap.get(str);
        if (c3677ds1 == null) {
            return false;
        }
        if (c3677ds1.c != EnumC5932ms1.P) {
            return false;
        }
        linkedHashMap.put(str, C3677ds1.a(c3677ds1, null, EnumC5932ms1.Q, 0, null, 0L, 0L, null, 0.0d, false, null, false, null, null, 32763));
        return true;
    }
}
