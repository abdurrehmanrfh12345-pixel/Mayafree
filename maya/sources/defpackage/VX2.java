package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class VX2 {
    public static C1854Rv0 a;

    public static C8208vz0 a(String str) {
        Object rk1;
        JSONArray optJSONArray;
        long j;
        JSONArray jSONArray;
        try {
            rk1 = new JSONObject(str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        if (jSONObject == null || (optJSONArray = jSONObject.optJSONArray("entries")) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int length = optJSONArray.length();
        int i = 0;
        boolean z = false;
        while (i < length) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i);
            if (optJSONObject == null) {
                jSONArray = optJSONArray;
                z = true;
            } else {
                long optLong = optJSONObject.optLong("id", 0L);
                if (optLong <= 0 || !hashSet.add(Long.valueOf(optLong))) {
                    Long l = (Long) SK.U(hashSet);
                    long longValue = l != null ? l.longValue() : 0L;
                    do {
                        longValue++;
                    } while (!hashSet.add(Long.valueOf(longValue)));
                    z = true;
                    j = longValue;
                } else {
                    j = optLong;
                }
                jSONArray = optJSONArray;
                arrayList.add(new C7958uz0(j, optJSONObject.optLong("at"), optJSONObject.optString("where"), optJSONObject.optString("who"), optJSONObject.optString("outcome"), optJSONObject.optString("photo")));
            }
            i++;
            optJSONArray = jSONArray;
        }
        return new C8208vz0(arrayList, z);
    }

    public static String b(List list) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("version", 1);
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C7958uz0 c7958uz0 = (C7958uz0) it.next();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", c7958uz0.a);
            jSONObject2.put("at", c7958uz0.b);
            jSONObject2.put("where", c7958uz0.c);
            jSONObject2.put("who", c7958uz0.d);
            jSONObject2.put("outcome", c7958uz0.e);
            jSONObject2.put("photo", c7958uz0.f);
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("entries", jSONArray);
        return jSONObject.toString();
    }

    public static final void c(String str) {
        throw new IllegalArgumentException(str);
    }
}
