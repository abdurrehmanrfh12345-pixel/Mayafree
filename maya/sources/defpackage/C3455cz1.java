package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: cz1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3455cz1 {
    public static volatile C3455cz1 g;
    public static volatile C3455cz1 i;
    public static volatile C3455cz1 k;
    public final /* synthetic */ int a;
    public final File b;
    public final Object c;
    public List d;
    public boolean e;
    public static final C0779Hm0 f = new Object();
    public static final C3180bt0 h = new C3180bt0(11);
    public static final C1310Mp0 j = new C1310Mp0(14);

    public C3455cz1(Context context, int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.b = new File(context.getFilesDir(), "maya_reminders.json");
                this.c = new Object();
                return;
            case 2:
                this.b = new File(context.getFilesDir(), "maya_smarthome.json");
                this.c = new Object();
                return;
            default:
                this.b = new File(context.getFilesDir(), "maya_play_history.json");
                this.c = new Object();
                return;
        }
    }

    public static C8970z12 c(JSONObject jSONObject) {
        String optString = jSONObject.optString("deviceId");
        JSONArray optJSONArray = jSONObject.optJSONArray("channels");
        C5040jJ0 c5040jJ0 = new C5040jJ0();
        if (optJSONArray != null) {
            int length = optJSONArray.length();
            int i2 = 0;
            while (i2 < length) {
                JSONObject jSONObject2 = optJSONArray.getJSONObject(i2);
                c5040jJ0.add(new C8720y12(jSONObject2.optInt("ch"), optString, jSONObject2.optString("type", "relay"), jSONObject2.optString("label", ""), jSONObject2.optString("room", ""), jSONObject2.optString("lastState", "off"), jSONObject2.optBoolean("enabled", true)));
                i2++;
                optJSONArray = optJSONArray;
            }
        }
        return new C8970z12(optString, jSONObject.optString("name", ""), jSONObject.optString("customName", ""), jSONObject.optString("room", ""), jSONObject.optString("lastKnownIp", ""), jSONObject.optString("firmware", ""), jSONObject.optString("model", "esp32"), jSONObject.optString("accessKey", ""), jSONObject.optBoolean("keyRefused", false), jSONObject.optInt("protocol", 0), jSONObject.optBoolean("passwordDefault", false), jSONObject.optString("bleAddress", ""), AbstractC4716i03.e(c5040jJ0), jSONObject.has("genuine") ? Boolean.valueOf(jSONObject.optBoolean("genuine")) : null, jSONObject.optLong("genuineCheckedAt", 0L));
    }

    public static JSONObject d(C8970z12 c8970z12) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("deviceId", c8970z12.a);
        jSONObject.put("name", c8970z12.b);
        jSONObject.put("customName", c8970z12.c);
        jSONObject.put("room", c8970z12.d);
        jSONObject.put("lastKnownIp", c8970z12.e);
        jSONObject.put("firmware", c8970z12.f);
        jSONObject.put("model", c8970z12.g);
        jSONObject.put("accessKey", c8970z12.h);
        jSONObject.put("keyRefused", c8970z12.i);
        jSONObject.put("protocol", c8970z12.j);
        jSONObject.put("passwordDefault", c8970z12.k);
        jSONObject.put("bleAddress", c8970z12.l);
        Boolean bool = c8970z12.n;
        if (bool != null) {
            jSONObject.put("genuine", bool.booleanValue());
        }
        jSONObject.put("genuineCheckedAt", c8970z12.o);
        JSONArray jSONArray = new JSONArray();
        for (C8720y12 c8720y12 : c8970z12.m) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("ch", c8720y12.b);
            jSONObject2.put("type", c8720y12.c);
            jSONObject2.put("label", c8720y12.d);
            jSONObject2.put("room", c8720y12.e);
            jSONObject2.put("lastState", c8720y12.f);
            jSONObject2.put("enabled", c8720y12.g);
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("channels", jSONArray);
        return jSONObject;
    }

    public void a(String str, String str2, String str3) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (AbstractC2396Xa2.p(obj)) {
            return;
        }
        synchronized (this.c) {
            List f2 = f();
            C5506lA1 c5506lA1 = (C5506lA1) SK.T(f2);
            if (c5506lA1 != null && AbstractC2396Xa2.o(c5506lA1.a, obj) && AbstractC2396Xa2.o(c5506lA1.b, AbstractC1564Pa2.s0(str2).toString())) {
                return;
            }
            String obj2 = AbstractC1564Pa2.s0(str2).toString();
            String obj3 = AbstractC1564Pa2.s0(str3).toString();
            if (obj3.length() == 0) {
                obj3 = "unknown";
            }
            f2.add(new C5506lA1(obj, System.currentTimeMillis(), obj2, obj3));
            while (f2.size() > 500) {
                f2.remove(0);
            }
            j(f2);
        }
    }

    public List b() {
        List q0;
        synchronized (this.c) {
            q0 = SK.q0(f());
        }
        return q0;
    }

    public C8970z12 e(String str) {
        Object obj;
        C8970z12 c8970z12;
        synchronized (this.c) {
            try {
                Iterator it = f().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (AbstractC2396Xa2.o(((C8970z12) obj).a, str)) {
                        break;
                    }
                }
                c8970z12 = (C8970z12) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c8970z12;
    }

    public final List f() {
        switch (this.a) {
            case 0:
                List list = this.d;
                List list2 = list;
                if (list == null) {
                    ArrayList arrayList = new ArrayList();
                    try {
                        C1074Ki c = T03.c(this.b, C5690lu1.c0);
                        this.e = T03.d(c);
                        String str = c.a;
                        if (str != null) {
                            JSONArray jSONArray = new JSONArray(str);
                            int length = jSONArray.length();
                            for (int i2 = 0; i2 < length; i2++) {
                                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                                arrayList.add(new C5506lA1(jSONObject.optString("title"), jSONObject.optLong("playedAt"), jSONObject.optString("artist"), jSONObject.optString("source", "unknown")));
                            }
                        }
                    } catch (Exception unused) {
                    }
                    this.d = arrayList;
                    list2 = arrayList;
                }
                return list2;
            case 1:
                List list3 = this.d;
                List list4 = list3;
                if (list3 == null) {
                    ArrayList arrayList2 = new ArrayList();
                    try {
                        C1074Ki c2 = T03.c(this.b, XD1.Z);
                        this.e = T03.d(c2);
                        String str2 = c2.a;
                        if (str2 != null) {
                            JSONArray jSONArray2 = new JSONArray(str2);
                            int length2 = jSONArray2.length();
                            for (int i3 = 0; i3 < length2; i3++) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(i3);
                                arrayList2.add(new KI1(jSONObject2.optLong("id"), jSONObject2.optLong("dueAt"), jSONObject2.optLong("repeatMinutes", 0L), jSONObject2.optString("text"), jSONObject2.optBoolean("done")));
                            }
                        }
                    } catch (Exception unused2) {
                    }
                    ArrayList arrayList3 = new ArrayList(UK.t(arrayList2, 10));
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(Long.valueOf(((KI1) it.next()).a));
                    }
                    ArrayList c3 = AbstractC6966r03.c(System.currentTimeMillis(), arrayList3);
                    boolean z = !c3.equals(arrayList3);
                    if (z) {
                        int size = arrayList2.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            if (((KI1) arrayList2.get(i4)).a != ((Number) c3.get(i4)).longValue()) {
                                arrayList2.set(i4, KI1.a((KI1) arrayList2.get(i4), ((Number) c3.get(i4)).longValue(), 0L, false, 30));
                            }
                        }
                    }
                    this.d = arrayList2;
                    list4 = arrayList2;
                    if (z) {
                        j(arrayList2);
                        list4 = arrayList2;
                    }
                }
                return list4;
            default:
                List list5 = this.d;
                List list6 = list5;
                if (list5 == null) {
                    ArrayList arrayList4 = new ArrayList();
                    try {
                        C1074Ki c4 = T03.c(this.b, RU1.X);
                        this.e = T03.d(c4);
                        String str3 = c4.a;
                        if (str3 != null) {
                            JSONArray jSONArray3 = new JSONArray(str3);
                            int length3 = jSONArray3.length();
                            for (int i5 = 0; i5 < length3; i5++) {
                                arrayList4.add(c(jSONArray3.getJSONObject(i5)));
                            }
                        }
                    } catch (Exception unused3) {
                    }
                    this.d = arrayList4;
                    list6 = arrayList4;
                }
                return list6;
        }
    }

    public void g(InterfaceC0543Ff0 interfaceC0543Ff0, String str) {
        synchronized (this.c) {
            List f2 = f();
            Iterator it = f2.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                } else if (AbstractC2396Xa2.o(((C8970z12) it.next()).a, str)) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 < 0) {
                return;
            }
            C8970z12 c8970z12 = (C8970z12) interfaceC0543Ff0.l(f2.get(i2));
            if (TX2.b(c8970z12, f2.get(i2))) {
                return;
            }
            f2.set(i2, c8970z12);
            j(f2);
        }
    }

    public List h() {
        List k0;
        synchronized (this.c) {
            try {
                List f2 = f();
                ArrayList arrayList = new ArrayList();
                for (Object obj : f2) {
                    if (!((KI1) obj).d) {
                        arrayList.add(obj);
                    }
                }
                k0 = SK.k0(arrayList, new C8403wl1(18));
            } catch (Throwable th) {
                throw th;
            }
        }
        return k0;
    }

    public void i(long j2, long j3) {
        synchronized (this.c) {
            List f2 = f();
            Iterator it = f2.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                }
                KI1 ki1 = (KI1) it.next();
                if (ki1.a == j2 && !ki1.d) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 < 0) {
                return;
            }
            if (((KI1) f2.get(i2)).c == j3) {
                return;
            }
            f2.set(i2, KI1.a((KI1) f2.get(i2), 0L, j3, false, 27));
            j(f2);
        }
    }

    public final void j(List list) {
        switch (this.a) {
            case 0:
                this.d = list;
                try {
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        C5506lA1 c5506lA1 = (C5506lA1) it.next();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("title", c5506lA1.a);
                        jSONObject.put("artist", c5506lA1.b);
                        jSONObject.put("source", c5506lA1.c);
                        jSONObject.put("playedAt", c5506lA1.d);
                        jSONArray.put(jSONObject);
                    }
                    boolean z = this.e;
                    boolean isEmpty = list.isEmpty();
                    if (z && isEmpty) {
                        return;
                    }
                    AbstractC4084fU2.j(this.b, jSONArray.toString());
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                this.d = list;
                try {
                    JSONArray jSONArray2 = new JSONArray();
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        KI1 ki1 = (KI1) it2.next();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("id", ki1.a);
                        jSONObject2.put("text", ki1.b);
                        jSONObject2.put("dueAt", ki1.c);
                        jSONObject2.put("done", ki1.d);
                        jSONObject2.put("repeatMinutes", ki1.e);
                        jSONArray2.put(jSONObject2);
                    }
                    boolean z2 = this.e;
                    boolean isEmpty2 = list.isEmpty();
                    if (z2 && isEmpty2) {
                        return;
                    }
                    AbstractC4084fU2.j(this.b, jSONArray2.toString());
                    return;
                } catch (Exception unused2) {
                    return;
                }
            default:
                this.d = list;
                try {
                    JSONArray jSONArray3 = new JSONArray();
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        jSONArray3.put(d((C8970z12) it3.next()));
                    }
                    boolean z3 = this.e;
                    boolean isEmpty3 = list.isEmpty();
                    if (!(z3 && isEmpty3) && AbstractC4084fU2.j(this.b, jSONArray3.toString()) && (!list.isEmpty())) {
                        this.e = false;
                        return;
                    }
                    return;
                } catch (Exception unused3) {
                    return;
                }
        }
    }

    public void k(C8970z12 c8970z12) {
        synchronized (this.c) {
            List f2 = f();
            YK.y(f2, new C6428or1(c8970z12, 25));
            f2.add(c8970z12);
            j(f2);
        }
    }
}
