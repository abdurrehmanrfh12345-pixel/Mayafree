package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class DC1 {
    public static volatile DC1 g;
    public static volatile DC1 i;
    public final /* synthetic */ int a;
    public final File b;
    public final Object c;
    public LinkedHashMap d;
    public final AS e;
    public static final C3180bt0 f = new C3180bt0(9);
    public static final C5435kt0 h = new C5435kt0(16);

    public DC1(Context context, int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.b = new File(context.getFilesDir(), "tool_usage.json");
                this.c = new Object();
                this.e = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
                return;
            default:
                this.b = new File(context.getFilesDir(), "procedures.json");
                this.c = new Object();
                this.e = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
                return;
        }
    }

    public static final void a(DC1 dc1) {
        List<C8763yC1> q0;
        synchronized (dc1.c) {
            q0 = SK.q0(((LinkedHashMap) dc1.c()).values());
        }
        try {
            JSONArray jSONArray = new JSONArray();
            for (C8763yC1 c8763yC1 : q0) {
                jSONArray.put(new JSONObject().put("id", c8763yC1.a).put("goal", c8763yC1.b).put("shape", c8763yC1.c).put("steps", new JSONArray((Collection) c8763yC1.d)).put("ok", c8763yC1.e).put("fail", c8763yC1.f).put("streak", c8763yC1.g).put("at", c8763yC1.h));
            }
            AbstractC1250Ma0.o(dc1.b, jSONArray.toString());
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public List b() {
        List k0;
        synchronized (this.c) {
            k0 = SK.k0(c().values(), new C8403wl1(13));
        }
        return k0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r12v8, types: [H30] */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.util.ArrayList] */
    public final Map c() {
        ?? r12;
        switch (this.a) {
            case 0:
                LinkedHashMap linkedHashMap = this.d;
                if (linkedHashMap != null) {
                    return linkedHashMap;
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                File file = this.b;
                try {
                    if (file.exists() && file.length() > 0) {
                        JSONArray jSONArray = new JSONArray(AbstractC1250Ma0.k(file));
                        int length = jSONArray.length();
                        for (int i2 = 0; i2 < length; i2++) {
                            JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                            if (optJSONObject != null) {
                                String optString = optJSONObject.optString("id");
                                if (!AbstractC2396Xa2.p(optString)) {
                                    String optString2 = optJSONObject.optString("goal");
                                    String optString3 = optJSONObject.optString("shape");
                                    JSONArray optJSONArray = optJSONObject.optJSONArray("steps");
                                    if (optJSONArray != null) {
                                        C9204zy0 v = BU2.v(0, optJSONArray.length());
                                        r12 = new ArrayList(UK.t(v, 10));
                                        C8954yy0 it = v.iterator();
                                        while (it.P) {
                                            r12.add(optJSONArray.optString(it.a()));
                                        }
                                    } else {
                                        r12 = 0;
                                    }
                                    if (r12 == 0) {
                                        r12 = H30.N;
                                    }
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj : r12) {
                                        if (!AbstractC2396Xa2.p((String) obj)) {
                                            arrayList.add(obj);
                                        }
                                    }
                                    linkedHashMap2.put(optString, new C8763yC1(optString, optString2, optString3, arrayList, optJSONObject.optInt("ok"), optJSONObject.optInt("fail"), optJSONObject.optInt("streak"), optJSONObject.optLong("at")));
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    e.getMessage();
                    linkedHashMap2.clear();
                }
                this.d = linkedHashMap2;
                return linkedHashMap2;
            default:
                LinkedHashMap linkedHashMap3 = this.d;
                if (linkedHashMap3 == null) {
                    linkedHashMap3 = new LinkedHashMap();
                    File file2 = this.b;
                    try {
                        if (file2.exists() && file2.length() > 0) {
                            JSONObject jSONObject = new JSONObject(AbstractC1250Ma0.k(file2));
                            long currentTimeMillis = System.currentTimeMillis();
                            Iterator<String> keys = jSONObject.keys();
                            while (keys.hasNext()) {
                                String next = keys.next();
                                JSONObject optJSONObject2 = jSONObject.optJSONObject(next);
                                if (optJSONObject2 != null) {
                                    int optInt = optJSONObject2.optInt("n");
                                    linkedHashMap3.put(next, new C1612Pm2(optInt, optJSONObject2.has("g") ? optJSONObject2.optInt("g") : optInt, optJSONObject2.optInt("f"), optJSONObject2.optLong("at"), next));
                                }
                            }
                            List q0 = SK.q0(linkedHashMap3.values());
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj2 : q0) {
                                if (currentTimeMillis - ((C1612Pm2) obj2).c <= 5184000000L) {
                                    arrayList2.add(obj2);
                                }
                            }
                            int e2 = CP0.e(UK.t(arrayList2, 10));
                            if (e2 < 16) {
                                e2 = 16;
                            }
                            LinkedHashMap linkedHashMap4 = new LinkedHashMap(e2);
                            Iterator it2 = arrayList2.iterator();
                            while (it2.hasNext()) {
                                Object next2 = it2.next();
                                linkedHashMap4.put(((C1612Pm2) next2).a, next2);
                            }
                            if (linkedHashMap4.size() != linkedHashMap3.size()) {
                                linkedHashMap3.keySet().retainAll(linkedHashMap4.keySet());
                            }
                        }
                    } catch (Exception e3) {
                        e3.getMessage();
                        linkedHashMap3.clear();
                    }
                    this.d = linkedHashMap3;
                }
                return linkedHashMap3;
        }
    }

    public C8763yC1 d(String str) {
        C8763yC1 a;
        synchronized (this.c) {
            Set set = AbstractC9013zC1.a;
            a = AbstractC9013zC1.a(str, SK.q0(((LinkedHashMap) c()).values()));
        }
        return a;
    }

    public void e(String str, List list, boolean z) {
        Object obj;
        String str2;
        C8763yC1 c8763yC1;
        if (AbstractC2396Xa2.p(str)) {
            return;
        }
        String d = AbstractC9013zC1.d(str);
        if (AbstractC2396Xa2.p(d)) {
            return;
        }
        synchronized (this.c) {
            try {
                Map c = c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) c;
                Iterator it = linkedHashMap.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    Set set = AbstractC9013zC1.a;
                    if (AbstractC9013zC1.c(d, ((C8763yC1) obj).c)) {
                        break;
                    }
                }
                C8763yC1 c8763yC12 = (C8763yC1) obj;
                Set set2 = AbstractC9013zC1.a;
                C8763yC1 b = AbstractC9013zC1.b(c8763yC12, str, list, z, System.currentTimeMillis());
                if (c8763yC12 == null || (str2 = c8763yC12.a) == null) {
                    str2 = b.a;
                }
                c.put(str2, b);
                if (c.size() > 60 && (c8763yC1 = (C8763yC1) SK.M(SK.k0(linkedHashMap.values(), new C7107ra(new C8403wl1(14), 22)))) != null) {
                    c.remove(c8763yC1.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        KX2.d(this.e, null, 0, new CC1(this, null), 3);
    }

    public void f(String str) {
        if (AbstractC2396Xa2.p(str)) {
            return;
        }
        synchronized (this.c) {
            Map c = c();
            C1612Pm2 c1612Pm2 = (C1612Pm2) ((LinkedHashMap) c).get(str);
            c.put(str, new C1612Pm2(c1612Pm2 != null ? c1612Pm2.b : 0, c1612Pm2 != null ? c1612Pm2.d : 0, (c1612Pm2 != null ? c1612Pm2.e : 0) + 1, c1612Pm2 != null ? c1612Pm2.c : System.currentTimeMillis(), str));
        }
        KX2.d(this.e, null, 0, new C1716Qm2(this, null), 3);
    }
}
