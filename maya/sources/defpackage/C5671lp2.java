package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: lp2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5671lp2 {
    public static final C1310Mp0 g = new C1310Mp0(17);
    public static volatile C5671lp2 h;
    public final File a;
    public final Object b = new Object();
    public boolean c;
    public volatile boolean d;
    public final M92 e;
    public final ME1 f;

    public C5671lp2(Context context) {
        this.a = new File(context.getFilesDir(), "trends.json");
        M92 b = AbstractC8066vP2.b(H30.N);
        this.e = b;
        this.f = new ME1(b);
    }

    public static final void a(C5671lp2 c5671lp2) {
        if (c5671lp2.c) {
            return;
        }
        c5671lp2.c = true;
        try {
            C1074Ki c = T03.c(c5671lp2.a, new C3071bS(1, 10));
            c5671lp2.d = T03.d(c);
            String str = c.a;
            if (str == null) {
                return;
            }
            JSONArray jSONArray = new JSONArray(str);
            int i = 0;
            C9204zy0 v = BU2.v(0, jSONArray.length());
            ArrayList arrayList = new ArrayList();
            C8954yy0 it = v.iterator();
            while (it.P) {
                JSONObject optJSONObject = jSONArray.optJSONObject(it.a());
                if (optJSONObject != null) {
                    arrayList.add(optJSONObject);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (true) {
                C4168fp2 c4168fp2 = null;
                if (!it2.hasNext()) {
                    break;
                }
                JSONObject jSONObject = (JSONObject) it2.next();
                String optString = jSONObject.optString("topic");
                if (!AbstractC2396Xa2.p(optString)) {
                    c4168fp2 = new C4168fp2(jSONObject.optLong("id"), jSONObject.optLong("businessId"), optString, jSONObject.optString("why"), jSONObject.optString("hook"), jSONObject.optString("format"), jSONObject.optString("source"), jSONObject.optLong("fetchedAt"));
                }
                if (c4168fp2 != null) {
                    arrayList2.add(c4168fp2);
                }
            }
            ArrayList arrayList3 = new ArrayList(UK.t(arrayList2, 10));
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                arrayList3.add(Long.valueOf(((C4168fp2) it3.next()).a));
            }
            List c2 = NU2.c(arrayList3);
            if (c2 == arrayList3) {
                M92 m92 = c5671lp2.e;
                m92.getClass();
                m92.j(null, arrayList2);
                return;
            }
            ArrayList arrayList4 = new ArrayList(UK.t(arrayList2, 10));
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                Object next = it4.next();
                int i2 = i + 1;
                if (i < 0) {
                    TK.s();
                    throw null;
                }
                arrayList4.add(C4168fp2.a((C4168fp2) next, ((Number) c2.get(i)).longValue(), 0L, 0L, 254));
                i = i2;
            }
            c5671lp2.b(arrayList4);
        } catch (Exception unused) {
        }
    }

    public final void b(List list) {
        M92 m92 = this.e;
        m92.getClass();
        m92.j(null, list);
        boolean z = this.d;
        boolean isEmpty = list.isEmpty();
        if (z && isEmpty) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C4168fp2 c4168fp2 = (C4168fp2) it.next();
                jSONArray.put(new JSONObject().put("id", c4168fp2.a).put("businessId", c4168fp2.b).put("topic", c4168fp2.c).put("why", c4168fp2.d).put("hook", c4168fp2.e).put("format", c4168fp2.f).put("source", c4168fp2.g).put("fetchedAt", c4168fp2.h));
            }
            AbstractC4084fU2.j(this.a, jSONArray.toString());
        } catch (Exception unused) {
        }
    }
}
