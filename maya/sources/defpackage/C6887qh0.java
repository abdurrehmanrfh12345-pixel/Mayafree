package defpackage;

import android.content.Context;
import com.getmaya.android.MayaApplication;
import java.io.File;
import java.net.URLEncoder;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: qh0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6887qh0 {
    public static volatile E7 b;
    public static volatile long c;
    public static volatile boolean d;
    public static volatile Context f;
    public static volatile C2210Vg0 a = new C2210Vg0();
    public static volatile String e = "";
    public static final AtomicBoolean g = new AtomicBoolean(false);
    public static final C0021Ae2 h = new C0021Ae2(C1378Ng0.R);

    /* JADX WARN: Code restructure failed: missing block: B:36:0x011b, code lost:
    
        if (r4.isEmpty() == false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x011d, code lost:
    
        defpackage.W5.c("GEMINI list empty, kept the old one");
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0124, code lost:
    
        r5 = java.lang.System.currentTimeMillis();
        r0 = new defpackage.E7(r19, r4, r5);
        defpackage.C6887qh0.b = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x012f, code lost:
    
        r7 = defpackage.W5.a;
        defpackage.W5.c("GEMINI list fetched n=" + r4.size() + " ms=" + (r5 - r2) + " route=" + r19);
     */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Throwable, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v21 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(String str, String str2) {
        String str3;
        int i;
        Object rk1;
        C2106Ug0 c2106Ug0;
        JSONArray optJSONArray;
        JSONArray jSONArray;
        E7 e7;
        long currentTimeMillis = System.currentTimeMillis();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ?? r5 = 0;
        String str4 = null;
        int i2 = 0;
        while (true) {
            if (str4 == null || (str3 = AbstractC5894mj.s("&pageToken=", URLEncoder.encode(str4, "UTF-8"))) == null) {
                str3 = "";
            }
            OJ1 g2 = AbstractC4244g8.g("https://generativelanguage.googleapis.com/v1beta/models?pageSize=1000".concat(str3));
            g2.c.p("x-goog-api-key", str);
            g2.b();
            JK1 f2 = ((C0868Ii1) h.getValue()).b(g2.a()).f();
            try {
                i = f2.Q;
                YE1 ye1 = f2.T;
                String y = ye1 != null ? ye1.y() : r5;
                String str5 = y != null ? y : "";
                PZ2.s(f2, r5);
                try {
                    if (200 > i || i >= 300) {
                        break;
                    }
                    LinkedHashMap linkedHashMap = AbstractC2314Wg0.a;
                    try {
                        rk1 = new JSONObject(str5);
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    if (rk1 instanceof RK1) {
                        rk1 = r5;
                    }
                    JSONObject jSONObject = (JSONObject) rk1;
                    if (jSONObject == null) {
                        c2106Ug0 = new C2106Ug0(r5, M30.N);
                    } else {
                        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                        JSONArray optJSONArray2 = jSONObject.optJSONArray("models");
                        if (optJSONArray2 != null) {
                            int length = optJSONArray2.length();
                            int i3 = 0;
                            while (i3 < length) {
                                JSONObject optJSONObject = optJSONArray2.optJSONObject(i3);
                                if (optJSONObject != null && (optJSONArray = optJSONObject.optJSONArray("supportedGenerationMethods")) != null) {
                                    int length2 = optJSONArray.length();
                                    int i4 = 0;
                                    while (i4 < length2) {
                                        int i5 = length2;
                                        jSONArray = optJSONArray2;
                                        if (TX2.b(optJSONArray.optString(i4), "generateContent")) {
                                            String c2 = AbstractC2314Wg0.c(optJSONObject.optString("name"));
                                            if (c2 != null) {
                                                linkedHashSet2.add(c2);
                                            }
                                            i3++;
                                            optJSONArray2 = jSONArray;
                                        } else {
                                            i4++;
                                            length2 = i5;
                                            optJSONArray2 = jSONArray;
                                        }
                                    }
                                }
                                jSONArray = optJSONArray2;
                                i3++;
                                optJSONArray2 = jSONArray;
                            }
                        }
                        String optString = jSONObject.optString("nextPageToken");
                        if (!(!AbstractC2396Xa2.p(optString))) {
                            optString = null;
                        }
                        c2106Ug0 = new C2106Ug0(optString, linkedHashSet2);
                    }
                    linkedHashSet.addAll(c2106Ug0.a);
                    str4 = c2106Ug0.b;
                    i2++;
                    if (str4 == null || AbstractC2396Xa2.p(str4) || i2 >= 5) {
                        break;
                    } else {
                        r5 = 0;
                    }
                } catch (Throwable unused) {
                    return;
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    PZ2.s(f2, th2);
                    throw th3;
                }
            }
        }
        File file = W5.a;
        W5.c("GEMINI list failed http=" + i);
        Context context = f;
        if (context == null) {
            Context context2 = MayaApplication.N;
            context = MayaApplication.N;
            if (context == null) {
                return;
            }
        }
        AbstractC4084fU2.j(new File(context.getFilesDir(), "gemini_models.json"), new JSONObject().put("route", (String) e7.N).put("fetchedAt", e7.O).put("models", new JSONArray((Collection) SK.q0((Set) e7.P))).toString());
    }

    public static final void b(Context context) {
        JSONObject jSONObject;
        JSONArray optJSONArray;
        String str = T03.c(new File(context.getFilesDir(), "gemini_models.json"), C5501l90.s0).a;
        if (str == null || (optJSONArray = (jSONObject = new JSONObject(str)).optJSONArray("models")) == null) {
            return;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int length = optJSONArray.length();
        for (int i = 0; i < length; i++) {
            LinkedHashMap linkedHashMap = AbstractC2314Wg0.a;
            String c2 = AbstractC2314Wg0.c(optJSONArray.optString(i));
            if (c2 != null) {
                linkedHashSet.add(c2);
            }
        }
        if (linkedHashSet.isEmpty()) {
            return;
        }
        E7 e7 = new E7(jSONObject.optString("route"), linkedHashSet, jSONObject.optLong("fetchedAt", 0L));
        if (b == null) {
            b = e7;
        }
    }

    public static void c(Context context, JSONObject jSONObject) {
        Object rk1;
        if (jSONObject == null) {
            return;
        }
        try {
            rk1 = AbstractC2314Wg0.d(jSONObject);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        C2210Vg0 c2210Vg0 = (C2210Vg0) rk1;
        if (c2210Vg0 == null) {
            return;
        }
        boolean z = !c2210Vg0.equals(a);
        a = c2210Vg0;
        try {
            context.getApplicationContext().getSharedPreferences("maya_gemini_models", 0).edit().putString("remote", jSONObject.toString()).apply();
        } catch (Throwable unused) {
        }
        if (z) {
            try {
                File file = W5.a;
                int size = c2210Vg0.a.size();
                int size2 = c2210Vg0.b.size();
                int size3 = c2210Vg0.c.size();
                String str = (String) SK.M(c2210Vg0.a);
                if (str == null) {
                    str = "-";
                }
                W5.c("GEMINI remote chain=" + size + " quick=" + size2 + " retired=" + size3 + " first=" + str);
            } catch (Throwable unused2) {
            }
        }
    }

    public static void d(Context context) {
        Object rk1;
        Context applicationContext = context.getApplicationContext();
        f = applicationContext;
        try {
            rk1 = applicationContext.getApplicationContext().getSharedPreferences("maya_gemini_models", 0).getString("remote", null);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        String str = (String) (rk1 instanceof RK1 ? null : rk1);
        if (str != null) {
            try {
                LinkedHashMap linkedHashMap = AbstractC2314Wg0.a;
                a = AbstractC2314Wg0.d(new JSONObject(str));
            } catch (Throwable unused) {
            }
        }
        if (C2002Tg0.d.compareAndSet(false, true)) {
            Context applicationContext2 = applicationContext.getApplicationContext();
            C1898Sg0.d.c = C1378Ng0.Q;
            try {
                C2002Tg0.b.execute(new RunnableC4731i40(applicationContext2));
            } catch (Throwable unused2) {
            }
        }
        AbstractC3312cP2.h("gemini-models-load", new E0(applicationContext, 25));
    }

    public static void e(String str, String str2, E7 e7, long j) {
        if (AbstractC2396Xa2.p(str) || str2 == null) {
            return;
        }
        if ((e7 == null || j - e7.O > 72000000 || d) && j - c >= 600000) {
            IW1.g.getClass();
            if (UU1.f(str) && g.compareAndSet(false, true)) {
                c = j;
                d = false;
                AbstractC3312cP2.h("gemini-models", new B80(5, str, str2));
            }
        }
    }

    public static void f(String str) {
        d = true;
        if (true ^ AbstractC2396Xa2.p(str)) {
            C1898Sg0 c1898Sg0 = C1898Sg0.d;
            String a2 = YR2.a(str);
            E7 e7 = b;
            if (e7 == null || !TX2.b((String) e7.N, a2)) {
                e7 = null;
            }
            e(str, a2, e7, System.currentTimeMillis());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.util.List] */
    public static ArrayList g(String str, List list) {
        C1727Qp1 c1727Qp1;
        String a2;
        long currentTimeMillis = System.currentTimeMillis();
        C2210Vg0 c2210Vg0 = a;
        LinkedHashMap linkedHashMap = AbstractC2314Wg0.a;
        List f2 = AbstractC2314Wg0.f(list, C7886uh0.o, c2210Vg0.a);
        if (f2 != null) {
            c1727Qp1 = new C1727Qp1(f2, "server");
        } else {
            List f3 = AbstractC2314Wg0.f(list, C7886uh0.p, c2210Vg0.b);
            c1727Qp1 = f3 != null ? new C1727Qp1(f3, "server") : new C1727Qp1(list, "default");
        }
        List list2 = (List) c1727Qp1.N;
        String str2 = (String) c1727Qp1.O;
        if (AbstractC2396Xa2.p(str)) {
            a2 = null;
        } else {
            C1898Sg0 c1898Sg0 = C1898Sg0.d;
            a2 = YR2.a(str);
        }
        E7 e7 = b;
        if (e7 == null || (a2 != null && !TX2.b((String) e7.N, a2))) {
            e7 = null;
        }
        e(str, a2, e7, currentTimeMillis);
        Set set = e7 != null ? (Set) e7.P : null;
        C2210Vg0 c2210Vg02 = a;
        LinkedHashMap linkedHashMap2 = AbstractC2314Wg0.a;
        Map map = c2210Vg02.c;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(linkedHashMap2);
        linkedHashMap3.putAll(map);
        LocalDate localDate = Instant.ofEpochMilli(currentTimeMillis).atZone(C1898Sg0.e).toLocalDate();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            String c2 = AbstractC2314Wg0.c((String) it.next());
            if (c2 != null && linkedHashSet.add(c2)) {
                if (AbstractC2314Wg0.b(c2, linkedHashMap3, localDate)) {
                    arrayList2.add(c2);
                } else if (set == null || !(!set.isEmpty()) || set.contains(c2)) {
                    arrayList.add(c2);
                } else {
                    arrayList3.add(c2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : linkedHashSet) {
                if (!AbstractC2314Wg0.b((String) obj, linkedHashMap3, localDate)) {
                    arrayList4.add(obj);
                }
            }
            boolean z = !arrayList4.isEmpty();
            ArrayList arrayList5 = arrayList4;
            if (!z) {
                arrayList5 = Collections.singletonList("gemini-flash-latest");
            }
            arrayList.addAll(arrayList5);
        }
        int size = arrayList.size();
        String valueOf = e7 == null ? "no" : String.valueOf(((Set) e7.P).size());
        String R = SK.R(arrayList2, ",", null, null, null, 62);
        if (R.length() == 0) {
            R = "-";
        }
        String R2 = SK.R(arrayList3, ",", null, null, null, 62);
        if (R2.length() == 0) {
            R2 = "-";
        }
        String str3 = (String) SK.M(arrayList);
        String str4 = str3 != null ? str3 : "-";
        StringBuilder l = AbstractC8195vw.l("GEMINI chain resolved n=", size, " from=", str2, " listed=");
        l.append(valueOf);
        l.append(" retired=");
        l.append((Object) R);
        l.append(" unlisted=");
        l.append((Object) R2);
        l.append(" first=");
        l.append(str4);
        String sb = l.toString();
        if (!TX2.b(sb, e)) {
            e = sb;
            try {
                W5.c(sb);
            } catch (Throwable unused) {
            }
        }
        return arrayList;
    }
}
