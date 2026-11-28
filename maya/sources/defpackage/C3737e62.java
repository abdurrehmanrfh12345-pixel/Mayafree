package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: e62, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3737e62 {
    public static final C2566Yr0 b = new Object();
    public static volatile C3737e62 c;
    public final SharedPreferences a;

    public C3737e62(Context context) {
        this.a = context.getApplicationContext().getSharedPreferences("maya_social", 0);
    }

    public final C3988f62 a() {
        SharedPreferences sharedPreferences = this.a;
        return new C3988f62(sharedPreferences.getInt("daily_hour", 8), sharedPreferences.getInt("daily_min", 0));
    }

    public final List b() {
        try {
            String string = this.a.getString("queue_json", "[]");
            if (string == null) {
                string = "";
            }
            JSONArray jSONArray = new JSONArray(string);
            C9204zy0 v = BU2.v(0, jSONArray.length());
            ArrayList arrayList = new ArrayList(UK.t(v, 10));
            Iterator it = v.iterator();
            while (it.hasNext()) {
                JSONObject jSONObject = jSONArray.getJSONObject(((AbstractC7704ty0) it).a());
                arrayList.add(new C3487d62(jSONObject.optLong("id"), jSONObject.optLong("dueAt"), jSONObject.optString("platform"), jSONObject.optString("destination"), jSONObject.optString("imageUri"), jSONObject.optString("prompt"), jSONObject.optString("caption")));
            }
            return SK.k0(arrayList, new Z52(1));
        } catch (Exception unused) {
            return H30.N;
        }
    }

    public final void c(long j) {
        List b2 = b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : b2) {
            if (((C3487d62) obj).a != j) {
                arrayList.add(obj);
            }
        }
        d(arrayList);
    }

    public final void d(List list) {
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C3487d62 c3487d62 = (C3487d62) it.next();
            c3487d62.getClass();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", c3487d62.a);
            jSONObject.put("dueAt", c3487d62.b);
            jSONObject.put("platform", c3487d62.c);
            jSONObject.put("destination", c3487d62.d);
            jSONObject.put("imageUri", c3487d62.e);
            jSONObject.put("prompt", c3487d62.f);
            jSONObject.put("caption", c3487d62.g);
            jSONArray.put(jSONObject);
        }
        this.a.edit().putString("queue_json", jSONArray.toString()).apply();
    }
}
