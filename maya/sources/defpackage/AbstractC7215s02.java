package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: s02, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7215s02 {
    public static volatile String a = "";
    public static volatile Map b = I30.N;

    public static boolean a(String str) {
        try {
            if (str.length() == 0) {
                return false;
            }
            JSONObject jSONObject = new JSONObject(str);
            JSONObject optJSONObject = jSONObject.optJSONObject("index");
            String jSONObject2 = optJSONObject != null ? optJSONObject.toString() : null;
            if (jSONObject2 == null) {
                jSONObject2 = "";
            }
            JSONObject optJSONObject2 = jSONObject.optJSONObject("bodies");
            if (jSONObject2.length() != 0 && optJSONObject2 != null && optJSONObject2.length() != 0) {
                HashMap hashMap = new HashMap(optJSONObject2.length());
                Iterator<String> keys = optJSONObject2.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    hashMap.put(next, optJSONObject2.optString(next, ""));
                }
                a = jSONObject2;
                b = hashMap;
                return true;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
