package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Kk0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1083Kk0 {
    public static final C1083Kk0 a = new Object();

    public static ArrayList a(String str) {
        JSONArray jSONArray = new JSONObject(str).getJSONArray("models");
        int length = jSONArray.length();
        if (1 > length || length >= 21) {
            throw new IllegalArgumentException(AbstractC5894mj.i("manifest lists ", jSONArray.length(), " models").toString());
        }
        ArrayList arrayList = new ArrayList(jSONArray.length());
        int length2 = jSONArray.length();
        for (int i = 0; i < length2; i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            String obj = AbstractC1564Pa2.s0(jSONObject.getString("id")).toString();
            if (!Pattern.compile("[a-z0-9_]{2,32}").matcher(obj).matches()) {
                throw new IllegalArgumentException(AbstractC1815Rl1.g("bad model id '", obj, "'").toString());
            }
            String obj2 = AbstractC1564Pa2.s0(jSONObject.getString("label")).toString();
            String str2 = obj2.length() == 0 ? obj : obj2;
            String obj3 = AbstractC1564Pa2.s0(jSONObject.getString("file")).toString();
            String obj4 = AbstractC1564Pa2.s0(jSONObject.getString("cohort")).toString();
            long j = jSONObject.getLong("bytes");
            long optLong = jSONObject.optLong("cohort_bytes", 0L);
            String obj5 = AbstractC1564Pa2.s0(jSONObject.getString("sha256")).toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj5.toLowerCase(locale);
            C9148zk0 c9148zk0 = new C9148zk0(obj, str2, obj3, obj4, j, optLong, lowerCase, AbstractC1564Pa2.s0(jSONObject.optString("cohort_sha256", "")).toString().toLowerCase(locale), (float) jSONObject.getDouble("logisticA"), (float) jSONObject.getDouble("logisticB"), jSONObject.optInt("window_sec", 0), AbstractC1564Pa2.s0(jSONObject.optString("note", "")).toString());
            if (obj3.length() <= 0 || AbstractC1564Pa2.y(obj3, '/') || AbstractC1564Pa2.x(obj3, "..", false)) {
                throw new IllegalArgumentException("bad file for ".concat(obj).toString());
            }
            if (obj4.length() <= 0 || AbstractC1564Pa2.y(obj4, '/') || AbstractC1564Pa2.x(obj4, "..", false)) {
                throw new IllegalArgumentException("bad cohort for ".concat(obj).toString());
            }
            if (j <= 0) {
                throw new IllegalArgumentException("bad size for ".concat(obj).toString());
            }
            if (!Pattern.compile("[0-9a-f]{64}").matcher(lowerCase).matches()) {
                throw new IllegalArgumentException("bad sha256 for ".concat(obj).toString());
            }
            arrayList.add(c9148zk0);
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C9148zk0) it.next()).a);
        }
        if (SK.t0(arrayList2).size() == arrayList.size()) {
            return arrayList;
        }
        throw new IllegalArgumentException("duplicate model ids".toString());
    }
}
