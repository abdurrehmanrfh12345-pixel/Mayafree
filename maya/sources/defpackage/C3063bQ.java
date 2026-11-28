package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: bQ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3063bQ {
    public static final C1779Rc1 e = new C1779Rc1(24);
    public static volatile C3063bQ f;
    public final Context a;
    public final C0021Ae2 b = new C0021Ae2(new C8461x(this, 18));
    public final M92 c;
    public final ME1 d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [RK1] */
    public C3063bQ(Context context) {
        XP rk1;
        this.a = context;
        M92 b = AbstractC8066vP2.b(I30.N);
        this.c = b;
        this.d = new ME1(b);
        List list = GP.a;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str = ((YP) it.next()).a;
            String string = c().getString("conn_" + str, null);
            if (string != null) {
                try {
                    rk1 = a(str, new JSONObject(string));
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                r3 = rk1 instanceof RK1 ? null : rk1;
            }
            if (r3 != null) {
                arrayList.add(r3);
            }
        }
        int e2 = CP0.e(UK.t(arrayList, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(e2 < 16 ? 16 : e2);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            linkedHashMap.put(((XP) next).a, next);
        }
        b.j(null, linkedHashMap);
    }

    public static XP a(String str, JSONObject jSONObject) {
        Iterator<String> keys;
        JSONObject optJSONObject = jSONObject.optJSONObject("extras");
        HashMap hashMap = new HashMap();
        if (optJSONObject != null && (keys = optJSONObject.keys()) != null) {
            while (keys.hasNext()) {
                String next = keys.next();
                hashMap.put(next, optJSONObject.optString(next));
            }
        }
        return new XP(str, jSONObject.optString("access"), jSONObject.optString("refresh"), jSONObject.optLong("expires_at", 0L), jSONObject.optString("label"), jSONObject.optString("scopes"), jSONObject.optLong("linked_at", 0L), jSONObject.optLong("last_used", 0L), hashMap);
    }

    public final XP b(String str) {
        return (XP) ((Map) this.c.getValue()).get(str);
    }

    public final SharedPreferences c() {
        return (SharedPreferences) this.b.getValue();
    }

    public final void d(SharedPreferences sharedPreferences) {
        Object rk1;
        Object rk12;
        Context context = this.a;
        try {
            rk1 = context.getSharedPreferences("maya_connectors_secure_fallback", 0);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        SharedPreferences sharedPreferences2 = (SharedPreferences) rk1;
        if (sharedPreferences2 == null) {
            return;
        }
        try {
            rk12 = sharedPreferences2.getAll();
        } catch (Throwable th2) {
            rk12 = new RK1(th2);
        }
        Map<String, ?> map = (Map) (rk12 instanceof RK1 ? null : rk12);
        if (map == null) {
            map = I30.N;
        }
        if (map.isEmpty()) {
            return;
        }
        SharedPreferences.Editor edit = sharedPreferences.edit();
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                edit.putString(key, (String) value);
            }
        }
        try {
            edit.apply();
        } catch (Throwable unused) {
        }
        try {
            sharedPreferences2.edit().clear().apply();
        } catch (Throwable unused2) {
        }
        try {
            context.deleteSharedPreferences("maya_connectors_secure_fallback");
        } catch (Throwable unused3) {
        }
    }

    public final void e(XP xp) {
        Map map;
        SharedPreferences.Editor edit = c().edit();
        StringBuilder sb = new StringBuilder("conn_");
        String str = xp.a;
        sb.append(str);
        String sb2 = sb.toString();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("access", xp.b);
        jSONObject.put("refresh", xp.c);
        jSONObject.put("expires_at", xp.d);
        jSONObject.put("label", xp.e);
        jSONObject.put("scopes", xp.f);
        jSONObject.put("linked_at", xp.g);
        jSONObject.put("last_used", xp.h);
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry entry : xp.i.entrySet()) {
            jSONObject2.put((String) entry.getKey(), (String) entry.getValue());
        }
        jSONObject.put("extras", jSONObject2);
        edit.putString(sb2, jSONObject.toString()).apply();
        M92 m92 = this.c;
        Map map2 = (Map) m92.getValue();
        if (map2.isEmpty()) {
            map = Collections.singletonMap(str, xp);
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map2);
            linkedHashMap.put(str, xp);
            map = linkedHashMap;
        }
        m92.getClass();
        m92.j(null, map);
    }

    public final void f(String str) {
        c().edit().remove("conn_" + str).apply();
        M92 m92 = this.c;
        Map i = CP0.i(str, (Map) m92.getValue());
        m92.getClass();
        m92.j(null, i);
    }
}
