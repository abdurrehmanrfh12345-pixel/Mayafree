package defpackage;

import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class GK1 {
    public final File a;
    public final int b;
    public final InterfaceC0439Ef0 c;
    public final Object d;
    public boolean e;
    public boolean f;
    public final LinkedHashMap g;
    public final LinkedHashMap h;

    public GK1(File file) {
        FK1 fk1 = FK1.V;
        this.a = file;
        this.b = 400;
        this.c = fk1;
        this.d = new Object();
        this.g = new LinkedHashMap(64, 0.75f, true);
        this.h = new LinkedHashMap(16, 0.75f, true);
    }

    public static LinkedHashMap c(String str) {
        if (AbstractC2396Xa2.p(str)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("words");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    String optString = optJSONObject.optString("k");
                    String optString2 = optJSONObject.optString("d");
                    if (optString.length() > 0 && optString2.length() > 0) {
                        linkedHashMap.put(optString, optString2);
                    }
                }
            }
            return linkedHashMap;
        } catch (Exception unused) {
            return null;
        }
    }

    public final String a(String str) {
        String str2;
        synchronized (this.d) {
            b();
            str2 = (String) this.g.get(str);
            if (str2 == null) {
                str2 = (String) this.h.get(str);
            }
        }
        return str2;
    }

    public final void b() {
        if (this.e) {
            return;
        }
        this.e = true;
        C1074Ki c = T03.c(this.a, new C6428or1(this, 13));
        this.f = T03.d(c);
        String str = c.a;
        if (str == null) {
            str = "";
        }
        LinkedHashMap c2 = c(str);
        if (c2 != null) {
            this.g.putAll(c2);
        }
    }

    public final void d(String str, String str2) {
        if (str.length() == 0 || str2.length() == 0) {
            return;
        }
        synchronized (this.d) {
            b();
            if (str.length() > 80) {
                this.h.put(str, str2);
                while (this.h.size() > 16) {
                    LinkedHashMap linkedHashMap = this.h;
                    linkedHashMap.remove(SK.J(linkedHashMap.keySet()));
                }
                return;
            }
            if (TX2.b(this.g.get(str), str2)) {
                return;
            }
            this.g.put(str, str2);
            while (this.g.size() > this.b) {
                LinkedHashMap linkedHashMap2 = this.g;
                linkedHashMap2.remove(SK.J(linkedHashMap2.keySet()));
            }
            e();
        }
    }

    public final void e() {
        boolean z = this.f;
        LinkedHashMap linkedHashMap = this.g;
        boolean isEmpty = linkedHashMap.isEmpty();
        if (z && isEmpty) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            jSONArray.put(new JSONObject().put("k", str).put("d", (String) entry.getValue()));
        }
        if (AbstractC4084fU2.j(this.a, new JSONObject().put("v", 1).put("at", ((Number) this.c.a()).longValue()).put("words", jSONArray).toString())) {
            this.f = false;
        }
    }
}
