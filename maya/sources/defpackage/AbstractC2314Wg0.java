package defpackage;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Wg0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2314Wg0 {
    public static final LinkedHashMap a = CP0.d(new C1727Qp1("gemini-2.5-flash", "2026-12-01"), new C1727Qp1("gemini-2.5-pro", "2026-12-01"), new C1727Qp1("gemini-3.1-flash-lite", "2027-05-07"), new C1727Qp1("gemini-3.1-flash-lite-preview", "2000-01-01"), new C1727Qp1("gemini-3-pro-preview", "2000-01-01"), new C1727Qp1("gemini-2.0-*", "2000-01-01"));
    public static final C6534pH1 b = new C6534pH1("^[a-z0-9][a-z0-9.\\-]*[a-z0-9]$");
    public static final C6534pH1 c = new C6534pH1("^[a-z0-9][a-z0-9.\\-]*$");

    public static LocalDate a(String str) {
        Object rk1;
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (obj.length() < 10) {
            return null;
        }
        try {
            rk1 = LocalDate.parse(obj.substring(0, 10));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return (LocalDate) (rk1 instanceof RK1 ? null : rk1);
    }

    public static boolean b(String str, LinkedHashMap linkedHashMap, LocalDate localDate) {
        LocalDate a2;
        String str2 = (String) linkedHashMap.get(str);
        if (str2 != null) {
            a2 = a(str2);
        } else {
            String str3 = null;
            for (String str4 : linkedHashMap.keySet()) {
                if (AbstractC2396Xa2.m(str4, "*", false)) {
                    String B = AbstractC1564Pa2.B(1, str4);
                    if (AbstractC2396Xa2.u(str, B, false) && (str3 == null || B.length() > str3.length() - 1)) {
                        str3 = str4;
                    }
                }
            }
            a2 = str3 != null ? a((String) CP0.c(str3, linkedHashMap)) : null;
        }
        if (a2 != null) {
            return !localDate.isBefore(a2);
        }
        return false;
    }

    public static String c(String str) {
        String lowerCase = AbstractC1564Pa2.X("models/", AbstractC1564Pa2.s0(str).toString()).toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        if (3 > length || length >= 81 || !b.e(lowerCase)) {
            return null;
        }
        return lowerCase;
    }

    public static C2210Vg0 d(JSONObject jSONObject) {
        LocalDate a2;
        if (jSONObject == null) {
            return new C2210Vg0();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONObject optJSONObject = jSONObject.optJSONObject("retired");
        if (optJSONObject != null) {
            Iterator<String> keys = optJSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                String lowerCase = AbstractC1564Pa2.X("models/", AbstractC1564Pa2.s0(next).toString()).toLowerCase(Locale.ROOT);
                if (AbstractC2396Xa2.m(lowerCase, "*", false)) {
                    String B = AbstractC1564Pa2.B(1, lowerCase);
                    int length = B.length();
                    if (3 > length || length >= 81 || !c.e(B)) {
                        lowerCase = null;
                    }
                } else {
                    lowerCase = c(lowerCase);
                }
                if (lowerCase != null && (a2 = a(optJSONObject.optString(next))) != null) {
                    linkedHashMap.put(lowerCase, a2.toString());
                }
            }
        }
        return new C2210Vg0(e(jSONObject.optJSONArray("chain")), e(jSONObject.optJSONArray("quick")), linkedHashMap);
    }

    public static final List e(JSONArray jSONArray) {
        if (jSONArray == null) {
            return H30.N;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String c2 = c(jSONArray.optString(i));
            if (c2 != null) {
                linkedHashSet.add(c2);
            }
            if (linkedHashSet.size() >= 24) {
                break;
            }
        }
        return SK.q0(linkedHashSet);
    }

    public static List f(List list, List list2, List list3) {
        if (list3.isEmpty()) {
            return null;
        }
        if (list.equals(list2)) {
            return list3;
        }
        if (list.size() != list2.size() + 1 || !TX2.b(list.subList(1, list.size()), list2)) {
            return null;
        }
        String str = (String) list.get(0);
        String c2 = c(str);
        List singletonList = Collections.singletonList(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list3) {
            if (!TX2.b((String) obj, c2)) {
                arrayList.add(obj);
            }
        }
        return SK.d0(arrayList, singletonList);
    }
}
