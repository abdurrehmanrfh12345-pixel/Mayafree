package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: im, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4905im {
    public static final C4905im a = new Object();
    public static final List b;
    public static final String c;

    /* JADX WARN: Type inference failed for: r0v0, types: [im, java.lang.Object] */
    static {
        List m = TK.m(new C6906qm("maya_v1", "maya", "Maya", "Full body, stands in the screen", "Tum ek young Indian woman ho — lambe kaale baal jo khule rehte hain, brown aankhein, warm skin. Full body dikhti ho, khadi hui, casual kapdon me.", "promax", false, false, 35, 10, 960), new C6906qm("maya_studio", "maya", "Maya — studio", "Waist-up, closer in", "Tum ek young Indian woman ho — lambe kaale baal, brown aankhein. Kamar se upar dikhti ho, kaafi paas se, jaise video call pe ho.", "promax", false, false, 17, 20, 960));
        b = m;
        c = ((C6906qm) SK.K(m)).a;
    }

    public static C6906qm a(String str, List list) {
        Object obj;
        Object obj2;
        Iterator it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            if (TX2.b(((C6906qm) obj2).a, str)) {
                break;
            }
        }
        C6906qm c6906qm = (C6906qm) obj2;
        if (c6906qm != null) {
            return c6906qm;
        }
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (TX2.b(((C6906qm) next).a, c)) {
                obj = next;
                break;
            }
        }
        C6906qm c6906qm2 = (C6906qm) obj;
        return c6906qm2 == null ? (C6906qm) SK.K(list) : c6906qm2;
    }

    public static List b(String str, List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C6906qm c6906qm = (C6906qm) obj;
            if (!c6906qm.h && !c6906qm.g) {
                Set set = AbstractC1508Om2.a;
                EnumC2336Wl2 enumC2336Wl2 = EnumC2336Wl2.N;
                if (AbstractC1508Om2.a(enumC2336Wl2, EnumC8263wC1.P) || AbstractC1508Om2.b(c6906qm.f) == enumC2336Wl2) {
                    if (str == null || TX2.b(c6906qm.b, str)) {
                        arrayList.add(obj);
                    }
                }
            }
        }
        return SK.k0(arrayList, AbstractC6467p03.a(C2085Ub.l0, C2085Ub.m0));
    }

    public static List c(List list, String str, String str2, EnumC2336Wl2 enumC2336Wl2) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((C6906qm) obj).i) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return H30.N;
        }
        C6906qm a2 = a(str, arrayList);
        C5040jJ0 c5040jJ0 = new C5040jJ0();
        if (TX2.b(a2.b, str2)) {
            c5040jJ0.add(a2);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (TX2.b(((C6906qm) next).b, str2)) {
                arrayList2.add(next);
            }
        }
        c5040jJ0.addAll(arrayList2);
        c5040jJ0.add(a2);
        c5040jJ0.addAll(arrayList);
        C5040jJ0 e = AbstractC4716i03.e(c5040jJ0);
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        ListIterator listIterator = e.listIterator(0);
        while (true) {
            C7910un0 c7910un0 = (C7910un0) listIterator;
            if (!c7910un0.hasNext()) {
                break;
            }
            Object next2 = c7910un0.next();
            if (hashSet.add(((C6906qm) next2).a)) {
                arrayList3.add(next2);
            }
        }
        Set set = AbstractC1508Om2.a;
        EnumC8263wC1 enumC8263wC1 = EnumC8263wC1.P;
        if (AbstractC1508Om2.a(enumC2336Wl2, enumC8263wC1)) {
            return arrayList3;
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            Object next3 = it2.next();
            C6906qm c6906qm = (C6906qm) next3;
            if (!c6906qm.h && !c6906qm.g) {
                Set set2 = AbstractC1508Om2.a;
                EnumC2336Wl2 enumC2336Wl22 = EnumC2336Wl2.N;
                if (AbstractC1508Om2.a(enumC2336Wl22, enumC8263wC1) || AbstractC1508Om2.b(c6906qm.f) == enumC2336Wl22) {
                    arrayList4.add(next3);
                }
            }
        }
        return arrayList4;
    }

    public static boolean d(String str) {
        int length = str.length();
        if (1 > length || length >= 41) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (('a' > charAt || charAt >= '{') && (('0' > charAt || charAt >= ':') && charAt != '_')) {
                return false;
            }
        }
        return true;
    }

    public static List e(List list) {
        List<C6906qm> list2 = b;
        if (list == null || list.isEmpty()) {
            return list2;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (C6906qm c6906qm : list2) {
            linkedHashMap.put(c6906qm.a, c6906qm);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C6906qm c6906qm2 = (C6906qm) it.next();
            C6906qm c6906qm3 = (C6906qm) linkedHashMap.get(c6906qm2.a);
            linkedHashMap.put(c6906qm2.a, (!AbstractC2396Xa2.p(c6906qm2.e) || c6906qm3 == null) ? c6906qm2 : new C6906qm(c6906qm2.a, c6906qm2.b, c6906qm2.c, c6906qm2.d, c6906qm3.e, c6906qm2.f, c6906qm2.g, c6906qm2.h, c6906qm2.i, c6906qm2.j, c6906qm2.k, c6906qm2.l));
        }
        return SK.k0(linkedHashMap.values(), AbstractC6467p03.a(C2085Ub.n0, C2085Ub.o0));
    }

    public static ArrayList f(String str) {
        Object rk1;
        JSONArray optJSONArray;
        String str2;
        String str3;
        String str4;
        JSONArray jSONArray;
        int i;
        int i2;
        String str5;
        String str6;
        ArrayList arrayList;
        String str7;
        boolean z;
        String str8;
        String str9;
        JSONArray jSONArray2;
        int i3;
        ArrayList arrayList2;
        String str10;
        String str11;
        try {
            rk1 = new JSONObject(str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        if (jSONObject == null || (optJSONArray = jSONObject.optJSONArray("characters")) == null) {
            return null;
        }
        ArrayList arrayList3 = new ArrayList(optJSONArray.length());
        int length = optJSONArray.length();
        boolean z2 = false;
        int i4 = 0;
        while (true) {
            str2 = "order";
            str3 = "promax";
            str4 = "key";
            if (i4 >= length) {
                break;
            }
            JSONObject optJSONObject = optJSONArray.optJSONObject(i4);
            if (optJSONObject != null) {
                String optString = optJSONObject.optString("key");
                String str12 = AbstractC2396Xa2.p(optString) ^ true ? optString : null;
                if (str12 != null) {
                    String optString2 = optJSONObject.optString("persona");
                    String str13 = AbstractC2396Xa2.p(optString2) ^ true ? optString2 : null;
                    if (str13 != null) {
                        String optString3 = optJSONObject.optString("label");
                        String str14 = AbstractC2396Xa2.p(optString3) ? str12 : optString3;
                        String optString4 = optJSONObject.optString("description");
                        String optString5 = optJSONObject.optString("appearance");
                        String optString6 = optJSONObject.optString("minTier");
                        arrayList3.add(new C6906qm(str12, str13, str14, optString4, optString5, AbstractC2396Xa2.p(optString6) ? "promax" : optString6, optJSONObject.optBoolean("adult", false), optJSONObject.optBoolean("wallpaperOnly", false), optJSONObject.optInt("sizeMb", 20), optJSONObject.optInt("order", 100), 768));
                    }
                }
            }
            i4++;
        }
        JSONArray optJSONArray2 = jSONObject.optJSONArray("scenes");
        if (optJSONArray2 != null) {
            int length2 = optJSONArray2.length();
            int i5 = 0;
            while (i5 < length2) {
                JSONObject optJSONObject2 = optJSONArray2.optJSONObject(i5);
                if (optJSONObject2 != null) {
                    String optString7 = optJSONObject2.optString(str4);
                    if (d(optString7)) {
                        if (!arrayList3.isEmpty()) {
                            Iterator it = arrayList3.iterator();
                            while (it.hasNext()) {
                                if (TX2.b(((C6906qm) it.next()).a, optString7)) {
                                    jSONArray = optJSONArray2;
                                    i = length2;
                                    i2 = i5;
                                    arrayList = arrayList3;
                                    str7 = str2;
                                    str5 = str3;
                                    str6 = str4;
                                    break;
                                }
                            }
                        }
                        ArrayList arrayList4 = new ArrayList();
                        JSONArray optJSONArray3 = optJSONObject2.optJSONArray("variants");
                        jSONArray = optJSONArray2;
                        if (optJSONArray3 != null) {
                            int length3 = optJSONArray3.length();
                            i = length2;
                            int i6 = 0;
                            while (i6 < length3) {
                                int i7 = length3;
                                JSONObject optJSONObject3 = optJSONArray3.optJSONObject(i6);
                                if (optJSONObject3 != null) {
                                    str8 = str3;
                                    String optString8 = optJSONObject3.optString(str4);
                                    str9 = str4;
                                    jSONArray2 = optJSONArray3;
                                    int optInt = optJSONObject3.optInt("w", 0);
                                    int optInt2 = optJSONObject3.optInt("h", 0);
                                    int optInt3 = optJSONObject3.optInt("fps", 0);
                                    if (d(optString8) && optInt > 0 && optInt2 > 0 && optInt3 > 0) {
                                        if (!arrayList4.isEmpty()) {
                                            Iterator it2 = arrayList4.iterator();
                                            while (it2.hasNext()) {
                                                if (TX2.b(((C4059fO1) it2.next()).a, optString8)) {
                                                }
                                            }
                                        }
                                        i3 = i5;
                                        arrayList2 = arrayList3;
                                        str10 = optString7;
                                        str11 = str2;
                                        arrayList4.add(new C4059fO1(optInt, optInt2, optInt3, BU2.f(optJSONObject3.optLong("bytes", 0L), 0L), optString8, AbstractC8195vw.k("sha256", optJSONObject3).toLowerCase(Locale.ROOT)));
                                    }
                                    i3 = i5;
                                    arrayList2 = arrayList3;
                                    str10 = optString7;
                                    str11 = str2;
                                    break;
                                }
                                i3 = i5;
                                arrayList2 = arrayList3;
                                str10 = optString7;
                                str11 = str2;
                                str8 = str3;
                                str9 = str4;
                                jSONArray2 = optJSONArray3;
                                i6++;
                                length3 = i7;
                                optJSONArray3 = jSONArray2;
                                optString7 = str10;
                                str3 = str8;
                                str4 = str9;
                                arrayList3 = arrayList2;
                                i5 = i3;
                                str2 = str11;
                            }
                        } else {
                            i = length2;
                        }
                        i2 = i5;
                        ArrayList arrayList5 = arrayList3;
                        String str15 = optString7;
                        String str16 = str2;
                        str5 = str3;
                        str6 = str4;
                        if (arrayList4.isEmpty()) {
                            arrayList = arrayList5;
                            str7 = str16;
                            z = false;
                            z2 = z;
                            str2 = str7;
                            i5 = i2 + 1;
                            optJSONArray2 = jSONArray;
                            str3 = str5;
                            str4 = str6;
                            arrayList3 = arrayList;
                            length2 = i;
                        } else {
                            String optString9 = optJSONObject2.optString("label");
                            String str17 = AbstractC2396Xa2.p(optString9) ? str15 : optString9;
                            String optString10 = optJSONObject2.optString("description");
                            String optString11 = optJSONObject2.optString("appearance");
                            String optString12 = optJSONObject2.optString("minTier");
                            String str18 = AbstractC2396Xa2.p(optString12) ? str5 : optString12;
                            z = false;
                            str7 = str16;
                            arrayList = arrayList5;
                            arrayList.add(new C6906qm(str15, "scene", str17, optString10, optString11, str18, false, true, true, arrayList4, optJSONObject2.optInt("sizeMb", 0), optJSONObject2.optInt(str7, 0)));
                            z2 = z;
                            str2 = str7;
                            i5 = i2 + 1;
                            optJSONArray2 = jSONArray;
                            str3 = str5;
                            str4 = str6;
                            arrayList3 = arrayList;
                            length2 = i;
                        }
                    }
                }
                jSONArray = optJSONArray2;
                i = length2;
                i2 = i5;
                arrayList = arrayList3;
                z = z2;
                str7 = str2;
                str5 = str3;
                str6 = str4;
                z2 = z;
                str2 = str7;
                i5 = i2 + 1;
                optJSONArray2 = jSONArray;
                str3 = str5;
                str4 = str6;
                arrayList3 = arrayList;
                length2 = i;
            }
        }
        return arrayList3;
    }
}
