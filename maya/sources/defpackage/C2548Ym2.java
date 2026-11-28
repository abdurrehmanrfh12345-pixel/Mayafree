package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Ym2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2548Ym2 {
    public final InterfaceC0543Ff0 a;
    public final int b = 120;
    public final ArrayList c = new ArrayList();
    public final LinkedHashSet d = new LinkedHashSet();
    public final ArrayList e = new ArrayList();
    public final HashMap f = new HashMap();
    public final HashSet g = new HashSet();
    public final HashMap h = new HashMap();
    public long i;
    public JSONArray j;
    public boolean k;

    public C2548Ym2(JSONArray jSONArray, C5488l6 c5488l6) {
        this.a = c5488l6;
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                String optString = optJSONObject.optString("name");
                if (optString.length() > 0 && this.d.add(optString)) {
                    this.c.add(optJSONObject);
                }
            }
        }
    }

    public final synchronized List a(List list, boolean z) {
        Object next;
        Object obj;
        try {
            if (this.k) {
                return H30.N;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String obj2 = AbstractC1564Pa2.s0((String) it.next()).toString();
                if (obj2.length() != 0 && !this.d.contains(obj2)) {
                    if (this.f.containsKey(obj2)) {
                        HashMap hashMap = this.h;
                        long j = this.i + 1;
                        this.i = j;
                        hashMap.put(obj2, Long.valueOf(j));
                        if (z) {
                            this.g.add(obj2);
                        }
                    } else {
                        JSONObject jSONObject = (JSONObject) this.a.l(obj2);
                        if (jSONObject != null) {
                            this.f.put(obj2, jSONObject);
                            this.e.add(obj2);
                            HashMap hashMap2 = this.h;
                            long j2 = this.i + 1;
                            this.i = j2;
                            hashMap2.put(obj2, Long.valueOf(j2));
                            if (z) {
                                this.g.add(obj2);
                            }
                            arrayList.add(obj2);
                        }
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return arrayList;
            }
            while (this.c.size() + this.e.size() > this.b) {
                ArrayList arrayList2 = this.e;
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    String str = (String) next2;
                    if (!arrayList.contains(str) && !this.g.contains(str)) {
                        arrayList3.add(next2);
                    }
                }
                Iterator it3 = arrayList3.iterator();
                if (it3.hasNext()) {
                    next = it3.next();
                    if (it3.hasNext()) {
                        Long l = (Long) this.h.get((String) next);
                        if (l == null) {
                            l = 0L;
                        }
                        Long valueOf = Long.valueOf(l.longValue());
                        do {
                            Object next3 = it3.next();
                            Long l2 = (Long) this.h.get((String) next3);
                            if (l2 == null) {
                                l2 = 0L;
                            }
                            Long valueOf2 = Long.valueOf(l2.longValue());
                            if (valueOf.compareTo(valueOf2) > 0) {
                                next = next3;
                                valueOf = valueOf2;
                            }
                        } while (it3.hasNext());
                    }
                } else {
                    next = null;
                }
                String str2 = (String) next;
                if (str2 == null) {
                    ListIterator listIterator = arrayList.listIterator(arrayList.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            obj = null;
                            break;
                        }
                        obj = listIterator.previous();
                        if (this.f.containsKey((String) obj)) {
                            break;
                        }
                    }
                    str2 = (String) obj;
                    if (str2 == null) {
                        break;
                    }
                }
                this.e.remove(str2);
                this.f.remove(str2);
                this.h.remove(str2);
                this.g.remove(str2);
            }
            this.j = null;
            ArrayList arrayList4 = new ArrayList();
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                Object next4 = it4.next();
                if (this.f.containsKey((String) next4)) {
                    arrayList4.add(next4);
                }
            }
            return arrayList4;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized ArrayList b(List list) {
        ArrayList arrayList;
        try {
            ArrayList arrayList2 = new ArrayList(UK.t(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(AbstractC1564Pa2.s0((String) it.next()).toString());
            }
            List E = SK.E(arrayList2);
            arrayList = new ArrayList();
            for (Object obj : E) {
                String str = (String) obj;
                if (str.length() > 0 && !this.d.contains(str) && !this.f.containsKey(str) && this.a.l(str) != null) {
                    arrayList.add(obj);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public final synchronized int c() {
        return this.c.size() + this.e.size();
    }

    public final synchronized JSONArray d() {
        try {
            JSONArray jSONArray = this.j;
            if (jSONArray != null) {
                return jSONArray;
            }
            JSONArray jSONArray2 = new JSONArray();
            Iterator it = this.c.iterator();
            while (it.hasNext()) {
                jSONArray2.put((JSONObject) it.next());
            }
            Iterator it2 = this.e.iterator();
            while (it2.hasNext()) {
                JSONObject jSONObject = (JSONObject) this.f.get((String) it2.next());
                if (jSONObject != null) {
                    jSONArray2.put(jSONObject);
                }
            }
            JSONArray g = AbstractC8066vP2.g(jSONArray2);
            this.j = g;
            return g;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void e(String str) {
        if (this.f.containsKey(str)) {
            HashMap hashMap = this.h;
            long j = this.i + 1;
            this.i = j;
            hashMap.put(str, Long.valueOf(j));
        }
    }
}
