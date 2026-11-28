package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Yl1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2543Yl1 {
    public static final List a = TK.m("transcript:", "transcription:", "the speaker says:", "the speaker said:");
    public static final Set b = AbstractC7835uU1.h("", "silence", "no speech", "no clear speech", "no speech detected", "empty", "inaudible", "noise", "music", "blank", "none", "n/a", "no audio");

    public static String a(JSONObject jSONObject) {
        String str;
        JSONObject optJSONObject;
        JSONArray optJSONArray = jSONObject.optJSONArray("choices");
        JSONObject optJSONObject2 = (optJSONArray == null || (optJSONObject = optJSONArray.optJSONObject(0)) == null) ? null : optJSONObject.optJSONObject("message");
        if (optJSONObject2 == null) {
            return "";
        }
        Object opt = optJSONObject2.opt("content");
        if (opt instanceof String) {
            str = (String) opt;
        } else if (opt instanceof JSONArray) {
            StringBuilder sb = new StringBuilder();
            JSONArray jSONArray = (JSONArray) opt;
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject3 = jSONArray.optJSONObject(i);
                String optString = optJSONObject3 != null ? optJSONObject3.optString("text") : null;
                if (optString == null) {
                    optString = "";
                }
                sb.append(optString);
            }
            str = sb.toString();
        } else {
            str = "";
        }
        String obj = AbstractC1564Pa2.s0(str).toString();
        Iterator it = a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            if (AbstractC2396Xa2.u(obj, str2, true)) {
                obj = AbstractC1564Pa2.s0(obj.substring(str2.length())).toString();
                break;
            }
        }
        if (obj.length() >= 2 && AbstractC1564Pa2.y("\"'“”‘’", AbstractC1564Pa2.E(obj)) && AbstractC1564Pa2.y("\"'“”‘’", AbstractC1564Pa2.N(obj))) {
            obj = AbstractC1564Pa2.s0(obj.substring(1, obj.length() - 1)).toString();
        }
        return b.contains(AbstractC1564Pa2.t0(obj, '[', ']', '(', ')', '<', '>', '*', '.', ' ').toLowerCase(Locale.ROOT)) ? "" : obj;
    }

    public static final void b(ByteArrayOutputStream byteArrayOutputStream, int i) {
        byteArrayOutputStream.write(i & 255);
        byteArrayOutputStream.write((i >> 8) & 255);
        byteArrayOutputStream.write((i >> 16) & 255);
        byteArrayOutputStream.write((i >> 24) & 255);
    }

    public static final void c(ByteArrayOutputStream byteArrayOutputStream, int i) {
        byteArrayOutputStream.write(i & 255);
        byteArrayOutputStream.write(0);
    }
}
