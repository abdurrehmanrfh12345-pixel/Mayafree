package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Ga1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0628Ga1 {
    public static volatile C0628Ga1 j;
    public static volatile C0628Ga1 l;
    public final /* synthetic */ int a;
    public final File b;
    public final AS c;
    public final M92 d;
    public final M92 e;
    public boolean f;
    public final C4625he1 g;
    public volatile long h;
    public static final C3160bo0 i = new C3160bo0(5);
    public static final C3160bo0 k = new C3160bo0(12);

    public C0628Ga1(Context context, int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.b = new File(context.getFilesDir(), "research.json");
                this.c = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
                this.d = AbstractC8066vP2.b(null);
                this.e = AbstractC8066vP2.b(H30.N);
                this.g = SN2.a();
                return;
            default:
                this.b = new File(context.getFilesDir(), "missions.json");
                this.c = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
                this.d = AbstractC8066vP2.b(null);
                this.e = AbstractC8066vP2.b(H30.N);
                this.g = SN2.a();
                return;
        }
    }

    public static C5360ka1 e(JSONObject jSONObject) {
        JSONArray optJSONArray = jSONObject.optJSONArray("plan");
        if (optJSONArray == null) {
            optJSONArray = new JSONArray();
        }
        JSONArray optJSONArray2 = jSONObject.optJSONArray("steps");
        if (optJSONArray2 == null) {
            optJSONArray2 = new JSONArray();
        }
        String optString = jSONObject.optString("id", UUID.randomUUID().toString());
        String optString2 = jSONObject.optString("task");
        String optString3 = jSONObject.optString("norm");
        C9204zy0 v = BU2.v(0, optJSONArray.length());
        ArrayList arrayList = new ArrayList(UK.t(v, 10));
        Iterator it = v.iterator();
        while (((C8954yy0) it).P) {
            arrayList.add(optJSONArray.optString(((AbstractC7704ty0) it).a()));
        }
        String optString4 = jSONObject.optString("status", "failed");
        C9204zy0 v2 = BU2.v(0, optJSONArray2.length());
        ArrayList arrayList2 = new ArrayList(UK.t(v2, 10));
        Iterator it2 = v2.iterator();
        while (((C8954yy0) it2).P) {
            JSONObject jSONObject2 = optJSONArray2.getJSONObject(((AbstractC7704ty0) it2).a());
            arrayList2.add(new C0108Ba1(jSONObject2.optInt("step"), jSONObject2.optLong("at"), jSONObject2.optString("tool"), jSONObject2.optString("args"), jSONObject2.optString("result"), jSONObject2.optBoolean("ok")));
        }
        return new C5360ka1(optString, optString2, optString3, arrayList, optString4, arrayList2, jSONObject.optString("report"), jSONObject.optLong("startedAt"), jSONObject.has("endedAt") ? Long.valueOf(jSONObject.optLong("endedAt")) : null);
    }

    public static JSONObject f(C5360ka1 c5360ka1) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", c5360ka1.a);
        jSONObject.put("task", c5360ka1.b);
        jSONObject.put("norm", c5360ka1.c);
        JSONArray jSONArray = new JSONArray();
        Iterator it = c5360ka1.d.iterator();
        while (it.hasNext()) {
            jSONArray.put((String) it.next());
        }
        jSONObject.put("plan", jSONArray);
        jSONObject.put("status", c5360ka1.e);
        JSONArray jSONArray2 = new JSONArray();
        for (C0108Ba1 c0108Ba1 : c5360ka1.f) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("step", c0108Ba1.a);
            jSONObject2.put("tool", c0108Ba1.b);
            jSONObject2.put("args", c0108Ba1.c);
            jSONObject2.put("ok", c0108Ba1.d);
            jSONObject2.put("result", c0108Ba1.e);
            jSONObject2.put("at", c0108Ba1.f);
            jSONArray2.put(jSONObject2);
        }
        jSONObject.put("steps", jSONArray2);
        jSONObject.put("report", c5360ka1.g);
        jSONObject.put("startedAt", c5360ka1.h);
        Long l2 = c5360ka1.i;
        if (l2 != null) {
            jSONObject.put("endedAt", l2.longValue());
        }
        return jSONObject;
    }

    public static String g(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        StringBuilder sb = new StringBuilder();
        int length = lowerCase.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = lowerCase.charAt(i2);
            if (Character.isLetterOrDigit(charAt) || AbstractC5857mZ2.c(charAt)) {
                sb.append(charAt);
            }
        }
        List p = AbstractC8195vw.p("\\s+", 0, sb.toString());
        ArrayList arrayList = new ArrayList();
        for (Object obj : p) {
            if (!AbstractC2396Xa2.p((String) obj)) {
                arrayList.add(obj);
            }
        }
        return SK.R(arrayList, " ", null, null, null, 62);
    }

    public static boolean i(String str, String str2) {
        if (str.equals(str2)) {
            return !AbstractC2396Xa2.p(str);
        }
        List d0 = AbstractC1564Pa2.d0(str, new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            if (!AbstractC2396Xa2.p((String) obj)) {
                arrayList.add(obj);
            }
        }
        Set t0 = SK.t0(arrayList);
        List d02 = AbstractC1564Pa2.d0(str2, new char[]{' '}, 0, 6);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : d02) {
            if (!AbstractC2396Xa2.p((String) obj2)) {
                arrayList2.add(obj2);
            }
        }
        Set t02 = SK.t0(arrayList2);
        if (t0.isEmpty() || t02.isEmpty()) {
            return false;
        }
        Set set = t0;
        Set set2 = t02;
        Set s0 = SK.s0(set);
        s0.retainAll(set2 instanceof Collection ? set2 : SK.q0(set2));
        double size = s0.size();
        Set s02 = SK.s0(set);
        YK.w(set2, s02);
        return size / ((double) s02.size()) >= 0.8d;
    }

    public static JSONObject n(YJ1 yj1) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", yj1.a);
        jSONObject.put("topic", yj1.b);
        jSONObject.put("status", yj1.c);
        jSONObject.put("questions", new JSONArray((Collection) yj1.d));
        JSONArray jSONArray = new JSONArray();
        for (C3609db0 c3609db0 : yj1.e) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("question", c3609db0.a);
            jSONObject2.put("summary", c3609db0.b);
            jSONObject2.put("sources", new JSONArray((Collection) c3609db0.c));
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("findings", jSONArray);
        jSONObject.put("report", yj1.f);
        jSONObject.put("startedAt", yj1.g);
        Long l2 = yj1.h;
        if (l2 != null) {
            jSONObject.put("endedAt", l2.longValue());
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.ArrayList] */
    public static YJ1 o(JSONObject jSONObject) {
        ?? r8;
        try {
            String string = jSONObject.getString("id");
            String optString = jSONObject.optString("topic");
            String optString2 = jSONObject.optString("status", "failed");
            List p = p(jSONObject.optJSONArray("questions"));
            JSONArray optJSONArray = jSONObject.optJSONArray("findings");
            if (optJSONArray != null) {
                C9204zy0 v = BU2.v(0, optJSONArray.length());
                r8 = new ArrayList();
                C8954yy0 it = v.iterator();
                while (it.P) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(it.a());
                    C3609db0 c3609db0 = optJSONObject != null ? new C3609db0(optJSONObject.optString("question"), optJSONObject.optString("summary"), p(optJSONObject.optJSONArray("sources"))) : null;
                    if (c3609db0 != null) {
                        r8.add(c3609db0);
                    }
                }
            } else {
                r8 = H30.N;
            }
            return new YJ1(string, optString, optString2, p, r8, jSONObject.optString("report"), jSONObject.optLong("startedAt"), jSONObject.has("endedAt") ? Long.valueOf(jSONObject.optLong("endedAt")) : null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static List p(JSONArray jSONArray) {
        if (jSONArray == null) {
            return H30.N;
        }
        C9204zy0 v = BU2.v(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(UK.t(v, 10));
        Iterator it = v.iterator();
        while (((C8954yy0) it).P) {
            arrayList.add(jSONArray.optString(((AbstractC7704ty0) it).a()));
        }
        return arrayList;
    }

    public synchronized void a(String str, C3609db0 c3609db0) {
        YJ1 yj1 = (YJ1) this.d.getValue();
        if (yj1 != null && TX2.b(yj1.a, str)) {
            M92 m92 = this.d;
            YJ1 a = YJ1.a(yj1, null, null, SK.e0(c3609db0, yj1.e), null, null, 239);
            m92.getClass();
            m92.j(null, a);
            h();
        }
    }

    public synchronized void b(String str, C0108Ba1 c0108Ba1) {
        C5360ka1 c5360ka1 = (C5360ka1) this.d.getValue();
        if (c5360ka1 == null) {
            return;
        }
        if (TX2.b(c5360ka1.a, str)) {
            M92 m92 = this.d;
            C5360ka1 a = C5360ka1.a(c5360ka1, null, null, SK.e0(c0108Ba1, c5360ka1.f), null, null, 479);
            m92.getClass();
            m92.j(null, a);
            h();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v7, types: [H30] */
    public final void c() {
        Object obj;
        YJ1 o;
        switch (this.a) {
            case 0:
                if (this.f) {
                    return;
                }
                this.f = true;
                try {
                    String str = AbstractC4084fU2.g(this.b, new C3071bS(1, 7)).a;
                    if (str == null) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject(str);
                    JSONObject optJSONObject = jSONObject.optJSONObject("current");
                    C5360ka1 e = optJSONObject != null ? e(optJSONObject) : null;
                    C5360ka1 a = e != null ? C5360ka1.a(e, null, "failed", null, "App restart me mission adhoora reh gaya.", Long.valueOf(System.currentTimeMillis()), 175) : null;
                    JSONArray optJSONArray = jSONObject.optJSONArray("recent");
                    if (optJSONArray == null) {
                        optJSONArray = new JSONArray();
                    }
                    C9204zy0 v = BU2.v(0, optJSONArray.length());
                    ArrayList arrayList = new ArrayList(UK.t(v, 10));
                    C8954yy0 it = v.iterator();
                    while (it.P) {
                        arrayList.add(e(optJSONArray.getJSONObject(it.a())));
                    }
                    M92 m92 = this.e;
                    List l0 = SK.l0(SK.d0(arrayList, TK.n(a)), 20);
                    m92.getClass();
                    m92.j(null, l0);
                    if (a != null) {
                        h();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            default:
                if (this.f) {
                    return;
                }
                this.f = true;
                try {
                    String str2 = AbstractC4084fU2.g(this.b, new C3071bS(1, 8)).a;
                    if (str2 == null) {
                        return;
                    }
                    JSONObject jSONObject2 = new JSONObject(str2);
                    M92 m922 = this.e;
                    JSONArray optJSONArray2 = jSONObject2.optJSONArray("recent");
                    if (optJSONArray2 != null) {
                        C9204zy0 v2 = BU2.v(0, optJSONArray2.length());
                        obj = new ArrayList();
                        C8954yy0 it2 = v2.iterator();
                        while (it2.P) {
                            JSONObject optJSONObject2 = optJSONArray2.optJSONObject(it2.a());
                            YJ1 o2 = optJSONObject2 != null ? o(optJSONObject2) : null;
                            if (o2 != null) {
                                obj.add(o2);
                            }
                        }
                    } else {
                        obj = H30.N;
                    }
                    m922.getClass();
                    m922.j(null, obj);
                    JSONObject optJSONObject3 = jSONObject2.optJSONObject("current");
                    if (optJSONObject3 == null || (o = o(optJSONObject3)) == null) {
                        return;
                    }
                    Object l02 = SK.l0(SK.d0((Iterable) m922.getValue(), Collections.singletonList(YJ1.a(o, "failed", null, null, null, null, 251))), 10);
                    m922.getClass();
                    m922.j(null, l02);
                    return;
                } catch (Exception unused2) {
                    return;
                }
        }
    }

    public final synchronized void d(String str, String str2, String str3) {
        int i2 = this.a;
        synchronized (this) {
            switch (i2) {
                case 0:
                    C5360ka1 c5360ka1 = (C5360ka1) this.d.getValue();
                    if (c5360ka1 == null) {
                        return;
                    }
                    if (TX2.b(c5360ka1.a, str)) {
                        C5360ka1 a = C5360ka1.a(c5360ka1, null, str2, null, str3, Long.valueOf(System.currentTimeMillis()), 175);
                        this.d.i(null);
                        M92 m92 = this.e;
                        List l0 = SK.l0(SK.d0((Iterable) this.e.getValue(), Collections.singletonList(a)), 20);
                        m92.getClass();
                        m92.j(null, l0);
                        h();
                        return;
                    }
                    return;
                default:
                    YJ1 yj1 = (YJ1) this.d.getValue();
                    if (yj1 == null) {
                        return;
                    }
                    if (TX2.b(yj1.a, str)) {
                        YJ1 a2 = YJ1.a(yj1, str2, null, null, str3, Long.valueOf(System.currentTimeMillis()), 91);
                        this.d.i(null);
                        M92 m922 = this.e;
                        List l02 = SK.l0(SK.d0((Iterable) this.e.getValue(), Collections.singletonList(a2)), 10);
                        m922.getClass();
                        m922.j(null, l02);
                        h();
                        return;
                    }
                    return;
            }
        }
    }

    public final void h() {
        switch (this.a) {
            case 0:
                JSONObject jSONObject = new JSONObject();
                C5360ka1 c5360ka1 = (C5360ka1) this.d.getValue();
                if (c5360ka1 != null) {
                    jSONObject.put("current", f(c5360ka1));
                }
                JSONArray jSONArray = new JSONArray();
                Iterator it = ((Iterable) this.e.getValue()).iterator();
                while (it.hasNext()) {
                    jSONArray.put(f((C5360ka1) it.next()));
                }
                jSONObject.put("recent", jSONArray);
                String jSONObject2 = jSONObject.toString();
                this.h++;
                KX2.d(this.c, null, 0, new C0524Fa1(this, this.h, jSONObject2, null), 3);
                return;
            default:
                YJ1 yj1 = (YJ1) this.d.getValue();
                List list = (List) this.e.getValue();
                JSONObject jSONObject3 = new JSONObject();
                if (yj1 != null) {
                    jSONObject3.put("current", n(yj1));
                }
                JSONArray jSONArray2 = new JSONArray();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    jSONArray2.put(n((YJ1) it2.next()));
                }
                jSONObject3.put("recent", jSONArray2);
                String jSONObject4 = jSONObject3.toString();
                this.h++;
                KX2.d(this.c, null, 0, new C5045jK1(this, this.h, jSONObject4, null), 3);
                return;
        }
    }

    public synchronized void j(String str, List list) {
        C5360ka1 c5360ka1 = (C5360ka1) this.d.getValue();
        if (c5360ka1 == null) {
            return;
        }
        if (TX2.b(c5360ka1.a, str)) {
            M92 m92 = this.d;
            C5360ka1 a = C5360ka1.a(c5360ka1, list, null, null, null, null, 503);
            m92.getClass();
            m92.j(null, a);
            h();
        }
    }

    public synchronized void k(String str, List list) {
        YJ1 yj1 = (YJ1) this.d.getValue();
        if (yj1 != null && TX2.b(yj1.a, str)) {
            M92 m92 = this.d;
            YJ1 a = YJ1.a(yj1, null, list, null, null, null, 247);
            m92.getClass();
            m92.j(null, a);
            h();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006a A[Catch: all -> 0x0022, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x000e, B:11:0x0025, B:19:0x0060, B:21:0x006a, B:23:0x0077, B:26:0x009c, B:27:0x00cb, B:29:0x00e8, B:31:0x00f2, B:32:0x0108, B:34:0x0118, B:35:0x012c, B:40:0x007e, B:41:0x0082, B:43:0x0088, B:46:0x0092, B:52:0x0097, B:53:0x009b, B:57:0x003b, B:61:0x0047, B:65:0x0053), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e8 A[Catch: all -> 0x0022, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x000e, B:11:0x0025, B:19:0x0060, B:21:0x006a, B:23:0x0077, B:26:0x009c, B:27:0x00cb, B:29:0x00e8, B:31:0x00f2, B:32:0x0108, B:34:0x0118, B:35:0x012c, B:40:0x007e, B:41:0x0082, B:43:0x0088, B:46:0x0092, B:52:0x0097, B:53:0x009b, B:57:0x003b, B:61:0x0047, B:65:0x0053), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0118 A[Catch: all -> 0x0022, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x000e, B:11:0x0025, B:19:0x0060, B:21:0x006a, B:23:0x0077, B:26:0x009c, B:27:0x00cb, B:29:0x00e8, B:31:0x00f2, B:32:0x0108, B:34:0x0118, B:35:0x012c, B:40:0x007e, B:41:0x0082, B:43:0x0088, B:46:0x0092, B:52:0x0097, B:53:0x009b, B:57:0x003b, B:61:0x0047, B:65:0x0053), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized String l() {
        String str;
        String str2;
        String R;
        String str3;
        String str4;
        c();
        C5360ka1 c5360ka1 = (C5360ka1) this.d.getValue();
        if (c5360ka1 == null && (c5360ka1 = (C5360ka1) SK.M((List) this.e.getValue())) == null) {
            return "Abhi tak koi mission chala hi nahi.";
        }
        String str5 = c5360ka1.e;
        int hashCode = str5.hashCode();
        if (hashCode == 3089282) {
            if (str5.equals("done")) {
                str = "Mission complete ho gaya";
                if (!c5360ka1.d.isEmpty()) {
                }
                R = SK.R(SK.m0(3, c5360ka1.f), "\n", null, null, C3995f81.W, 30);
                if (TX2.b(c5360ka1.e, "running")) {
                }
                str3 = "";
                String p0 = AbstractC1564Pa2.p0(60, c5360ka1.b);
                if (!AbstractC2396Xa2.p(R)) {
                }
                return str + " ('" + p0 + "')" + str2 + str4 + str3;
            }
            str = "Mission fail ho gaya tha";
            if (!c5360ka1.d.isEmpty()) {
            }
            R = SK.R(SK.m0(3, c5360ka1.f), "\n", null, null, C3995f81.W, 30);
            if (TX2.b(c5360ka1.e, "running")) {
            }
            str3 = "";
            String p02 = AbstractC1564Pa2.p0(60, c5360ka1.b);
            if (!AbstractC2396Xa2.p(R)) {
            }
            return str + " ('" + p02 + "')" + str2 + str4 + str3;
        }
        if (hashCode == 476588369) {
            if (str5.equals("cancelled")) {
                str = "Mission cancel hua tha";
                if (!c5360ka1.d.isEmpty()) {
                }
                R = SK.R(SK.m0(3, c5360ka1.f), "\n", null, null, C3995f81.W, 30);
                if (TX2.b(c5360ka1.e, "running")) {
                }
                str3 = "";
                String p022 = AbstractC1564Pa2.p0(60, c5360ka1.b);
                if (!AbstractC2396Xa2.p(R)) {
                }
                return str + " ('" + p022 + "')" + str2 + str4 + str3;
            }
            str = "Mission fail ho gaya tha";
            if (!c5360ka1.d.isEmpty()) {
            }
            R = SK.R(SK.m0(3, c5360ka1.f), "\n", null, null, C3995f81.W, 30);
            if (TX2.b(c5360ka1.e, "running")) {
            }
            str3 = "";
            String p0222 = AbstractC1564Pa2.p0(60, c5360ka1.b);
            if (!AbstractC2396Xa2.p(R)) {
            }
            return str + " ('" + p0222 + "')" + str2 + str4 + str3;
        }
        if (hashCode == 1550783935 && str5.equals("running")) {
            str = "Mission chal raha hai";
            if (!c5360ka1.d.isEmpty()) {
                str2 = ".";
            } else {
                int size = c5360ka1.d.size();
                List list = c5360ka1.f;
                int i2 = 0;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (((C0108Ba1) it.next()).d && (i2 = i2 + 1) < 0) {
                            TK.r();
                            throw null;
                        }
                    }
                }
                str2 = " — plan ke " + size + " steps, ab tak " + i2 + " tool sahi chale (" + c5360ka1.f.size() + " total).";
            }
            R = SK.R(SK.m0(3, c5360ka1.f), "\n", null, null, C3995f81.W, 30);
            if (TX2.b(c5360ka1.e, "running") && (!AbstractC2396Xa2.p(c5360ka1.g))) {
                str3 = "\nReport: " + c5360ka1.g;
            } else {
                str3 = "";
            }
            String p02222 = AbstractC1564Pa2.p0(60, c5360ka1.b);
            if (!AbstractC2396Xa2.p(R)) {
                str4 = "";
            } else {
                str4 = "\nLast steps:\n" + R;
            }
            return str + " ('" + p02222 + "')" + str2 + str4 + str3;
        }
        str = "Mission fail ho gaya tha";
        if (!c5360ka1.d.isEmpty()) {
        }
        R = SK.R(SK.m0(3, c5360ka1.f), "\n", null, null, C3995f81.W, 30);
        if (TX2.b(c5360ka1.e, "running")) {
        }
        str3 = "";
        String p022222 = AbstractC1564Pa2.p0(60, c5360ka1.b);
        if (!AbstractC2396Xa2.p(R)) {
        }
        return str + " ('" + p022222 + "')" + str2 + str4 + str3;
    }

    public synchronized String m() {
        try {
            c();
            YJ1 yj1 = (YJ1) this.d.getValue();
            if (yj1 == null) {
                YJ1 yj12 = (YJ1) SK.M((List) this.e.getValue());
                if (yj12 == null) {
                    return "Abhi koi research nahi chal rahi.";
                }
                return "Pichhli research (" + yj12.c + "): \"" + yj12.b + "\"\n" + yj12.f;
            }
            int size = yj1.e.size();
            int size2 = yj1.d.size();
            if (size2 < size) {
                size2 = size;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Research chal rahi hai: \"" + yj1.b + "\" — " + size + "/" + size2 + " sawaal ho gaye.\n");
            for (C3609db0 c3609db0 : yj1.e) {
                sb.append("• " + c3609db0.a + ": " + AbstractC1564Pa2.p0(180, c3609db0.b) + "\n");
            }
            if (size < size2) {
                sb.append("Baaki abhi chal rahe hain.");
            }
            return sb.toString();
        } catch (Throwable th) {
            throw th;
        }
    }
}
