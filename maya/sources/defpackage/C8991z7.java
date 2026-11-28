package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: z7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8991z7 {
    public final C4526hF2 a;
    public final int b;
    public final int c;
    public final int d;
    public int e;
    public final ArrayList f;
    public volatile InterfaceC0543Ff0 g;
    public JSONObject h;

    public C8991z7(C4526hF2 c4526hF2, int i, int i2, int i3) {
        i = (i3 & 2) != 0 ? 60000 : i;
        i2 = (i3 & 4) != 0 ? 120 : i2;
        this.a = c4526hF2;
        this.b = i;
        this.c = i2;
        this.d = 3;
        this.f = new ArrayList();
    }

    public final synchronized void a(String str) {
        try {
            if (AbstractC2396Xa2.p(str)) {
                return;
            }
            this.f.add(new JSONObject().put("role", "assistant").put("content", str));
            if (e()) {
                int i = this.e + 1;
                this.e = i;
                if (i >= this.d) {
                    d();
                }
            }
            InterfaceC0543Ff0 interfaceC0543Ff0 = this.g;
            if (interfaceC0543Ff0 != null) {
                interfaceC0543Ff0.l(str);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(String str, List list) {
        InterfaceC0543Ff0 interfaceC0543Ff0;
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ZC zc = (ZC) it.next();
                JSONObject put = new JSONObject().put("id", zc.a).put("type", "function").put("function", new JSONObject().put("name", zc.b).put("arguments", zc.c));
                if (zc.d.length() > 0) {
                    try {
                        put.put("extra_content", new JSONObject(zc.d));
                    } catch (Throwable unused) {
                    }
                }
                jSONArray.put(put);
            }
            this.f.add(new JSONObject().put("role", "assistant").put("content", AbstractC2396Xa2.p(str) ? JSONObject.NULL : str).put("tool_calls", jSONArray));
            if ((!AbstractC2396Xa2.p(str)) && (interfaceC0543Ff0 = this.g) != null) {
                interfaceC0543Ff0.l(str);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final int c() {
        String jSONArray;
        int i = 0;
        for (JSONObject jSONObject : this.f) {
            Object opt = jSONObject.opt("content");
            int length = opt instanceof String ? ((String) opt).length() : opt instanceof JSONArray ? 2000 : 0;
            JSONArray optJSONArray = jSONObject.optJSONArray("tool_calls");
            i += length + ((optJSONArray == null || (jSONArray = optJSONArray.toString()) == null) ? 0 : jSONArray.length());
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0034 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        String str;
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object opt = ((JSONObject) arrayList.get(i)).opt("content");
            JSONArray jSONArray = opt instanceof JSONArray ? (JSONArray) opt : null;
            if (jSONArray != null) {
                C9204zy0 v = BU2.v(0, jSONArray.length());
                ArrayList arrayList2 = new ArrayList();
                C8954yy0 it = v.iterator();
                while (it.P) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(it.a());
                    if (optJSONObject != null) {
                        if (!TX2.b(optJSONObject.optString("type"), "text")) {
                            optJSONObject = null;
                        }
                        if (optJSONObject != null) {
                            str = optJSONObject.optString("text");
                            if (str == null) {
                                arrayList2.add(str);
                            }
                        }
                    }
                    str = null;
                    if (str == null) {
                    }
                }
                String R = SK.R(arrayList2, " ", null, null, null, 62);
                arrayList.set(i, AbstractC8195vw.q("role", "user").put("content", AbstractC1564Pa2.s0(R + " " + ((String) this.a.Q)).toString()));
            }
        }
    }

    public final synchronized boolean e() {
        boolean z;
        try {
            ArrayList arrayList = this.f;
            z = false;
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((JSONObject) it.next()).opt("content") instanceof JSONArray) {
                        z = true;
                        break;
                    }
                }
            }
        } finally {
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0094 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:3:0x0001, B:5:0x0015, B:7:0x001d, B:8:0x005a, B:10:0x0061, B:12:0x0066, B:15:0x006d, B:16:0x0089, B:17:0x008e, B:19:0x0094, B:21:0x009c, B:23:0x00ac, B:27:0x00bb, B:29:0x00c9, B:39:0x00d6, B:34:0x0113, B:49:0x0087, B:50:0x0055), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized JSONArray f(String str, String str2, boolean z) {
        JSONArray jSONArray;
        ArrayList<JSONObject> arrayList;
        try {
            jSONArray = new JSONArray();
            JSONObject put = new JSONObject().put("role", "system");
            if (!z || str.length() < 4000) {
                put.put("content", str);
            } else {
                put.put("content", new JSONArray().put(new JSONObject().put("type", "text").put("text", str).put("cache_control", new JSONObject().put("type", "ephemeral"))));
            }
            jSONArray.put(put);
            JSONObject jSONObject = this.h;
            if (jSONObject != null) {
                jSONArray.put(jSONObject);
            }
            if (str2 != null && !AbstractC2396Xa2.p(str2)) {
                arrayList = SK.e0(new JSONObject().put("role", "user").put("content", str2), this.f);
                JSONObject jSONObject2 = null;
                for (JSONObject jSONObject3 : arrayList) {
                    if (jSONObject2 != null) {
                        boolean z2 = false;
                        if (TX2.b(jSONObject2.optString("role"), "user") && (jSONObject2.opt("content") instanceof String)) {
                            if (TX2.b(jSONObject3.optString("role"), "user") && (jSONObject3.opt("content") instanceof String)) {
                                z2 = true;
                            }
                            if (z2) {
                                jSONObject2 = new JSONObject().put("role", "user").put("content", jSONObject2.optString("content") + "\n\n" + jSONObject3.optString("content"));
                                jSONArray.put(jSONArray.length() - 1, jSONObject2);
                            }
                        }
                    }
                    jSONArray.put(jSONObject3);
                    jSONObject2 = jSONObject3;
                }
            }
            arrayList = this.f;
            JSONObject jSONObject22 = null;
            while (r8.hasNext()) {
            }
        } catch (Throwable th) {
            throw th;
        }
        return jSONArray;
    }

    public final synchronized JSONArray g(ArrayList arrayList, String str, String str2, boolean z, String str3) {
        C8991z7 c8991z7;
        try {
            c8991z7 = new C8991z7(this.a, this.b, this.c, 8);
            c8991z7.f.addAll(this.f);
            c8991z7.h = this.h;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                c8991z7.m((String) it.next(), null);
            }
            c8991z7.m(str, null);
        } catch (Throwable th) {
            throw th;
        }
        return c8991z7.f(str2, str3, z);
    }

    public final synchronized void h(String str) {
        if (this.h == null && !AbstractC2396Xa2.p(str)) {
            this.h = new JSONObject().put("role", "user").put("content", str);
        }
    }

    public final void i() {
        int c = c();
        int i = this.b;
        if (c <= i * 2) {
            return;
        }
        ArrayList arrayList = this.f;
        int size = arrayList.size() - 8;
        for (int i2 = 0; i2 < size && c > i; i2++) {
            JSONObject jSONObject = (JSONObject) arrayList.get(i2);
            String optString = jSONObject.optString("content");
            if (TX2.b(jSONObject.optString("role"), "tool")) {
                int length = optString.length();
                C4526hF2 c4526hF2 = this.a;
                if (length > ((String) c4526hF2.P).length() + 400) {
                    String j = AbstractC5894mj.j(AbstractC1564Pa2.p0(400, optString), (String) c4526hF2.P);
                    arrayList.set(i2, AbstractC8195vw.q("role", "tool").put("tool_call_id", jSONObject.optString("tool_call_id")).put("content", j));
                    c -= optString.length() - j.length();
                }
            }
        }
    }

    public final synchronized boolean j(JSONObject jSONObject) {
        Iterator it = this.f.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (((JSONObject) it.next()) == jSONObject) {
                break;
            }
            i++;
        }
        if (i < 0) {
            return false;
        }
        while (this.f.size() > i) {
            ArrayList arrayList = this.f;
            arrayList.remove(arrayList.size() - 1);
        }
        return true;
    }

    public final synchronized boolean k(String str, String str2) {
        int i;
        try {
            if (str2.length() > 6000) {
                str2 = AbstractC1564Pa2.p0(6000, str2) + ((String) this.a.O);
            }
            JSONObject put = new JSONObject().put("role", "tool").put("tool_call_id", str).put("content", str2);
            Iterator it = this.f.iterator();
            int i2 = 0;
            while (true) {
                i = -1;
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                }
                JSONObject jSONObject = (JSONObject) it.next();
                if (TX2.b(jSONObject.optString("role"), "tool") && TX2.b(jSONObject.optString("tool_call_id"), str)) {
                    break;
                }
                i2++;
            }
            if (i2 >= 0) {
                this.f.set(i2, put);
                i();
                return true;
            }
            ArrayList arrayList = this.f;
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            loop1: while (true) {
                if (!listIterator.hasPrevious()) {
                    break;
                }
                JSONArray optJSONArray = ((JSONObject) listIterator.previous()).optJSONArray("tool_calls");
                if (optJSONArray != null) {
                    Iterable v = BU2.v(0, optJSONArray.length());
                    if (!(v instanceof Collection) || !((Collection) v).isEmpty()) {
                        Iterator it2 = v.iterator();
                        while (it2.hasNext()) {
                            JSONObject optJSONObject = optJSONArray.optJSONObject(((AbstractC7704ty0) it2).a());
                            if (TX2.b(optJSONObject != null ? optJSONObject.optString("id") : null, str)) {
                                i = listIterator.nextIndex();
                                break loop1;
                            }
                        }
                    }
                }
            }
            if (i < 0) {
                return false;
            }
            int i3 = i + 1;
            while (i3 < this.f.size() && TX2.b(((JSONObject) this.f.get(i3)).optString("role"), "tool")) {
                i3++;
            }
            this.f.add(i3, put);
            i();
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void l() {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i = this.b;
        int i2 = this.c;
        if (size <= i2 && c() <= i) {
            return;
        }
        int i3 = (i2 * 60) / 100;
        int i4 = (i * 60) / 100;
        while (true) {
            if (arrayList.size() <= i3 && c() <= i4) {
                return;
            }
            int size2 = arrayList.size();
            int i5 = 1;
            while (true) {
                if (i5 >= size2) {
                    i5 = -1;
                    break;
                } else if (TX2.b(((JSONObject) arrayList.get(i5)).optString("role"), "user") && !TX2.b(((JSONObject) arrayList.get(i5 - 1)).optString("role"), "user")) {
                    break;
                } else {
                    i5++;
                }
            }
            if (i5 <= 0) {
                return;
            }
            for (int i6 = 0; i6 < i5; i6++) {
                arrayList.remove(0);
            }
        }
    }

    public final synchronized JSONObject m(String str, String str2) {
        JSONObject put;
        try {
            if (str2 == null) {
                put = new JSONObject().put("role", "user").put("content", str);
                this.f.add(put);
            } else {
                d();
                this.e = 0;
                put = new JSONObject().put("role", "user").put("content", new JSONArray().put(new JSONObject().put("type", "text").put("text", str)).put(new JSONObject().put("type", "image_url").put("image_url", new JSONObject().put("url", "data:image/jpeg;base64,".concat(str2)))));
                this.f.add(put);
            }
            l();
        } catch (Throwable th) {
            throw th;
        }
        return put;
    }
}
