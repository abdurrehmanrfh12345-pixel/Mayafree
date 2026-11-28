package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: m50, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5735m50 {
    public static final C0767Hj0 h = new C0767Hj0(27);
    public static volatile C5735m50 i;
    public final File a;
    public final C4804iM1 b;
    public F82 f;
    public final Object c = new Object();
    public final AS d = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
    public final ArrayList e = new ArrayList();
    public final AtomicLong g = new AtomicLong(0);

    public C5735m50(Context context) {
        this.a = new File(context.getFilesDir(), "maya_episodes.jsonl");
        this.b = C4804iM1.S.H(context);
    }

    public static String c(C3731e50 c3731e50) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", c3731e50.a);
        jSONObject.put("at", c3731e50.b);
        jSONObject.put("kind", c3731e50.c.name());
        jSONObject.put("summary", c3731e50.d);
        jSONObject.put("actor", c3731e50.e.name());
        List list = c3731e50.f;
        if (!list.isEmpty()) {
            jSONObject.put("tools", new JSONArray((Collection) list));
        }
        EnumC2447Xn1 enumC2447Xn1 = c3731e50.h;
        if (enumC2447Xn1 != null) {
            jSONObject.put("outcome", enumC2447Xn1.name());
        }
        M90 m90 = c3731e50.i;
        if (m90 != null) {
            jSONObject.put("fail", m90.name());
        }
        if (c3731e50.j) {
            jSONObject.put("consumed", true);
        }
        List list2 = c3731e50.k;
        if (!list2.isEmpty()) {
            jSONObject.put("links", new JSONArray((Collection) list2));
        }
        JSONObject jSONObject2 = new JSONObject();
        C3982f50 c3982f50 = c3731e50.g;
        jSONObject2.put("h", c3982f50.a);
        jSONObject2.put("d", c3982f50.b);
        jSONObject2.put("we", c3982f50.c);
        jSONObject2.put("chg", c3982f50.d);
        jSONObject2.put("net", c3982f50.e);
        jSONObject2.put("hp", c3982f50.f);
        jSONObject2.put("scr", c3982f50.g);
        String str = c3982f50.h;
        if (str != null) {
            jSONObject2.put("fg", str);
        }
        jSONObject2.put("reg", c3982f50.i);
        String str2 = c3982f50.j;
        if (str2 != null) {
            jSONObject2.put("loc", str2);
        }
        jSONObject.put("ctx", jSONObject2);
        return jSONObject.toString();
    }

    public static Long h(C5735m50 c5735m50, EnumC4233g50 enumC4233g50, String str, R2 r2, C3982f50 c3982f50, List list, EnumC2447Xn1 enumC2447Xn1, M90 m90, List list2, int i2) {
        AtomicLong atomicLong;
        long j;
        long max;
        int i3 = i2 & 16;
        H30 h30 = H30.N;
        List list3 = i3 != 0 ? h30 : list;
        EnumC2447Xn1 enumC2447Xn12 = (i2 & 32) != 0 ? null : enumC2447Xn1;
        M90 m902 = (i2 & 64) != 0 ? null : m90;
        List list4 = (i2 & 128) != 0 ? h30 : list2;
        if (!((SharedPreferences) c5735m50.b.O).getBoolean("enabled", true)) {
            return null;
        }
        do {
            atomicLong = c5735m50.g;
            j = atomicLong.get();
            max = Math.max(System.currentTimeMillis(), 1 + j);
        } while (!atomicLong.compareAndSet(j, max));
        c5735m50.d(c(new C3731e50(max, max, enumC4233g50, str, r2, list3, c3982f50, enumC2447Xn12, m902, list4, 512)));
        return Long.valueOf(max);
    }

    public final void a() {
        synchronized (this.c) {
            this.e.clear();
            F82 f82 = this.f;
            if (f82 != null) {
                f82.g(null);
            }
            this.f = null;
        }
        try {
            this.a.delete();
        } catch (Throwable unused) {
        }
        W5.c("EPISODE log cleared");
    }

    public final void b() {
        C4735i50 c4735i50;
        List<C3731e50> i2 = i();
        int size = i2.size();
        int i3 = 0;
        if (size <= 20000) {
            c4735i50 = new C4735i50(0, H30.N);
        } else {
            List n = XT1.n(new C0893Io2(XT1.l(XT1.f(new C6390oi(i2, 1), C4718i10.c0), size - 20000), C4718i10.d0));
            ArrayList arrayList = (ArrayList) n;
            int size2 = size - arrayList.size();
            if (size2 > 30000) {
                int i4 = size2 - 30000;
                HashSet o0 = SK.o0(n);
                for (C3731e50 c3731e50 : i2) {
                    if (i3 >= i4) {
                        break;
                    } else if (!o0.contains(Long.valueOf(c3731e50.a))) {
                        arrayList.add(Long.valueOf(c3731e50.a));
                        i3++;
                    }
                }
            }
            c4735i50 = new C4735i50(i3, n);
        }
        List list = c4735i50.a;
        if (list.isEmpty()) {
            return;
        }
        HashSet o02 = SK.o0(list);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : i2) {
            if (!o02.contains(Long.valueOf(((C3731e50) obj).a))) {
                arrayList2.add(obj);
            }
        }
        try {
            File file = this.a;
            File file2 = new File(file.getParentFile(), "maya_episodes.jsonl.tmp");
            AbstractC1250Ma0.o(file2, SK.R(arrayList2, "\n", null, "\n", new I(this, 22), 26));
            if (!file2.renameTo(file)) {
                AbstractC1250Ma0.o(file, AbstractC1250Ma0.k(file2));
                file2.delete();
            }
            int i5 = c4735i50.b;
            if (i5 > 0) {
                File file3 = W5.a;
                W5.c("EPISODE compact — dropped " + list.size() + " (" + i5 + " never consolidated)");
            }
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public final void d(String str) {
        boolean z;
        synchronized (this.c) {
            this.e.add(str);
            z = this.e.size() >= 10;
        }
        if (z) {
            KX2.d(this.d, null, 0, new C4984j50(this, null), 3);
            return;
        }
        synchronized (this.c) {
            F82 f82 = this.f;
            if (f82 == null || !f82.c()) {
                this.f = KX2.d(this.d, null, 0, new C5485l50(this, null), 3);
            }
        }
    }

    public final void e() {
        synchronized (this.c) {
            if (this.e.isEmpty()) {
                return;
            }
            List q0 = SK.q0(this.e);
            this.e.clear();
            F82 f82 = this.f;
            if (f82 != null) {
                f82.g(null);
            }
            this.f = null;
            try {
                AbstractC1250Ma0.d(this.a, SK.R(q0, "\n", null, "\n", null, 58));
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }

    public final void f(Collection collection) {
        if (collection.isEmpty()) {
            return;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            d(new JSONObject().put("patch", ((Number) it.next()).longValue()).put("consumed", true).toString());
        }
        e();
    }

    public final void g(long j, EnumC2447Xn1 enumC2447Xn1, M90 m90) {
        if (((SharedPreferences) this.b.O).getBoolean("enabled", true)) {
            JSONObject put = new JSONObject().put("patch", j).put("outcome", enumC2447Xn1.name());
            if (m90 != null) {
                put.put("fail", m90.name());
            }
            d(put.toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0087, code lost:
    
        if (r0 != null) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List i() {
        Object rk1;
        EnumC2447Xn1 enumC2447Xn1;
        Object rk12;
        M90 m90;
        e();
        File file = this.a;
        if (!file.exists()) {
            return H30.N;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        try {
            PO2.b(new BufferedReader(new InputStreamReader(new FileInputStream(file), GC.a)), new A1(this, arrayList, linkedHashMap, 22));
        } catch (Exception e) {
            e.getMessage();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            JSONObject jSONObject = (JSONObject) it.next();
            long optLong = jSONObject.optLong("patch");
            C3731e50 c3731e50 = (C3731e50) linkedHashMap.get(Long.valueOf(optLong));
            if (c3731e50 != null) {
                Long valueOf = Long.valueOf(optLong);
                String optString = jSONObject.optString("outcome");
                if (optString.length() <= 0) {
                    optString = null;
                }
                if (optString != null) {
                    try {
                        rk1 = EnumC2447Xn1.valueOf(optString);
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    if (rk1 instanceof RK1) {
                        rk1 = null;
                    }
                    enumC2447Xn1 = (EnumC2447Xn1) rk1;
                }
                enumC2447Xn1 = c3731e50.h;
                EnumC2447Xn1 enumC2447Xn12 = enumC2447Xn1;
                String optString2 = jSONObject.optString("fail");
                if (optString2.length() <= 0) {
                    optString2 = null;
                }
                if (optString2 != null) {
                    try {
                        rk12 = M90.valueOf(optString2);
                    } catch (Throwable th2) {
                        rk12 = new RK1(th2);
                    }
                    M90 m902 = (M90) (rk12 instanceof RK1 ? null : rk12);
                    if (m902 != null) {
                        m90 = m902;
                        linkedHashMap.put(valueOf, new C3731e50(c3731e50.a, c3731e50.b, c3731e50.c, c3731e50.d, c3731e50.e, c3731e50.f, c3731e50.g, enumC2447Xn12, m90, !c3731e50.j || jSONObject.optBoolean("consumed"), c3731e50.k));
                    }
                }
                m90 = c3731e50.i;
                linkedHashMap.put(valueOf, new C3731e50(c3731e50.a, c3731e50.b, c3731e50.c, c3731e50.d, c3731e50.e, c3731e50.f, c3731e50.g, enumC2447Xn12, m90, !c3731e50.j || jSONObject.optBoolean("consumed"), c3731e50.k));
            }
        }
        return SK.q0(linkedHashMap.values());
    }
}
