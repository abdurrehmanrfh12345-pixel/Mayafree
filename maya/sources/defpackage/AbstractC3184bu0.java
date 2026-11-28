package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: bu0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3184bu0 {
    public static final ConcurrentHashMap.KeySetView a = ConcurrentHashMap.newKeySet();
    public static final Object b = new Object();
    public static volatile C2933au0 c;
    public static volatile boolean d;

    public static C2933au0 a(String str) {
        String str2;
        String str3;
        Object obj;
        JSONObject jSONObject = new JSONObject(str);
        if (!jSONObject.has("rows")) {
            throw new IllegalArgumentException("not an image history".toString());
        }
        ArrayList arrayList = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("rows");
        String str4 = "req";
        String str5 = "at";
        if (optJSONArray != null) {
            int length = optJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    String optString = optJSONObject.optString("loc");
                    if (optString.length() != 0) {
                        arrayList.add(new C2678Zt0(optJSONObject.optString("id"), optString, optJSONObject.optString("prompt"), optJSONObject.optString("size"), optJSONObject.optInt("w"), optJSONObject.optInt("h"), optJSONObject.optString("src", "other"), optJSONObject.optLong("at"), optJSONObject.optLong("exp"), optJSONObject.optString("rid"), optJSONObject.optString("req")));
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        JSONArray optJSONArray2 = jSONObject.optJSONArray("pending");
        if (optJSONArray2 != null) {
            int length2 = optJSONArray2.length();
            int i2 = 0;
            while (i2 < length2) {
                JSONObject optJSONObject2 = optJSONArray2.optJSONObject(i2);
                if (optJSONObject2 != null) {
                    String optString2 = optJSONObject2.optString(str4);
                    if (DI1.c.e(optString2)) {
                        String optString3 = optJSONObject2.optString("prompt");
                        String optString4 = optJSONObject2.optString("aspect");
                        String optString5 = optJSONObject2.optString("size");
                        int optInt = optJSONObject2.optInt("w");
                        int optInt2 = optJSONObject2.optInt("h");
                        long optLong = optJSONObject2.optLong(str5);
                        C2366Wt0 c2366Wt0 = EnumC2470Xt0.O;
                        str2 = str4;
                        String optString6 = optJSONObject2.optString("state");
                        c2366Wt0.getClass();
                        Iterator it = EnumC2470Xt0.S.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                str3 = str5;
                                obj = null;
                                break;
                            }
                            obj = it.next();
                            str3 = str5;
                            if (TX2.b(((EnumC2470Xt0) obj).N, optString6)) {
                                break;
                            }
                            str5 = str3;
                        }
                        EnumC2470Xt0 enumC2470Xt0 = (EnumC2470Xt0) obj;
                        arrayList2.add(new C2262Vt0(optString2, optString3, optString4, optString5, optInt, optInt2, optLong, enumC2470Xt0 == null ? EnumC2470Xt0.P : enumC2470Xt0));
                        i2++;
                        str4 = str2;
                        str5 = str3;
                    }
                }
                str2 = str4;
                str3 = str5;
                i2++;
                str4 = str2;
                str5 = str3;
            }
        }
        ArrayList arrayList3 = new ArrayList();
        JSONArray optJSONArray3 = jSONObject.optJSONArray("saved");
        if (optJSONArray3 != null) {
            int length3 = optJSONArray3.length();
            for (int i3 = 0; i3 < length3; i3++) {
                String optString7 = optJSONArray3.optString(i3);
                if (optString7.length() <= 0) {
                    optString7 = null;
                }
                if (optString7 != null) {
                    arrayList3.add(optString7);
                }
            }
        }
        return new C2933au0(arrayList, arrayList2, arrayList3);
    }

    public static void b(Context context, String str) {
        e(context, new J8(str, 21));
    }

    public static String c(C2933au0 c2933au0) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("v", 1);
        JSONArray jSONArray = new JSONArray();
        for (C2678Zt0 c2678Zt0 : c2933au0.a) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", c2678Zt0.a);
            jSONObject2.put("loc", c2678Zt0.b);
            jSONObject2.put("prompt", c2678Zt0.c);
            jSONObject2.put("size", c2678Zt0.d);
            jSONObject2.put("w", c2678Zt0.e);
            jSONObject2.put("h", c2678Zt0.f);
            jSONObject2.put("src", c2678Zt0.g);
            jSONObject2.put("at", c2678Zt0.h);
            jSONObject2.put("exp", c2678Zt0.i);
            String str = c2678Zt0.j;
            if (str.length() > 0) {
                jSONObject2.put("rid", str);
            }
            String str2 = c2678Zt0.k;
            if (str2.length() > 0) {
                jSONObject2.put("req", str2);
            }
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("rows", jSONArray);
        JSONArray jSONArray2 = new JSONArray();
        for (C2262Vt0 c2262Vt0 : c2933au0.b) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("req", c2262Vt0.a);
            jSONObject3.put("prompt", c2262Vt0.b);
            jSONObject3.put("aspect", c2262Vt0.c);
            jSONObject3.put("size", c2262Vt0.d);
            jSONObject3.put("w", c2262Vt0.e);
            jSONObject3.put("h", c2262Vt0.f);
            jSONObject3.put("at", c2262Vt0.g);
            jSONObject3.put("state", c2262Vt0.h.N);
            jSONArray2.put(jSONObject3);
        }
        jSONObject.put("pending", jSONArray2);
        JSONArray jSONArray3 = new JSONArray();
        Iterator it = c2933au0.c.iterator();
        while (it.hasNext()) {
            jSONArray3.put((String) it.next());
        }
        jSONObject.put("saved", jSONArray3);
        return jSONObject.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0038, code lost:
    
        if (r2 == null) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C2933au0 d(Context context) {
        Object rk1;
        C2933au0 c2933au0;
        C2933au0 c2933au02 = c;
        if (c2933au02 != null) {
            return c2933au02;
        }
        C1074Ki c2 = T03.c(new File(context.getApplicationContext().getFilesDir(), "image_history.json"), C7652tl0.p0);
        d = T03.d(c2);
        String str = c2.a;
        if (str != null) {
            try {
                rk1 = a(str);
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (rk1 instanceof RK1) {
                rk1 = null;
            }
            c2933au0 = (C2933au0) rk1;
        }
        c2933au0 = new C2933au0();
        c = c2933au0;
        return c2933au0;
    }

    public static void e(Context context, InterfaceC0543Ff0 interfaceC0543Ff0) {
        synchronized (b) {
            try {
                C2933au0 g = g((C2933au0) interfaceC0543Ff0.l(d(context)), System.currentTimeMillis());
                boolean z = d;
                boolean z2 = g.a.isEmpty() && g.b.isEmpty() && g.c.isEmpty();
                if ((!z || !z2) && AbstractC4084fU2.j(new File(context.getApplicationContext().getFilesDir(), "image_history.json"), c(g))) {
                    d = false;
                }
                c = g;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String f() {
        return AbstractC2396Xa2.s(UUID.randomUUID().toString(), "-", "", false);
    }

    public static C2933au0 g(C2933au0 c2933au0, long j) {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : c2933au0.a) {
            C2678Zt0 c2678Zt0 = (C2678Zt0) obj;
            if (c2678Zt0.i > j) {
                String str = c2678Zt0.a;
                if (str.length() > 0 && hashSet.add(str)) {
                    arrayList.add(obj);
                }
            }
        }
        List l0 = SK.l0(arrayList, 500);
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : c2933au0.b) {
            C2262Vt0 c2262Vt0 = (C2262Vt0) obj2;
            if (j - c2262Vt0.g < 604800000 && hashSet2.add(c2262Vt0.a)) {
                arrayList2.add(obj2);
            }
        }
        return new C2933au0(l0, arrayList2, SK.l0(SK.E(c2933au0.c), 2000));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C2574Yt0 h(List list, List list2, Collection collection, ConcurrentHashMap.KeySetView keySetView, long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2262Vt0 c2262Vt0 = (C2262Vt0) it.next();
            if (!keySetView.contains(c2262Vt0.a)) {
                long j2 = j - c2262Vt0.g;
                CI1 ci1 = null;
                String str = c2262Vt0.a;
                if (list2 != null) {
                    Iterator it2 = list2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        if (TX2.b(((CI1) next).b, str)) {
                            ci1 = next;
                            break;
                        }
                    }
                    ci1 = ci1;
                }
                if (ci1 == null) {
                    EnumC2470Xt0 enumC2470Xt0 = EnumC2470Xt0.P;
                    EnumC2470Xt0 enumC2470Xt02 = c2262Vt0.h;
                    if (enumC2470Xt02 == enumC2470Xt0 && j2 < 21600000) {
                        arrayList2.add(c2262Vt0);
                    } else if (list2 != null && (enumC2470Xt02 != EnumC2470Xt0.Q || j2 >= 3600000)) {
                        arrayList3.add(str);
                    }
                } else if (collection.contains(ci1.a)) {
                    arrayList3.add(str);
                } else {
                    arrayList.add(new C1727Qp1(c2262Vt0, ci1));
                }
            }
        }
        return new C2574Yt0(arrayList, arrayList2, arrayList3);
    }

    public static C2933au0 i(Context context) {
        C2933au0 g;
        synchronized (b) {
            g = g(d(context), System.currentTimeMillis());
        }
        return g;
    }
}
