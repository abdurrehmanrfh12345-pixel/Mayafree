package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class CJ1 {
    public static final C0555Fi0 f = new Object();
    public static volatile CJ1 g;
    public final File a;
    public final Object b = new Object();
    public ArrayList c;
    public ArrayList d;
    public boolean e;

    public CJ1(Context context) {
        this.a = new File(context.getFilesDir(), "reports.json");
    }

    public final boolean a(String str) {
        boolean z;
        synchronized (this.b) {
            try {
                e();
                int size = this.d.size();
                YK.y(this.d, new C3334cV0(str, 20));
                if (this.d.size() != size) {
                    f();
                }
                z = this.d.size() != size;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final DJ1 b(String str) {
        Object obj;
        Object obj2;
        DJ1 dj1;
        synchronized (this.b) {
            try {
                e();
                ArrayList arrayList = this.d;
                String d = AbstractC8791yJ1.d(str);
                Iterator it = arrayList.iterator();
                while (true) {
                    obj = null;
                    if (!it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it.next();
                    DJ1 dj12 = (DJ1) obj2;
                    C6534pH1 c6534pH1 = AbstractC8791yJ1.a;
                    if (TX2.b(AbstractC8791yJ1.d(dj12.b), d) || TX2.b(dj12.a, d)) {
                        break;
                    }
                }
                dj1 = (DJ1) obj2;
                if (dj1 == null) {
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        if (AbstractC8791yJ1.c((DJ1) next, str)) {
                            obj = next;
                            break;
                        }
                    }
                    dj1 = (DJ1) obj;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return dj1;
    }

    public final List c() {
        List q0;
        synchronized (this.b) {
            e();
            q0 = SK.q0(this.c);
        }
        return q0;
    }

    public final boolean d(String str) {
        synchronized (this.b) {
            try {
                e();
                boolean z = true;
                if (this.e) {
                    return true;
                }
                String d = AbstractC8791yJ1.d(str);
                if (d.length() == 0) {
                    return false;
                }
                ArrayList arrayList = this.c;
                ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(AbstractC8791yJ1.d((String) it.next()));
                }
                ArrayList arrayList3 = this.d;
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (((DJ1) next).d) {
                        arrayList4.add(next);
                    }
                }
                ArrayList arrayList5 = new ArrayList(UK.t(arrayList4, 10));
                Iterator it3 = arrayList4.iterator();
                while (it3.hasNext()) {
                    DJ1 dj1 = (DJ1) it3.next();
                    C6534pH1 c6534pH1 = AbstractC8791yJ1.a;
                    arrayList5.add(AbstractC8791yJ1.d(dj1.c));
                }
                ArrayList d0 = SK.d0(arrayList5, arrayList2);
                if (!d0.isEmpty()) {
                    Iterator it4 = d0.iterator();
                    while (it4.hasNext()) {
                        String str2 = (String) it4.next();
                        if (TX2.b(str2, d) || (str2.length() > 0 && (AbstractC1564Pa2.x(str2, d, false) || AbstractC1564Pa2.x(d, str2, false)))) {
                            break;
                        }
                    }
                }
                z = false;
                return z;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        JSONArray jSONArray;
        int i;
        if (this.c == null || this.d == null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            try {
                C1074Ki c = T03.c(this.a, XD1.a0);
                this.e = T03.d(c);
                String str = c.a;
                if (str != null) {
                    JSONObject jSONObject = new JSONObject(str);
                    JSONArray optJSONArray = jSONObject.optJSONArray("groups");
                    if (optJSONArray == null) {
                        optJSONArray = new JSONArray();
                    }
                    int length = optJSONArray.length();
                    int i2 = 0;
                    for (int i3 = 0; i3 < length; i3++) {
                        String obj = AbstractC1564Pa2.s0(optJSONArray.optString(i3)).toString();
                        if (obj.length() <= 0) {
                            obj = null;
                        }
                        if (obj != null) {
                            arrayList.add(obj);
                        }
                    }
                    JSONArray optJSONArray2 = jSONObject.optJSONArray("templates");
                    if (optJSONArray2 == null) {
                        optJSONArray2 = new JSONArray();
                    }
                    int length2 = optJSONArray2.length();
                    while (i2 < length2) {
                        JSONObject optJSONObject = optJSONArray2.optJSONObject(i2);
                        if (optJSONObject != null) {
                            String obj2 = AbstractC1564Pa2.s0(optJSONObject.optString("id")).toString();
                            if (obj2.length() != 0) {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                JSONObject optJSONObject2 = optJSONObject.optJSONObject("last_values");
                                if (optJSONObject2 != null) {
                                    Iterator<String> keys = optJSONObject2.keys();
                                    while (keys.hasNext()) {
                                        String next = keys.next();
                                        linkedHashMap.put(next, optJSONObject2.optString(next));
                                    }
                                }
                                jSONArray = optJSONArray2;
                                i = length2;
                                arrayList2.add(new DJ1(obj2, optJSONObject.optString("title", obj2), optJSONObject.optString("target"), optJSONObject.optBoolean("is_group", true), optJSONObject.optString("format"), linkedHashMap, optJSONObject.optLong("last_sent_at", 0L), optJSONObject.optString("last_sent_text")));
                                i2++;
                                optJSONArray2 = jSONArray;
                                length2 = i;
                            }
                        }
                        jSONArray = optJSONArray2;
                        i = length2;
                        i2++;
                        optJSONArray2 = jSONArray;
                        length2 = i;
                    }
                }
            } catch (Exception unused) {
            }
            this.c = arrayList;
            this.d = arrayList2;
        }
    }

    public final void f() {
        try {
            JSONObject jSONObject = new JSONObject();
            boolean z = true;
            jSONObject.put("version", 1);
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.c.iterator();
            while (it.hasNext()) {
                jSONArray.put((String) it.next());
            }
            jSONObject.put("groups", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                DJ1 dj1 = (DJ1) it2.next();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", dj1.a);
                jSONObject2.put("title", dj1.b);
                jSONObject2.put("target", dj1.c);
                jSONObject2.put("is_group", dj1.d);
                jSONObject2.put("format", dj1.e);
                JSONObject jSONObject3 = new JSONObject();
                for (Map.Entry entry : dj1.f.entrySet()) {
                    jSONObject3.put((String) entry.getKey(), (String) entry.getValue());
                }
                jSONObject2.put("last_values", jSONObject3);
                jSONObject2.put("last_sent_at", dj1.g);
                jSONObject2.put("last_sent_text", dj1.h);
                jSONArray2.put(jSONObject2);
            }
            jSONObject.put("templates", jSONArray2);
            if (!this.c.isEmpty() || !this.d.isEmpty()) {
                z = false;
            }
            if (this.e && z) {
                return;
            }
            AbstractC4084fU2.j(this.a, jSONObject.toString());
        } catch (Exception unused) {
        }
    }

    public final DJ1 g(DJ1 dj1) {
        Object obj;
        synchronized (this.b) {
            try {
                e();
                Iterator it = this.d.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (TX2.b(((DJ1) obj).a, dj1.a)) {
                        break;
                    }
                }
                DJ1 dj12 = (DJ1) obj;
                if (dj12 != null) {
                    Map map = dj1.f;
                    if (map.isEmpty()) {
                        map = dj12.f;
                    }
                    Map map2 = map;
                    long j = dj1.g;
                    if (j <= 0) {
                        j = dj12.g;
                    }
                    long j2 = j;
                    String str = dj1.h;
                    if (str.length() == 0) {
                        str = dj12.h;
                    }
                    dj1 = DJ1.a(dj1, null, null, null, null, map2, j2, str, 31);
                }
                YK.y(this.d, new C6428or1(dj1, 12));
                this.d.add(dj1);
                if (dj1.d) {
                    ArrayList arrayList = this.c;
                    if (!arrayList.isEmpty()) {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            if (AbstractC2396Xa2.o((String) it2.next(), dj1.c)) {
                                break;
                            }
                        }
                    }
                    this.c.add(dj1.c);
                }
                f();
            } catch (Throwable th) {
                throw th;
            }
        }
        return dj1;
    }

    public final List h() {
        List q0;
        synchronized (this.b) {
            e();
            q0 = SK.q0(this.d);
        }
        return q0;
    }
}
