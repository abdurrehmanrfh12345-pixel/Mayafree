package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: jA2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5006jA2 {
    public static final C3180bt0 g = new C3180bt0(18);
    public static volatile C5006jA2 h;
    public final File a;
    public boolean d;
    public boolean e;
    public final Object b = new Object();
    public ArrayList c = new ArrayList();
    public long f = 1;

    public C5006jA2(File file) {
        this.a = file;
    }

    public final ArrayList a(long j) {
        ArrayList arrayList;
        synchronized (this.b) {
            b();
            ArrayList arrayList2 = this.c;
            arrayList = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (!(j >= ((C2392Wz2) next).h)) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    public final void b() {
        if (this.d) {
            return;
        }
        this.d = true;
        C1074Ki c = T03.c(this.a, C7686tt2.l0);
        this.e = T03.d(c);
        String str = c.a;
        List<C2392Wz2> h2 = str != null ? AbstractC2827aT2.h(str) : null;
        if (h2 == null) {
            h2 = H30.N;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList(h2.size());
        Iterator it = h2.iterator();
        long j = 0;
        while (it.hasNext()) {
            j = Math.max(j, ((C2392Wz2) it.next()).a);
        }
        boolean z = false;
        for (C2392Wz2 c2392Wz2 : h2) {
            if (hashSet.add(Long.valueOf(c2392Wz2.a))) {
                arrayList.add(c2392Wz2);
            } else {
                j++;
                arrayList.add(C2392Wz2.a(c2392Wz2, j, 0L, 1022));
                z = true;
            }
        }
        this.c = arrayList;
        this.f = j + 1;
        if (z) {
            c();
        }
    }

    public final void c() {
        boolean z = this.e;
        boolean isEmpty = this.c.isEmpty();
        if (z && isEmpty) {
            return;
        }
        ArrayList arrayList = this.c;
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C2392Wz2 c2392Wz2 = (C2392Wz2) it.next();
            c2392Wz2.getClass();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", c2392Wz2.a);
            jSONObject2.put("kind", c2392Wz2.b.N);
            jSONObject2.put("what", c2392Wz2.c);
            jSONObject2.put("needle", c2392Wz2.d);
            jSONObject2.put("app", c2392Wz2.e);
            jSONObject2.put("say", c2392Wz2.f);
            jSONObject2.put("createdAt", c2392Wz2.g);
            jSONObject2.put("expiresAt", c2392Wz2.h);
            jSONObject2.put("once", c2392Wz2.i);
            jSONObject2.put("firedAt", c2392Wz2.j);
            jSONArray.put(jSONObject2);
        }
        AbstractC4084fU2.j(this.a, jSONObject.put("watches", jSONArray).toString());
    }
}
