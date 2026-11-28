package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: qJ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6790qJ {
    public static final C6540pJ c;
    public static final HashMap d;
    public final File a;
    public final Object b;

    static {
        H30 h30 = H30.N;
        c = new C6540pJ(h30, h30, "", "", 0, "", null, "");
        d = new HashMap();
    }

    public C6790qJ(File file) {
        Object rk1;
        Object obj;
        this.a = file;
        try {
            rk1 = file.getCanonicalPath();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        String str = (String) (rk1 instanceof RK1 ? file.getAbsolutePath() : rk1);
        HashMap hashMap = d;
        synchronized (hashMap) {
            obj = hashMap.get(str);
            if (obj == null) {
                obj = new Object();
                hashMap.put(str, obj);
            }
        }
        this.b = obj;
    }

    public final void a(String str) {
        synchronized (this.b) {
            C6540pJ d2 = d();
            h(C6540pJ.a(d2, null, null, "run shuru hua tha", str, d2.e + 1, null, null, "", 99));
        }
        b("run", AbstractC1564Pa2.p0(300, str));
    }

    public final void b(String str, String str2) {
        if (AbstractC2396Xa2.p(str2)) {
            return;
        }
        synchronized (this.b) {
            C6540pJ d2 = d();
            h(C6540pJ.a(d2, null, SK.e0(new C6290oJ(System.currentTimeMillis(), str, AbstractC1564Pa2.p0(600, str2)), d2.b), null, null, 0, null, null, null, 253));
        }
    }

    public final CI c() {
        C6540pJ d2;
        synchronized (this.b) {
            d2 = d();
        }
        return d2.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [RK1] */
    public final C6540pJ d() {
        C6540pJ rk1;
        C1074Ki g = AbstractC4084fU2.g(this.a, new C4514hC2(1, 29));
        C6540pJ c6540pJ = c;
        String str = g.a;
        if (str == null) {
            return c6540pJ;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            List l = UG.l(jSONObject.optJSONArray("notes"));
            JSONArray optJSONArray = jSONObject.optJSONArray("events");
            ArrayList arrayList = new ArrayList();
            int length = optJSONArray != null ? optJSONArray.length() : 0;
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = optJSONArray != null ? optJSONArray.optJSONObject(i) : null;
                if (optJSONObject != null) {
                    arrayList.add(new C6290oJ(optJSONObject.optLong("at"), optJSONObject.optString("kind"), optJSONObject.optString("text")));
                }
            }
            String optString = jSONObject.optString("resumeHint");
            String optString2 = jSONObject.optString("lastRequest");
            int optInt = jSONObject.optInt("runs");
            String optString3 = jSONObject.optString("pendingAsk");
            List list = CI.e;
            rk1 = new C6540pJ(l, arrayList, optString, optString2, optInt, optString3, q13.x(jSONObject.optJSONObject("plan")), jSONObject.optString("stoppedBy"));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (SK1.a(rk1) == null) {
            c6540pJ = rk1;
        }
        return c6540pJ;
    }

    public final void e(CI ci) {
        synchronized (this.b) {
            h(C6540pJ.a(d(), null, null, null, null, 0, null, ci, null, 191));
        }
    }

    public final void f(String str) {
        synchronized (this.b) {
            h(C6540pJ.a(d(), null, null, str, null, 0, null, null, null, 251));
        }
    }

    public final String g() {
        String str;
        synchronized (this.b) {
            try {
                C6540pJ d2 = d();
                if (AbstractC2396Xa2.p(d2.f)) {
                    str = "";
                } else {
                    h(C6540pJ.a(d2, null, null, null, null, 0, "", null, null, 223));
                    str = d2.f;
                }
            } finally {
            }
        }
        return str;
    }

    public final void h(C6540pJ c6540pJ) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("notes", new JSONArray((Collection) SK.m0(25, c6540pJ.a)));
        JSONArray jSONArray = new JSONArray();
        for (C6290oJ c6290oJ : SK.m0(120, c6540pJ.b)) {
            jSONArray.put(new JSONObject().put("at", c6290oJ.a).put("kind", c6290oJ.b).put("text", c6290oJ.c));
        }
        jSONObject.put("events", jSONArray);
        jSONObject.put("resumeHint", c6540pJ.c);
        jSONObject.put("lastRequest", c6540pJ.d);
        jSONObject.put("runs", c6540pJ.e);
        jSONObject.put("pendingAsk", c6540pJ.f);
        CI ci = c6540pJ.g;
        if (ci != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("forRequest", ci.a);
            jSONObject2.put("createdAt", ci.c);
            jSONObject2.put("revision", ci.d);
            JSONArray jSONArray2 = new JSONArray();
            for (C4446gw1 c4446gw1 : ci.b) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("id", c4446gw1.a);
                jSONObject3.put("what", c4446gw1.b);
                jSONObject3.put("files", new JSONArray((Collection) c4446gw1.c));
                jSONObject3.put("status", c4446gw1.d.name());
                jSONObject3.put("note", c4446gw1.e);
                jSONObject3.put("turns", c4446gw1.f);
                jSONArray2.put(jSONObject3);
            }
            jSONObject2.put("steps", jSONArray2);
            jSONObject.put("plan", jSONObject2);
        }
        jSONObject.put("stoppedBy", c6540pJ.h);
        AbstractC4084fU2.j(this.a, jSONObject.toString());
    }
}
