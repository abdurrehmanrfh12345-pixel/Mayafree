package defpackage;

import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: Fm2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0573Fm2 {
    public static final C0573Fm2 a = new Object();

    public static JSONObject a(String str) {
        String str2;
        Object rk1;
        JSONObject optJSONObject;
        C6909qm2 c6909qm2 = C6909qm2.a;
        String str3 = (String) C6909qm2.d.get(str);
        if (str3 == null) {
            return new JSONObject().put("name", str).put("_missing", true);
        }
        JSONObject jSONObject = new JSONObject(str3);
        String str4 = (String) C6909qm2.c.get(str);
        if (str4 != null && (str2 = (String) C6909qm2.f.get(str4)) != null) {
            try {
                rk1 = new JSONObject(str2);
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (rk1 instanceof RK1) {
                rk1 = null;
            }
            JSONObject jSONObject2 = (JSONObject) rk1;
            if (jSONObject2 != null) {
                String optString = jSONObject2.optString("describe");
                if (true ^ AbstractC2396Xa2.p(optString)) {
                    String optString2 = jSONObject.optString("description");
                    if (!AbstractC1564Pa2.x(optString2, AbstractC1564Pa2.s0(optString).toString(), false)) {
                        jSONObject.put("description", optString2.concat(optString));
                    }
                }
                JSONObject optJSONObject2 = jSONObject2.optJSONObject("properties");
                if (optJSONObject2 != null && optJSONObject2.length() > 0) {
                    JSONObject optJSONObject3 = jSONObject.optJSONObject("parameters");
                    if (optJSONObject3 == null) {
                        optJSONObject3 = new JSONObject().put("type", "OBJECT");
                        jSONObject.put("parameters", optJSONObject3);
                    }
                    JSONObject optJSONObject4 = optJSONObject3.optJSONObject("properties");
                    if (optJSONObject4 == null) {
                        optJSONObject4 = new JSONObject();
                        optJSONObject3.put("properties", optJSONObject4);
                    }
                    Iterator<String> keys = optJSONObject2.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        if (!optJSONObject4.has(next) && (optJSONObject = optJSONObject2.optJSONObject(next)) != null) {
                            optJSONObject4.put(next, optJSONObject);
                        }
                    }
                }
            }
        }
        return jSONObject;
    }

    public static JSONObject b(String str, String str2, boolean z) {
        JSONObject s = AbstractC8195vw.s("success", "message", str, z);
        if (str2 != null && !AbstractC2396Xa2.p(str2)) {
            s.put("_reason", str2);
        }
        return s;
    }

    public static /* synthetic */ JSONObject c(C0573Fm2 c0573Fm2, boolean z, String str) {
        c0573Fm2.getClass();
        return b(str, null, z);
    }
}
