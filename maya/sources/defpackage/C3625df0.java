package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: df0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3625df0 {
    public static final Object h = new Object();
    public final InterfaceC3374cf0 a;
    public final InterfaceC0439Ef0 b;
    public final InterfaceC0543Ff0 c;
    public final InterfaceC0439Ef0 d;
    public final InterfaceC0439Ef0 e;
    public final InterfaceC0543Ff0 f;
    public volatile List g;

    public C3625df0(C2335Wl1 c2335Wl1, E0 e0, Q7 q7, InterfaceC0543Ff0 interfaceC0543Ff0) {
        C2618Ze0 c2618Ze0 = C2618Ze0.V;
        C3309cP c3309cP = C3309cP.r0;
        this.a = c2335Wl1;
        this.b = e0;
        this.c = q7;
        this.d = c2618Ze0;
        this.e = c3309cP;
        this.f = interfaceC0543Ff0;
        this.g = H30.N;
    }

    public static EnumC2873af0 a(EnumC3875ef0 enumC3875ef0) {
        int ordinal = enumC3875ef0.ordinal();
        return ordinal != 4 ? ordinal != 5 ? ordinal != 6 ? ordinal != 7 ? EnumC2873af0.T : EnumC2873af0.S : EnumC2873af0.R : EnumC2873af0.Q : EnumC2873af0.P;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003d, code lost:
    
        if (r1 == null) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C3124bf0 d(ArrayList arrayList, HashMap hashMap, long j, C3625df0 c3625df0, C0142Bj c0142Bj, C0038Aj c0038Aj, long j2, int i) {
        String str;
        String str2 = c0038Aj.a;
        C0142Bj c0142Bj2 = new C0142Bj(str2, j2, c0038Aj.b, arrayList, CP0.i(str2, hashMap), j);
        c3625df0.c.l(c0142Bj2);
        String str3 = c0142Bj != null ? c0142Bj.a : null;
        String str4 = c0038Aj.a;
        boolean z = !TX2.b(str3, str4);
        if (c0142Bj != null && (str = c0142Bj.a) != null) {
            if (AbstractC2396Xa2.p(str)) {
                str = null;
            }
        }
        str = "none";
        StringBuilder o = AbstractC8195vw.o("AGENTIC free pick=", str4, " was=", str, " probes=");
        o.append(i);
        c3625df0.f.l(o.toString());
        return new C3124bf0(c0142Bj2, null, i, z);
    }

    public final void b(String str) {
        Map map;
        if (AbstractC2396Xa2.p(str)) {
            return;
        }
        C0142Bj c0142Bj = (C0142Bj) this.b.a();
        if (c0142Bj == null) {
            c0142Bj = new C0142Bj("", 0L, false, H30.N, I30.N, 0L);
        }
        Object a = this.d.a();
        Map map2 = c0142Bj.e;
        if (map2.isEmpty()) {
            map = Collections.singletonMap(str, a);
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map2);
            linkedHashMap.put(str, a);
            map = linkedHashMap;
        }
        List<Map.Entry> m0 = SK.m0(12, SK.k0(map.entrySet(), new IT(17)));
        int e = CP0.e(UK.t(m0, 10));
        if (e < 16) {
            e = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(e);
        for (Map.Entry entry : m0) {
            linkedHashMap2.put(entry.getKey(), entry.getValue());
        }
        this.c.l(new C0142Bj(c0142Bj.a, c0142Bj.b, c0142Bj.c, c0142Bj.d, linkedHashMap2, c0142Bj.f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:395:0x05cb, code lost:
    
        r9 = r15;
        r4 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r9v27 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C3124bf0 c(boolean z) {
        String str;
        JSONArray jSONArray;
        ?? arrayList;
        boolean z2;
        Object obj;
        String str2;
        String str3;
        int i;
        EnumC2873af0 enumC2873af0;
        boolean z3;
        Object obj2;
        Object obj3;
        String str4;
        Map map;
        String str5;
        Iterator it;
        Long a;
        String str6;
        C0142Bj c0142Bj = (C0142Bj) this.b.a();
        long longValue = ((Number) this.d.a()).longValue();
        try {
            str = ((C2335Wl1) this.a).a();
        } catch (Exception unused) {
            str = null;
        }
        boolean z4 = false;
        String str7 = "nothing";
        if (str == null) {
            InterfaceC0543Ff0 interfaceC0543Ff0 = this.f;
            if (c0142Bj != null && (str6 = c0142Bj.a) != null) {
                String str8 = AbstractC2396Xa2.p(str6) ? null : str6;
                if (str8 != null) {
                    str7 = str8;
                }
            }
            interfaceC0543Ff0.l("AGENTIC free list unreachable - keeping ".concat(str7));
            return new C3124bf0(h(), EnumC2873af0.N, 0, false);
        }
        List list = AbstractC2514Ye0.a;
        String str9 = (String) this.e.a();
        try {
            jSONArray = new JSONObject(str).optJSONArray("data");
        } catch (Exception unused2) {
            jSONArray = null;
        }
        H30 h30 = H30.N;
        String str10 = "";
        if (jSONArray == null) {
            arrayList = h30;
        } else {
            arrayList = new ArrayList(jSONArray.length());
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                if (optJSONObject != null) {
                    String obj4 = AbstractC1564Pa2.s0(optJSONObject.isNull("id") ? "" : optJSONObject.optString("id")).toString();
                    if (obj4.length() != 0) {
                        JSONObject optJSONObject2 = optJSONObject.optJSONObject("pricing");
                        JSONObject optJSONObject3 = optJSONObject.optJSONObject("architecture");
                        JSONObject optJSONObject4 = optJSONObject.optJSONObject("benchmarks");
                        JSONObject optJSONObject5 = optJSONObject4 != null ? optJSONObject4.optJSONObject("artificial_analysis") : null;
                        Double b = AbstractC2514Ye0.b("prompt", optJSONObject2);
                        Double b2 = AbstractC2514Ye0.b("completion", optJSONObject2);
                        Double b3 = AbstractC2514Ye0.b("request", optJSONObject2);
                        int optInt = optJSONObject.optInt("context_length", 0);
                        Set d = AbstractC2514Ye0.d(optJSONObject3 != null ? optJSONObject3.optJSONArray("input_modalities") : null);
                        Set d2 = AbstractC2514Ye0.d(optJSONObject3 != null ? optJSONObject3.optJSONArray("output_modalities") : null);
                        Set d3 = AbstractC2514Ye0.d(optJSONObject.optJSONArray("supported_parameters"));
                        String obj5 = AbstractC1564Pa2.s0(optJSONObject.isNull("expiration_date") ? "" : optJSONObject.optString("expiration_date")).toString();
                        JSONObject optJSONObject6 = optJSONObject.optJSONObject("reasoning");
                        arrayList.add(new C2410Xe0(obj4, b, b2, b3, optInt, d, d2, d3, obj5, optJSONObject6 != null && optJSONObject6.optBoolean("mandatory", false), AbstractC2514Ye0.b("intelligence_index", optJSONObject5), AbstractC2514Ye0.b("agentic_index", optJSONObject5)));
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (true) {
            boolean hasNext = it2.hasNext();
            List list2 = AbstractC2514Ye0.a;
            if (!hasNext) {
                break;
            }
            Object next = it2.next();
            C2410Xe0 c2410Xe0 = (C2410Xe0) next;
            String str11 = c2410Xe0.a;
            if (!AbstractC2396Xa2.u(str11, "~", false) && (AbstractC2396Xa2.m(str11, ":free", false) || str11.equals("openrouter/free"))) {
                if (TX2.a(c2410Xe0.b, 0.0d) && TX2.a(c2410Xe0.c, 0.0d)) {
                    Double d4 = c2410Xe0.d;
                    if ((d4 != null ? d4.doubleValue() : 0.0d) == 0.0d && c2410Xe0.h.contains("tools") && c2410Xe0.f.contains("text") && c2410Xe0.g.contains("text") && c2410Xe0.e >= 100000 && ((a = AbstractC2514Ye0.a(c2410Xe0.i, str9)) == null || a.longValue() > 3)) {
                        arrayList2.add(next);
                    }
                }
            }
        }
        ArrayList arrayList3 = new ArrayList(UK.t(arrayList2, 10));
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            C2410Xe0 c2410Xe02 = (C2410Xe0) it3.next();
            String str12 = c2410Xe02.a;
            boolean contains = c2410Xe02.f.contains("image");
            Double d5 = c2410Xe02.k;
            double doubleValue = d5 != null ? d5.doubleValue() : 12.0d;
            Double d6 = c2410Xe02.l;
            double doubleValue2 = ((d6 != null ? d6.doubleValue() : 0.0d) / 2.0d) + doubleValue;
            if (c2410Xe02.f.contains("image")) {
                doubleValue2 += 5.0d;
            }
            int i3 = c2410Xe02.e;
            double d7 = doubleValue2 + (i3 >= 1000000 ? 6.0d : i3 >= 250000 ? 4.0d : 0.0d);
            List list3 = AbstractC2514Ye0.a;
            boolean z5 = list3 instanceof Collection;
            String str13 = c2410Xe02.a;
            if (!z5 || !list3.isEmpty()) {
                Iterator it4 = list3.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    }
                    if (AbstractC2396Xa2.u(str13, (String) it4.next(), z4)) {
                        d7 += 4.0d;
                        break;
                    }
                }
            }
            if (c2410Xe02.j) {
                d7 -= 10.0d;
            }
            String lowerCase = str13.toLowerCase(Locale.ROOT);
            List list4 = AbstractC2514Ye0.b;
            if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                Iterator it5 = list4.iterator();
                while (it5.hasNext()) {
                    it = it3;
                    if (AbstractC1564Pa2.x(lowerCase, (String) it5.next(), false)) {
                        d7 -= 8.0d;
                        break;
                    }
                    it3 = it;
                }
            }
            it = it3;
            Set set = c2410Xe02.g;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator it6 = set.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        break;
                    }
                    if (!TX2.b((String) it6.next(), "text")) {
                        d7 -= 10.0d;
                        break;
                    }
                }
            }
            Long a2 = AbstractC2514Ye0.a(c2410Xe02.i, str9);
            if (a2 != null && a2.longValue() <= 14) {
                d7 -= 6.0d;
            }
            arrayList3.add(new C2306We0(str12, contains, c2410Xe02.e, d7, str13.equals("openrouter/free")));
            it3 = it;
            z4 = false;
        }
        List<C2306We0> k0 = SK.k0(arrayList3, new C7107ra(new C7107ra(new IT(16), 8), 7));
        if (!k0.isEmpty()) {
            if (!k0.isEmpty()) {
                Iterator it7 = k0.iterator();
                while (it7.hasNext()) {
                    if (((C2306We0) it7.next()).e) {
                        break;
                    }
                }
            }
            k0 = SK.e0(new C2306We0("openrouter/free", false, 0, 0.0d, true), k0);
        }
        ArrayList arrayList4 = new ArrayList(UK.t(k0, 10));
        for (C2306We0 c2306We0 : k0) {
            arrayList4.add(new C0038Aj(c2306We0.a, c2306We0.b));
        }
        this.g = arrayList4;
        if (arrayList4.isEmpty()) {
            this.f.l("AGENTIC free list has no free model with tools");
            this.c.l(new C0142Bj("", 0L, false, h30, I30.N, longValue));
            return new C3124bf0(null, EnumC2873af0.O, 0, (c0142Bj == null || (str5 = c0142Bj.a) == null || !(AbstractC2396Xa2.p(str5) ^ true)) ? false : true);
        }
        HashMap hashMap = new HashMap();
        if (!z && c0142Bj != null && (map = c0142Bj.e) != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str14 = (String) entry.getKey();
                long longValue2 = ((Number) entry.getValue()).longValue();
                if (longValue - longValue2 < 21600000 && !arrayList4.isEmpty()) {
                    Iterator it8 = arrayList4.iterator();
                    while (true) {
                        if (!it8.hasNext()) {
                            break;
                        }
                        if (TX2.b(((C0038Aj) it8.next()).a, str14)) {
                            hashMap.put(str14, Long.valueOf(longValue2));
                            break;
                        }
                    }
                }
            }
        }
        if (c0142Bj != null && (!AbstractC2396Xa2.p(c0142Bj.a)) && !arrayList4.isEmpty()) {
            Iterator it9 = arrayList4.iterator();
            while (it9.hasNext()) {
                if (TX2.b(((C0038Aj) it9.next()).a, c0142Bj.a)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        boolean z6 = z2 && !z && !hashMap.containsKey(c0142Bj.a) && longValue - c0142Bj.b < 21600000;
        ArrayList arrayList5 = new ArrayList();
        Iterator it10 = arrayList4.iterator();
        while (it10.hasNext()) {
            Object next2 = it10.next();
            if (!hashMap.containsKey(((C0038Aj) next2).a)) {
                arrayList5.add(next2);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator it11 = arrayList5.iterator();
        while (it11.hasNext()) {
            Object next3 = it11.next();
            if (!TX2.b(((C0038Aj) next3).a, "openrouter/free")) {
                arrayList6.add(next3);
            }
        }
        Iterator it12 = arrayList5.iterator();
        while (true) {
            if (!it12.hasNext()) {
                obj = null;
                break;
            }
            obj = it12.next();
            if (TX2.b(((C0038Aj) obj).a, "openrouter/free")) {
                break;
            }
        }
        C0038Aj c0038Aj = (C0038Aj) obj;
        InterfaceC0543Ff0 interfaceC0543Ff02 = this.f;
        int size = arrayList4.size();
        C0038Aj c0038Aj2 = (C0038Aj) SK.M(arrayList5);
        String str15 = "none";
        if (c0038Aj2 == null || (str2 = c0038Aj2.a) == null) {
            str2 = "none";
        }
        if (c0142Bj != null && (str4 = c0142Bj.a) != null) {
            if (AbstractC2396Xa2.p(str4)) {
                str4 = null;
            }
            if (str4 != null) {
                str15 = str4;
            }
        }
        StringBuilder l = AbstractC8195vw.l("AGENTIC free list ranked=", size, " top=", str2, " in_use=");
        l.append(str15);
        interfaceC0543Ff02.l(l.toString());
        ArrayList arrayList7 = new ArrayList();
        HashSet hashSet = new HashSet();
        int i4 = c0038Aj != null ? 2 : 3;
        Iterator it13 = arrayList6.iterator();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (!it13.hasNext()) {
                str3 = str10;
                break;
            }
            C0038Aj c0038Aj3 = (C0038Aj) it13.next();
            if (z6) {
                str3 = str10;
                if (TX2.b(c0038Aj3.a, c0142Bj.a)) {
                    return d(arrayList4, hashMap, longValue, this, c0142Bj, c0038Aj3, c0142Bj.b, i6);
                }
            } else {
                str3 = str10;
            }
            String str16 = c0038Aj3.a;
            if (!hashSet.contains(AbstractC1564Pa2.l0(str16, '/', str16))) {
                if (i6 >= i4) {
                    break;
                }
                i6++;
                EnumC3875ef0 f = f(c0038Aj3.a);
                int ordinal = f.ordinal();
                if (ordinal == 0) {
                    return d(arrayList4, hashMap, longValue, this, c0142Bj, c0038Aj3, ((Number) this.d.a()).longValue(), i6);
                }
                Iterator it14 = it13;
                if (ordinal == 1 || ordinal == 2 || ordinal == 3) {
                    hashMap.put(c0038Aj3.a, this.d.a());
                    i5++;
                } else {
                    if (ordinal != 6 && ordinal != 7) {
                        enumC2873af0 = a(f);
                        i = i6;
                        break;
                    }
                    hashMap.put(c0038Aj3.a, this.d.a());
                    arrayList7.add(f);
                    String str17 = c0038Aj3.a;
                    hashSet.add(AbstractC1564Pa2.l0(str17, '/', str17));
                }
                str10 = str3;
                it13 = it14;
            } else {
                str10 = str3;
            }
        }
        if (enumC2873af0 == null && z6) {
            Iterator it15 = arrayList4.iterator();
            while (true) {
                if (!it15.hasNext()) {
                    obj3 = null;
                    break;
                }
                obj3 = it15.next();
                if (TX2.b(((C0038Aj) obj3).a, c0142Bj.a)) {
                    break;
                }
            }
            C0038Aj c0038Aj4 = (C0038Aj) obj3;
            if (c0038Aj4 != null) {
                return d(arrayList4, hashMap, longValue, this, c0142Bj, c0038Aj4, c0142Bj.b, i);
            }
        }
        if (enumC2873af0 == null && c0038Aj != null) {
            i++;
            EnumC3875ef0 f2 = f(c0038Aj.a);
            int ordinal2 = f2.ordinal();
            if (ordinal2 == 0) {
                return d(arrayList4, hashMap, longValue, this, c0142Bj, c0038Aj, ((Number) this.d.a()).longValue(), i);
            }
            if (ordinal2 == 1 || ordinal2 == 2 || ordinal2 == 3) {
                hashMap.put(c0038Aj.a, this.d.a());
                i5++;
            } else if (ordinal2 == 6 || ordinal2 == 7) {
                hashMap.put(c0038Aj.a, this.d.a());
                arrayList7.add(f2);
            } else {
                enumC2873af0 = a(f2);
            }
        }
        if (enumC2873af0 == null && arrayList7.size() >= 2 && i5 == 0 && SK.E(arrayList7).size() == 1) {
            z3 = false;
            enumC2873af0 = a((EnumC3875ef0) arrayList7.get(0));
        } else {
            z3 = false;
        }
        String str18 = (!z2 || hashMap.containsKey(c0142Bj.a)) ? str3 : c0142Bj.a;
        long j = str18.length() == 0 ? 0L : c0142Bj.b;
        Iterator it16 = arrayList4.iterator();
        while (true) {
            if (!it16.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it16.next();
            if (TX2.b(((C0038Aj) obj2).a, str18)) {
                break;
            }
        }
        C0038Aj c0038Aj5 = (C0038Aj) obj2;
        if (c0038Aj5 != null) {
            z3 = c0038Aj5.b;
        }
        C0142Bj c0142Bj2 = new C0142Bj(str18, j, z3, arrayList4, hashMap, longValue);
        this.c.l(c0142Bj2);
        if (enumC2873af0 == null) {
            enumC2873af0 = EnumC2873af0.U;
        }
        this.f.l("AGENTIC free pick none why=" + enumC2873af0 + " probes=" + i + " kept=" + ((Object) (str18.length() == 0 ? "nothing" : str18)));
        if (str18.length() <= 0) {
            c0142Bj2 = null;
        }
        return new C3124bf0(c0142Bj2, enumC2873af0, i, !((c0142Bj != null ? c0142Bj.a : null) == null ? str3 : r2).equals(str18));
    }

    public final C0038Aj e(String str, HashSet hashSet) {
        Map map;
        Long l;
        C0142Bj c0142Bj = (C0142Bj) this.b.a();
        long longValue = ((Number) this.d.a()).longValue();
        List list = this.g;
        Object obj = null;
        if (list.isEmpty()) {
            list = c0142Bj != null ? c0142Bj.d : null;
            if (list == null) {
                list = H30.N;
            }
        }
        for (Object obj2 : list) {
            C0038Aj c0038Aj = (C0038Aj) obj2;
            if (!TX2.b(c0038Aj.a, str) && !hashSet.contains(c0038Aj.a) && (c0142Bj == null || (map = c0142Bj.e) == null || (l = (Long) map.get(c0038Aj.a)) == null || longValue - l.longValue() >= 21600000)) {
                obj = obj2;
                break;
            }
        }
        return (C0038Aj) obj;
    }

    public final EnumC3875ef0 f(String str) {
        EnumC3875ef0 enumC3875ef0;
        InterfaceC0439Ef0 interfaceC0439Ef0 = this.d;
        long longValue = ((Number) interfaceC0439Ef0.a()).longValue();
        try {
            enumC3875ef0 = ((C2335Wl1) this.a).b(str);
        } catch (Exception unused) {
            enumC3875ef0 = EnumC3875ef0.V;
        }
        this.f.l("AGENTIC free probe model=" + str + " verdict=" + enumC3875ef0 + " ms=" + (((Number) interfaceC0439Ef0.a()).longValue() - longValue));
        return enumC3875ef0;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(String str) {
        Object obj;
        boolean z;
        boolean z2;
        List list;
        Object obj2;
        List list2;
        Map map;
        if (AbstractC2396Xa2.p(str)) {
            return;
        }
        C0142Bj c0142Bj = (C0142Bj) this.b.a();
        long longValue = ((Number) this.d.a()).longValue();
        if (c0142Bj == null || !TX2.b(c0142Bj.a, str) || c0142Bj.e.containsKey(str) || longValue - c0142Bj.b >= 600000) {
            Iterator it = this.g.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (TX2.b(((C0038Aj) obj).a, str)) {
                        break;
                    }
                }
            }
            C0038Aj c0038Aj = (C0038Aj) obj;
            if (c0038Aj != null) {
                z = c0038Aj.b;
            } else {
                if (c0142Bj != null && (list = c0142Bj.d) != null) {
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj2 = null;
                            break;
                        } else {
                            obj2 = it2.next();
                            if (TX2.b(((C0038Aj) obj2).a, str)) {
                                break;
                            }
                        }
                    }
                    C0038Aj c0038Aj2 = (C0038Aj) obj2;
                    if (c0038Aj2 != null) {
                        z = c0038Aj2.b;
                    }
                }
                if (c0142Bj != null && c0142Bj.c && TX2.b(c0142Bj.a, str)) {
                    z2 = true;
                    InterfaceC0543Ff0 interfaceC0543Ff0 = this.c;
                    list2 = this.g;
                    if (list2.isEmpty()) {
                        list2 = c0142Bj != null ? c0142Bj.d : null;
                        if (list2 == null) {
                            list2 = H30.N;
                        }
                    }
                    List list3 = list2;
                    map = c0142Bj != null ? c0142Bj.e : null;
                    if (map == null) {
                        map = I30.N;
                    }
                    interfaceC0543Ff0.l(new C0142Bj(str, longValue, z2, list3, CP0.i(str, map), c0142Bj == null ? c0142Bj.f : 0L));
                }
                z = false;
            }
            z2 = z;
            InterfaceC0543Ff0 interfaceC0543Ff02 = this.c;
            list2 = this.g;
            if (list2.isEmpty()) {
            }
            List list32 = list2;
            if (c0142Bj != null) {
            }
            if (map == null) {
            }
            interfaceC0543Ff02.l(new C0142Bj(str, longValue, z2, list32, CP0.i(str, map), c0142Bj == null ? c0142Bj.f : 0L));
        }
    }

    public final C0142Bj h() {
        C0142Bj c0142Bj = (C0142Bj) this.b.a();
        if (c0142Bj == null) {
            return null;
        }
        String str = c0142Bj.a;
        if (AbstractC2396Xa2.p(str)) {
            return null;
        }
        Long l = (Long) c0142Bj.e.get(str);
        if (l == null) {
            return c0142Bj;
        }
        if (((Number) this.d.a()).longValue() - l.longValue() < 21600000) {
            return null;
        }
        return c0142Bj;
    }
}
