package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class VT2 {
    public static C1854Rv0 a;

    public static boolean b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            HashMap hashMap = new HashMap(jSONObject.length());
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                hashMap.put(next, jSONObject.optString(next, ""));
            }
            return GD1.b(hashMap);
        } catch (Exception unused) {
            return false;
        }
    }

    public abstract void a();

    public abstract void c(boolean z);

    public abstract void d(boolean z);

    public abstract void e();
}
