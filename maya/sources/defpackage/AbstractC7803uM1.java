package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: uM1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7803uM1 {
    public static final List a = TK.m("fp6", "int8", "fp8", "mxfp8", "fp16", "bf16", "fp32", "unknown");

    public static int a(JSONObject jSONObject, int i, String str) {
        if (jSONObject == null) {
            return 0;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        if ((i == 400 || i == 422) && (AbstractC1564Pa2.x(lowerCase, "provider", false) || AbstractC1564Pa2.x(lowerCase, "quantization", false))) {
            return 3;
        }
        return (jSONObject.has("quantizations") && (i == 404 || i == 503) && (AbstractC1564Pa2.x(lowerCase, "provider", false) || AbstractC1564Pa2.x(lowerCase, "endpoint", false) || AbstractC1564Pa2.x(lowerCase, "routing", false))) ? 2 : 0;
    }

    public static JSONObject b(int i, int i2, boolean z, boolean z2) {
        if (!z || i != 1 || i2 == 3) {
            return null;
        }
        JSONObject q = AbstractC8195vw.q("sort", "latency");
        if (i2 == 1 && !z2) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = a.iterator();
            while (it.hasNext()) {
                jSONArray.put((String) it.next());
            }
            q.put("quantizations", jSONArray);
        }
        return q;
    }
}
