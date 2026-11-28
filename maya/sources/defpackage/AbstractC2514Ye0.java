package defpackage;

import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Ye0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2514Ye0 {
    public static final List a = TK.m("google/", "deepseek/", "qwen/", "meta-llama/", "mistralai/", "openai/", "anthropic/", "x-ai/", "nvidia/", "z-ai/", "moonshotai/", "minimax/");
    public static final List b = TK.m("-code", "coder", "codestral", "devstral");

    public static Long a(String str, String str2) {
        if (str.length() == 0 || str2.length() == 0) {
            return null;
        }
        try {
            return Long.valueOf(LocalDate.parse(AbstractC1564Pa2.p0(10, str)).toEpochDay() - LocalDate.parse(AbstractC1564Pa2.p0(10, str2)).toEpochDay());
        } catch (Exception unused) {
            return null;
        }
    }

    public static Double b(String str, JSONObject jSONObject) {
        Object opt;
        String obj;
        String obj2;
        if (jSONObject == null || jSONObject.isNull(str) || (opt = jSONObject.opt(str)) == null || (obj = opt.toString()) == null || (obj2 = AbstractC1564Pa2.s0(obj).toString()) == null) {
            return null;
        }
        return AbstractC2188Va2.j(obj2);
    }

    public static boolean c(String str) {
        return AbstractC1564Pa2.x(str, "openrouter.ai", true);
    }

    public static Set d(JSONArray jSONArray) {
        if (jSONArray == null) {
            return M30.N;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String lowerCase = AbstractC1564Pa2.s0(jSONArray.optString(i)).toString().toLowerCase(Locale.ROOT);
            if (lowerCase.length() <= 0) {
                lowerCase = null;
            }
            if (lowerCase != null) {
                linkedHashSet.add(lowerCase);
            }
        }
        return linkedHashSet;
    }
}
