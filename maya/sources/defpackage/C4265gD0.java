package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: gD0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4265gD0 {
    public static final C0555Fi0 i = new Object();
    public static volatile C4265gD0 j;
    public final File a;
    public final Object b = new Object();
    public boolean c;
    public volatile boolean d;
    public final M92 e;
    public final ME1 f;
    public final M92 g;
    public final ME1 h;

    public C4265gD0(Context context) {
        this.a = new File(context.getFilesDir(), "kpi.json");
        M92 b = AbstractC8066vP2.b(H30.N);
        this.e = b;
        this.f = new ME1(b);
        M92 b2 = AbstractC8066vP2.b(I30.N);
        this.g = b2;
        this.h = new ME1(b2);
    }

    public final ArrayList a(long j2) {
        ArrayList arrayList;
        synchronized (this.b) {
            b();
            Iterable iterable = (Iterable) this.e.getValue();
            arrayList = new ArrayList();
            for (Object obj : iterable) {
                if (((SC0) obj).b == j2) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    public final void b() {
        long j2;
        Object obj;
        Object obj2;
        if (this.c) {
            return;
        }
        this.c = true;
        try {
            C1074Ki c = T03.c(this.a, new C3071bS(1, 2));
            this.d = T03.d(c);
            String str = c.a;
            if (str == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            JSONArray optJSONArray = jSONObject.optJSONArray("entries");
            if (optJSONArray == null) {
                optJSONArray = new JSONArray();
            }
            int i2 = 0;
            C9204zy0 v = BU2.v(0, optJSONArray.length());
            ArrayList arrayList = new ArrayList();
            C8954yy0 it = v.iterator();
            while (it.P) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(it.a());
                if (optJSONObject != null) {
                    arrayList.add(optJSONObject);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (true) {
                SC0 sc0 = null;
                j2 = 0;
                if (!it2.hasNext()) {
                    break;
                }
                JSONObject jSONObject2 = (JSONObject) it2.next();
                C2980b50 c2980b50 = XC0.a0;
                c2980b50.getClass();
                C2957b0 c2957b0 = new C2957b0(c2980b50, 0);
                while (true) {
                    if (!c2957b0.hasNext()) {
                        obj2 = null;
                        break;
                    } else {
                        obj2 = c2957b0.next();
                        if (TX2.b(((XC0) obj2).N, jSONObject2.optString("metric"))) {
                            break;
                        }
                    }
                }
                XC0 xc0 = (XC0) obj2;
                if (xc0 != null) {
                    sc0 = new SC0(jSONObject2.optLong("id"), jSONObject2.optLong("businessId"), xc0, jSONObject2.optDouble("value", 0.0d), jSONObject2.optString("channel"), jSONObject2.optLong("periodStart"), jSONObject2.optLong("periodEnd"), jSONObject2.optString("source"), jSONObject2.optLong("enteredAt"));
                }
                if (sc0 != null) {
                    arrayList2.add(sc0);
                }
            }
            ArrayList arrayList3 = new ArrayList(UK.t(arrayList2, 10));
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                arrayList3.add(Long.valueOf(((SC0) it3.next()).a));
            }
            List c2 = NU2.c(arrayList3);
            if (c2 != arrayList3) {
                ArrayList arrayList4 = new ArrayList(UK.t(arrayList2, 10));
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    Object next = it4.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        TK.s();
                        throw null;
                    }
                    arrayList4.add(SC0.a((SC0) next, ((Number) c2.get(i2)).longValue(), 0L, 510));
                    i2 = i3;
                }
                arrayList2 = arrayList4;
            }
            HashMap hashMap = new HashMap();
            JSONObject optJSONObject2 = jSONObject.optJSONObject("goals");
            if (optJSONObject2 != null) {
                Iterator<String> keys = optJSONObject2.keys();
                while (keys.hasNext()) {
                    String next2 = keys.next();
                    JSONObject optJSONObject3 = optJSONObject2.optJSONObject(next2);
                    if (optJSONObject3 != null) {
                        HashMap hashMap2 = new HashMap();
                        Iterator<String> keys2 = optJSONObject3.keys();
                        while (keys2.hasNext()) {
                            String next3 = keys2.next();
                            C2980b50 c2980b502 = XC0.a0;
                            c2980b502.getClass();
                            C2957b0 c2957b02 = new C2957b0(c2980b502, 0);
                            while (true) {
                                if (!c2957b02.hasNext()) {
                                    obj = null;
                                    break;
                                } else {
                                    obj = c2957b02.next();
                                    if (TX2.b(((XC0) obj).N, next3)) {
                                        break;
                                    }
                                }
                            }
                            XC0 xc02 = (XC0) obj;
                            if (xc02 != null) {
                                hashMap2.put(xc02, Double.valueOf(optJSONObject3.optDouble(next3, 0.0d)));
                                keys = keys;
                                j2 = 0;
                            } else {
                                j2 = 0;
                            }
                        }
                        long j3 = j2;
                        Iterator<String> it5 = keys;
                        Long l = AbstractC2292Wa2.l(next2);
                        if (l != null) {
                            hashMap.put(Long.valueOf(l.longValue()), hashMap2);
                        }
                        keys = it5;
                        j2 = j3;
                    }
                }
            }
            M92 m92 = this.e;
            m92.getClass();
            m92.j(null, arrayList2);
            M92 m922 = this.g;
            m922.getClass();
            m922.j(null, hashMap);
            if (c2 != arrayList3) {
                c(arrayList2, hashMap);
            }
        } catch (Exception unused) {
        }
    }

    public final void c(List list, Map map) {
        this.e.i(list);
        this.g.i(map);
        boolean z = this.d;
        boolean z2 = list.isEmpty() && map.isEmpty();
        if (z && z2) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                SC0 sc0 = (SC0) it.next();
                jSONArray.put(new JSONObject().put("id", sc0.a).put("businessId", sc0.b).put("metric", sc0.c.N).put("value", sc0.d).put("channel", sc0.e).put("periodStart", sc0.f).put("periodEnd", sc0.g).put("source", sc0.h).put("enteredAt", sc0.i));
            }
            jSONObject.put("entries", jSONArray);
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                long longValue = ((Number) entry.getKey()).longValue();
                Map map2 = (Map) entry.getValue();
                String valueOf = String.valueOf(longValue);
                JSONObject jSONObject3 = new JSONObject();
                for (Map.Entry entry2 : map2.entrySet()) {
                    jSONObject3.put(((XC0) entry2.getKey()).N, ((Number) entry2.getValue()).doubleValue());
                }
                jSONObject2.put(valueOf, jSONObject3);
            }
            jSONObject.put("goals", jSONObject2);
            AbstractC4084fU2.j(this.a, jSONObject.toString());
        } catch (Exception unused) {
        }
    }
}
