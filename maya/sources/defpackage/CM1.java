package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class CM1 {
    public static final C5435kt0 e = new C5435kt0(12);
    public static volatile CM1 f;
    public final File a;
    public final Object b = new Object();
    public List c;
    public boolean d;

    public CM1(Context context) {
        this.a = new File(context.getFilesDir(), "maya_rules.json");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0059 A[Catch: all -> 0x002d, TryCatch #0 {, blocks: (B:10:0x000e, B:11:0x0017, B:13:0x001d, B:22:0x0034, B:24:0x003d, B:26:0x0047, B:28:0x004d, B:33:0x0059, B:35:0x0062, B:39:0x005f, B:40:0x0054), top: B:9:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x005f A[Catch: all -> 0x002d, TryCatch #0 {, blocks: (B:10:0x000e, B:11:0x0017, B:13:0x001d, B:22:0x0034, B:24:0x003d, B:26:0x0047, B:28:0x004d, B:33:0x0059, B:35:0x0062, B:39:0x005f, B:40:0x0054), top: B:9:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void f(CM1 cm1, long j, String str, Boolean bool, int i) {
        String str2;
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            bool = null;
        }
        synchronized (cm1.b) {
            List d = cm1.d();
            Iterator it = d.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                } else if (((R31) it.next()).a == j) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 < 0) {
                return;
            }
            R31 r31 = (R31) d.get(i2);
            if (str != null && (str2 = AbstractC1564Pa2.s0(str).toString()) != null) {
                if (str2.length() == 0) {
                    str2 = r31.b;
                }
                if (str2 == null) {
                }
                d.set(i2, R31.a(r31, 0L, str2, bool == null ? bool.booleanValue() : r31.c, 9));
                cm1.e(d);
            }
            str2 = r31.b;
            d.set(i2, R31.a(r31, 0L, str2, bool == null ? bool.booleanValue() : r31.c, 9));
            cm1.e(d);
        }
    }

    public final R31 a(String str) {
        R31 r31;
        Long l;
        synchronized (this.b) {
            try {
                List d = d();
                String obj = AbstractC1564Pa2.s0(str).toString();
                YK.y(d, new C3334cV0(obj, 22));
                long currentTimeMillis = System.currentTimeMillis();
                Iterator it = d.iterator();
                if (it.hasNext()) {
                    Long valueOf = Long.valueOf(((R31) it.next()).a);
                    while (it.hasNext()) {
                        Long valueOf2 = Long.valueOf(((R31) it.next()).a);
                        if (valueOf.compareTo(valueOf2) < 0) {
                            valueOf = valueOf2;
                        }
                    }
                    l = valueOf;
                } else {
                    l = null;
                }
                long longValue = l != null ? l.longValue() : 0L;
                r31 = new R31(currentTimeMillis > longValue ? currentTimeMillis : longValue + 1, obj, true, currentTimeMillis);
                d.add(r31);
                while (d.size() > 60) {
                    d.remove(0);
                }
                e(d);
            } catch (Throwable th) {
                throw th;
            }
        }
        return r31;
    }

    public final List b() {
        List q0;
        synchronized (this.b) {
            q0 = SK.q0(d());
        }
        return q0;
    }

    public final R31 c(String str) {
        Object obj;
        Object obj2;
        String obj3 = AbstractC1564Pa2.s0(str).toString();
        if (obj3.length() == 0) {
            return null;
        }
        List b = b();
        if (b.isEmpty()) {
            return null;
        }
        Iterator it = b.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (AbstractC2396Xa2.o(((R31) obj).b, obj3)) {
                break;
            }
        }
        R31 r31 = (R31) obj;
        if (r31 != null) {
            return r31;
        }
        Iterator it2 = b.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it2.next();
            R31 r312 = (R31) obj2;
            if (AbstractC1564Pa2.x(r312.b, obj3, true) || AbstractC1564Pa2.x(obj3, r312.b, true)) {
                break;
            }
        }
        R31 r313 = (R31) obj2;
        if (r313 != null) {
            return r313;
        }
        C1727Qp1 c1727Qp1 = (C1727Qp1) SK.M(AbstractC8824yR2.k(obj3, b, 0.6f, XD1.i0));
        if (c1727Qp1 != null) {
            return (R31) c1727Qp1.N;
        }
        return null;
    }

    public final List d() {
        int i;
        List list = this.c;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        long j = 0;
        try {
            C1074Ki c = T03.c(this.a, XD1.j0);
            this.d = T03.d(c);
            String str = c.a;
            if (str != null) {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                int i2 = 0;
                while (i2 < length) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    String optString = jSONObject.optString("text");
                    if (AbstractC2396Xa2.p(optString)) {
                        i = length;
                    } else {
                        i = length;
                        arrayList.add(new R31(jSONObject.optLong("id", System.currentTimeMillis() + i2), optString, jSONObject.optBoolean("enabled", true), jSONObject.optLong("createdAt", 0L)));
                    }
                    i2++;
                    length = i;
                }
            }
        } catch (Exception unused) {
        }
        HashSet hashSet = new HashSet(arrayList.size());
        int size = arrayList.size();
        boolean z = false;
        for (int i3 = 0; i3 < size; i3++) {
            R31 r31 = (R31) arrayList.get(i3);
            if (hashSet.add(Long.valueOf(r31.a))) {
                long j2 = r31.a;
                if (j2 > j) {
                    j = j2;
                }
            } else {
                j++;
                arrayList.set(i3, R31.a(r31, j, null, false, 14));
                hashSet.add(Long.valueOf(j));
                z = true;
            }
        }
        this.c = arrayList;
        if (z) {
            e(arrayList);
        }
        return arrayList;
    }

    public final void e(List list) {
        this.c = list;
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                R31 r31 = (R31) it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", r31.a);
                jSONObject.put("text", r31.b);
                jSONObject.put("enabled", r31.c);
                jSONObject.put("createdAt", r31.d);
                jSONArray.put(jSONObject);
            }
            boolean z = this.d;
            boolean isEmpty = list.isEmpty();
            if (z && isEmpty) {
                return;
            }
            AbstractC4084fU2.j(this.a, jSONArray.toString());
        } catch (Exception unused) {
        }
    }
}
