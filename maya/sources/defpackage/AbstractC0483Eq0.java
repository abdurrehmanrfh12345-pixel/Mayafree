package defpackage;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Eq0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0483Eq0 {
    public static final C6534pH1 a = new C6534pH1("^[0-9a-f]{32}$");

    public static InterfaceC3418cq0 a(JSONObject jSONObject) {
        C2454Xp0 c2454Xp0 = C2454Xp0.a;
        if (jSONObject == null) {
            return c2454Xp0;
        }
        if (jSONObject.optBoolean("denied", false)) {
            return C2246Vp0.a;
        }
        if (jSONObject.optBoolean("offline", false)) {
            return C2558Yp0.a;
        }
        String lowerCase = AbstractC8195vw.k("key", jSONObject).toLowerCase(Locale.ROOT);
        if (jSONObject.optBoolean("ok", false)) {
            return a.e(lowerCase) ? new C2662Zp0(lowerCase) : c2454Xp0;
        }
        String optString = jSONObject.optString("error");
        if (optString == null) {
            return c2454Xp0;
        }
        int hashCode = optString.hashCode();
        return hashCode != -1097452790 ? hashCode != 3645304 ? (hashCode == 113405357 && optString.equals("wrong")) ? C3168bq0.a : c2454Xp0 : !optString.equals("weak") ? c2454Xp0 : new C2917aq0(jSONObject.optString("why")) : !optString.equals("locked") ? c2454Xp0 : new C2350Wp0(jSONObject.optInt("retry_after", 0));
    }

    public static Map b(JSONObject jSONObject) {
        JSONArray optJSONArray = jSONObject.optJSONArray("channels");
        if (optJSONArray == null) {
            return I30.N;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int length = optJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                int optInt = optJSONObject.optInt("ch", -1);
                String lowerCase = AbstractC8195vw.k("state", optJSONObject).toLowerCase(Locale.ROOT);
                if (optInt >= 1 && (lowerCase.equals("on") || lowerCase.equals("off"))) {
                    linkedHashMap.put(Integer.valueOf(optInt), lowerCase);
                }
            }
        }
        return linkedHashMap;
    }

    public static InterfaceC4421gq0 c(Integer num, String str, String str2) {
        C3919eq0 c3919eq0 = C3919eq0.a;
        if (num.intValue() != 200) {
            return c3919eq0;
        }
        try {
            if (str == null) {
                str = "";
            }
            JSONObject jSONObject = new JSONObject(str);
            return (jSONObject.optBoolean("ok", false) && jSONObject.has("genuine") && AbstractC2396Xa2.o(jSONObject.optString("id"), str2)) ? jSONObject.optBoolean("genuine", false) ? C4170fq0.a : C3668dq0.a : c3919eq0;
        } catch (Exception unused) {
        }
        return c3919eq0;
    }
}
