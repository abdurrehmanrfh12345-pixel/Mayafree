package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: uR0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7822uR0 {
    public static final C2366Wt0 i = new C2366Wt0(3);
    public static volatile C7822uR0 j;
    public final File a;
    public final AS b;
    public volatile boolean c;
    public final M92 d;
    public final ME1 e;
    public final M92 f;
    public final ME1 g;
    public volatile boolean h;

    public C7822uR0(Context context) {
        this.a = new File(context.getFilesDir(), "marketing_jobs.json");
        AS a = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
        this.b = a;
        KX2.d(a, null, 0, new C7072rR0(this, null), 3);
        M92 b = AbstractC8066vP2.b(null);
        this.d = b;
        this.e = new ME1(b);
        M92 b2 = AbstractC8066vP2.b(H30.N);
        this.f = b2;
        this.g = new ME1(b2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [H30] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList] */
    public static final void a(C7822uR0 c7822uR0) {
        String str;
        ?? r4;
        C8322wR0 f;
        synchronized (c7822uR0) {
            try {
                if (c7822uR0.h) {
                    return;
                }
                c7822uR0.h = true;
                try {
                    C1074Ki c = T03.c(c7822uR0.a, new C3071bS(1, 6));
                    c7822uR0.c = T03.d(c);
                    str = c.a;
                } catch (Exception unused) {
                }
                if (str == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(str);
                JSONArray optJSONArray = jSONObject.optJSONArray("recent");
                if (optJSONArray != null) {
                    C9204zy0 v = BU2.v(0, optJSONArray.length());
                    r4 = new ArrayList();
                    C8954yy0 it = v.iterator();
                    while (it.P) {
                        JSONObject optJSONObject = optJSONArray.optJSONObject(it.a());
                        C8322wR0 f2 = optJSONObject != null ? f(optJSONObject) : null;
                        if (f2 != null) {
                            r4.add(f2);
                        }
                    }
                } else {
                    r4 = H30.N;
                }
                JSONObject optJSONObject2 = jSONObject.optJSONObject("current");
                C8322wR0 a = (optJSONObject2 == null || (f = f(optJSONObject2)) == null) ? null : C8322wR0.a(f, "failed", null, "App band ho gaya tha - ye kaam poora nahi hua.", null, 215);
                M92 m92 = c7822uR0.f;
                ArrayList d0 = SK.d0(r4, SK.d0(TK.n(a), (Collection) m92.getValue()));
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                Iterator it2 = d0.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (hashSet.add(((C8322wR0) next).a)) {
                        arrayList.add(next);
                    }
                }
                List l0 = SK.l0(arrayList, 10);
                m92.getClass();
                m92.j(null, l0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final JSONObject b(C7822uR0 c7822uR0, C8322wR0 c8322wR0) {
        c7822uR0.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", c8322wR0.a);
        jSONObject.put("kind", c8322wR0.b);
        jSONObject.put("title", c8322wR0.c);
        jSONObject.put("status", c8322wR0.d);
        jSONObject.put("progress", new JSONArray((Collection) c8322wR0.e));
        jSONObject.put("report", c8322wR0.f);
        jSONObject.put("startedAt", c8322wR0.g);
        Long l = c8322wR0.h;
        if (l != null) {
            jSONObject.put("endedAt", l.longValue());
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.ArrayList] */
    public static C8322wR0 f(JSONObject jSONObject) {
        ?? r8;
        try {
            String string = jSONObject.getString("id");
            String optString = jSONObject.optString("kind");
            String optString2 = jSONObject.optString("title");
            String optString3 = jSONObject.optString("status", "failed");
            JSONArray optJSONArray = jSONObject.optJSONArray("progress");
            if (optJSONArray != null) {
                C9204zy0 v = BU2.v(0, optJSONArray.length());
                r8 = new ArrayList(UK.t(v, 10));
                Iterator it = v.iterator();
                while (((C8954yy0) it).P) {
                    r8.add(optJSONArray.optString(((AbstractC7704ty0) it).a()));
                }
            } else {
                r8 = H30.N;
            }
            return new C8322wR0(string, optString, optString2, optString3, r8, jSONObject.optString("report"), jSONObject.optLong("startedAt"), jSONObject.has("endedAt") ? Long.valueOf(jSONObject.optLong("endedAt")) : null);
        } catch (Exception unused) {
            return null;
        }
    }

    public final synchronized void c(String str, String str2) {
        C8322wR0 c8322wR0 = (C8322wR0) this.d.getValue();
        if (c8322wR0 == null) {
            return;
        }
        if (TX2.b(c8322wR0.a, str)) {
            M92 m92 = this.d;
            C8322wR0 a = C8322wR0.a(c8322wR0, null, SK.m0(12, SK.e0(str2, c8322wR0.e)), null, null, 239);
            m92.getClass();
            m92.j(null, a);
            KX2.d(this.b, null, 0, new C7572tR0(this, null), 3);
        }
    }

    public final synchronized void d(String str, String str2, String str3) {
        C8322wR0 c8322wR0 = (C8322wR0) this.d.getValue();
        if (c8322wR0 == null) {
            return;
        }
        if (TX2.b(c8322wR0.a, str)) {
            C8322wR0 a = C8322wR0.a(c8322wR0, str2, null, AbstractC1564Pa2.p0(6000, str3), Long.valueOf(System.currentTimeMillis()), 87);
            this.d.i(null);
            M92 m92 = this.f;
            List l0 = SK.l0(SK.d0((Iterable) this.f.getValue(), Collections.singletonList(a)), 10);
            m92.getClass();
            m92.j(null, l0);
            KX2.d(this.b, null, 0, new C7572tR0(this, null), 3);
        }
    }

    public final String e() {
        C8322wR0 c8322wR0 = (C8322wR0) this.d.getValue();
        if (c8322wR0 != null) {
            StringBuilder sb = new StringBuilder();
            AbstractC1815Rl1.k("Marketing ka kaam chal raha hai: \"", c8322wR0.c, "\".\n", sb);
            for (String str : c8322wR0.e) {
                sb.append("• ");
                sb.append(str);
                sb.append('\n');
            }
            return AbstractC4244g8.l(sb);
        }
        C8322wR0 c8322wR02 = (C8322wR0) SK.M((List) this.f.getValue());
        if (c8322wR02 == null) {
            return this.h ? "Abhi koi marketing ka kaam nahi chal raha." : "Abhi koi marketing ka kaam nahi chal raha (purana record abhi padha ja raha hai).";
        }
        String str2 = c8322wR02.d;
        String str3 = c8322wR02.c;
        String str4 = c8322wR02.f;
        StringBuilder o = AbstractC8195vw.o("Pichhla kaam (", str2, "): \"", str3, "\"\n");
        o.append(str4);
        return o.toString();
    }
}
