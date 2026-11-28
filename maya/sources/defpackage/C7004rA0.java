package defpackage;

import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: rA0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7004rA0 {
    public static final C7004rA0 a = new Object();

    public static JSONObject a(String str) {
        Object rk1;
        String obj = str != null ? AbstractC1564Pa2.s0(str).toString() : null;
        if (obj == null) {
            obj = "";
        }
        if (obj.length() == 0 || obj.equals("null") || obj.equals("undefined")) {
            return null;
        }
        try {
            if (AbstractC2396Xa2.u(obj, "{", false)) {
                rk1 = new JSONObject(obj);
            } else {
                if (AbstractC2396Xa2.u(obj, "\"", false)) {
                    String obj2 = AbstractC1564Pa2.s0(new JSONArray("[" + obj + "]").getString(0)).toString();
                    if (AbstractC2396Xa2.u(obj2, "{", false)) {
                        rk1 = new JSONObject(obj2);
                    }
                }
                rk1 = null;
            }
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return (JSONObject) (rk1 instanceof RK1 ? null : rk1);
    }
}
