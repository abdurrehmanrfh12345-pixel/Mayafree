package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: m90, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5751m90 {
    public static volatile File i;
    public static volatile boolean k;
    public static volatile boolean l;
    public static final C5751m90 a = new Object();
    public static final List b = TK.m("boss", "family", "friend", "partner", "colleague", "other", "child");
    public static final List c = TK.m("partner", "wife", "husband", "biwi", "patni", "pati", "girlfriend", "boyfriend", "gf", "bf", "fiance", "jaan");
    public static final List d = TK.m("colleague", "office", "coworker", "co-worker", "team", "sahkarmi", "staff");
    public static final List e = TK.m("friend", "dost", "yaar", "buddy");
    public static final List f = TK.m("family", "mummy", "papa", "maa", "mom", "dad", "bhai", "behen", "sister", "brother", "relative", "rishtedar", "chacha", "mama", "nana", "nani", "dada", "dadi");
    public static final List g = TK.m("child", "kid", "kids", "son", "daughter", "beta", "beti", "bachcha", "bachchi", "baccha", "bacchi", "munna", "munni", "bitiya");
    public static final Object h = new Object();
    public static volatile List j = H30.N;

    public static C8610xa2 a(String str) {
        Object obj;
        Iterator it = j.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (TX2.b(((C8610xa2) obj).a, str)) {
                break;
            }
        }
        return (C8610xa2) obj;
    }

    public static C8610xa2 b(String str) {
        Object obj;
        Object obj2;
        String obj3 = AbstractC1564Pa2.s0(str).toString();
        Iterator it = j.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            if (AbstractC2396Xa2.o(((C8610xa2) obj2).b, obj3)) {
                break;
            }
        }
        C8610xa2 c8610xa2 = (C8610xa2) obj2;
        if (c8610xa2 != null) {
            return c8610xa2;
        }
        for (Object obj4 : j) {
            C8610xa2 c8610xa22 = (C8610xa2) obj4;
            if (AbstractC1564Pa2.x(c8610xa22.b, obj3, true) || AbstractC1564Pa2.x(obj3, c8610xa22.b, true)) {
                obj = obj4;
                break;
            }
        }
        return (C8610xa2) obj;
    }

    public static ArrayList c() {
        List list = j;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (TX2.b(((C8610xa2) obj).d, "yunet640-sfacew8-v1") && (!r3.f.isEmpty())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C8610xa2 c8610xa2 = (C8610xa2) it.next();
            arrayList2.add(new N80(c8610xa2.a, c8610xa2.b, c8610xa2.c, c8610xa2.f));
        }
        return arrayList2;
    }

    public static boolean d() {
        List<C8610xa2> list = j;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (C8610xa2 c8610xa2 : list) {
            if (TX2.b(c8610xa2.c, "boss") && TX2.b(c8610xa2.d, "yunet640-sfacew8-v1")) {
                return true;
            }
        }
        return false;
    }

    public static void e(Context context) {
        List list;
        if (k) {
            return;
        }
        synchronized (h) {
            try {
                if (k) {
                    return;
                }
                File file = new File(context.getApplicationContext().getFilesDir(), "faces/people.json");
                i = file;
                C1074Ki g2 = AbstractC4084fU2.g(file, C5501l90.P);
                l = g2.b == 4;
                String str = g2.a;
                C6001n90 o = str != null ? q13.o(str) : null;
                if (o == null || (list = o.a) == null) {
                    list = H30.N;
                }
                j = list;
                k = true;
                if (o != null && o.b) {
                    g(j);
                }
                File file2 = W5.a;
                W5.c("FACE store loaded people=" + j.size() + " source=" + AbstractC4244g8.v(g2.b));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean f() {
        List list = j;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (TX2.b(((C8610xa2) it.next()).d, "yunet640-sfacew8-v1")) {
                return false;
            }
        }
        return true;
    }

    public static void g(List list) {
        File file = i;
        if (file == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("version", 1);
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C8610xa2 c8610xa2 = (C8610xa2) it.next();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", c8610xa2.a);
            jSONObject2.put("name", c8610xa2.b);
            jSONObject2.put("role", c8610xa2.c);
            jSONObject2.put("model", c8610xa2.d);
            jSONObject2.put("created_at", c8610xa2.e);
            String str = c8610xa2.g;
            if (!AbstractC2396Xa2.p(str)) {
                jSONObject2.put("contact_name", str);
            }
            String str2 = c8610xa2.h;
            if (!AbstractC2396Xa2.p(str2)) {
                jSONObject2.put("phone", str2);
            }
            JSONArray jSONArray2 = new JSONArray();
            for (float[] fArr : c8610xa2.f) {
                JSONArray jSONArray3 = new JSONArray();
                for (float f2 : fArr) {
                    jSONArray3.put(f2);
                }
                jSONArray2.put(jSONArray3);
            }
            jSONObject2.put("prints", jSONArray2);
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("people", jSONArray);
        AbstractC4084fU2.j(file, jSONObject.toString());
    }

    public static boolean h(String str) {
        synchronized (h) {
            try {
                List list = j;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!TX2.b(((C8610xa2) obj).a, str)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.size() == j.size()) {
                    return false;
                }
                g(arrayList);
                j = arrayList;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a0 A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:4:0x0003, B:5:0x001c, B:7:0x0022, B:9:0x0031, B:12:0x0039, B:16:0x0047, B:23:0x004b, B:24:0x005b, B:26:0x0062, B:30:0x0073, B:32:0x0077, B:33:0x007e, B:35:0x0082, B:39:0x0092, B:41:0x00a0, B:46:0x00ab, B:49:0x00b4, B:56:0x0089), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ab A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:4:0x0003, B:5:0x001c, B:7:0x0022, B:9:0x0031, B:12:0x0039, B:16:0x0047, B:23:0x004b, B:24:0x005b, B:26:0x0062, B:30:0x0073, B:32:0x0077, B:33:0x007e, B:35:0x0082, B:39:0x0092, B:41:0x00a0, B:46:0x00ab, B:49:0x00b4, B:56:0x0089), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C8610xa2 i(String str, String str2, List list) {
        Object obj;
        C8610xa2 c8610xa2;
        String uuid;
        String str3;
        synchronized (h) {
            try {
                String p0 = AbstractC1564Pa2.p0(40, AbstractC1564Pa2.s0(str).toString());
                List list2 = j;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list2) {
                    C8610xa2 c8610xa22 = (C8610xa2) obj2;
                    if (!AbstractC2396Xa2.o(c8610xa22.b, p0)) {
                        if (str2.equals("boss") && TX2.b(c8610xa22.c, "boss")) {
                        }
                    }
                    arrayList.add(obj2);
                }
                List c0 = SK.c0(j, SK.t0(arrayList));
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (AbstractC2396Xa2.o(((C8610xa2) obj).b, p0)) {
                        break;
                    }
                }
                C8610xa2 c8610xa23 = (C8610xa2) obj;
                if (c8610xa23 == null) {
                    c8610xa23 = (C8610xa2) SK.M(arrayList);
                }
                if (c8610xa23 != null) {
                    uuid = c8610xa23.a;
                    if (uuid == null) {
                    }
                    String str4 = uuid;
                    long currentTimeMillis = System.currentTimeMillis();
                    List l0 = SK.l0(list, 8);
                    str3 = c8610xa23 == null ? c8610xa23.g : null;
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str5 = str3;
                    String str6 = c8610xa23 != null ? c8610xa23.h : null;
                    c8610xa2 = new C8610xa2(str4, p0, str2, "yunet640-sfacew8-v1", currentTimeMillis, l0, str5, str6 != null ? "" : str6);
                    ArrayList e0 = SK.e0(c8610xa2, c0);
                    g(e0);
                    j = e0;
                }
                uuid = UUID.randomUUID().toString();
                String str42 = uuid;
                long currentTimeMillis2 = System.currentTimeMillis();
                List l02 = SK.l0(list, 8);
                if (c8610xa23 == null) {
                }
                if (str3 == null) {
                }
                String str52 = str3;
                if (c8610xa23 != null) {
                }
                c8610xa2 = new C8610xa2(str42, p0, str2, "yunet640-sfacew8-v1", currentTimeMillis2, l02, str52, str6 != null ? "" : str6);
                ArrayList e02 = SK.e0(c8610xa2, c0);
                g(e02);
                j = e02;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c8610xa2;
    }
}
