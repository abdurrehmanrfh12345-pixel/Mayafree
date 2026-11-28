package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Jn2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0993Jn2 {
    public static final C0779Hm0 c = new Object();
    public static final Object d = new Object();
    public static volatile C0993Jn2 e;
    public final Context a;
    public final SharedPreferences b;

    public C0993Jn2(Context context) {
        this.a = context;
        this.b = context.getSharedPreferences("maya_touch_guard", 0);
    }

    public static boolean h() {
        try {
            C2172Uw2 c2172Uw2 = C2172Uw2.a;
            if (C2172Uw2.z()) {
                return C2172Uw2.t();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean a() {
        if (!this.b.getBoolean("god_mode", false)) {
            return false;
        }
        C0161Bn2 c0161Bn2 = C0161Bn2.a;
        return h();
    }

    public final boolean b() {
        SharedPreferences sharedPreferences = this.b;
        return sharedPreferences.getBoolean("master", false) && sharedPreferences.getBoolean("armed", false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.ArrayList] */
    public final List c() {
        H30 h30;
        Object obj;
        Object rk1;
        ?? r8;
        H30 h302;
        C0889In2 c0889In2;
        H30 h303 = H30.N;
        try {
            String str = AbstractC4084fU2.g(new File(this.a.getFilesDir(), "touch_guard_incidents.json"), C3893ej2.m0).a;
            if (str == null) {
                return h303;
            }
            JSONArray jSONArray = new JSONArray(str);
            int i = 0;
            C9204zy0 v = BU2.v(0, jSONArray.length());
            ArrayList arrayList = new ArrayList();
            C8954yy0 it = v.iterator();
            while (it.P) {
                JSONObject optJSONObject = jSONArray.optJSONObject(it.a());
                if (optJSONObject == null) {
                    h30 = h303;
                    c0889In2 = null;
                } else {
                    long optLong = optJSONObject.optLong("at");
                    C0555Fi0 c0555Fi0 = EnumC0057An2.O;
                    String optString = optJSONObject.optString("trip");
                    c0555Fi0.getClass();
                    Iterator it2 = EnumC0057An2.V.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it2.next();
                        if (TX2.b(((EnumC0057An2) obj).N, optString)) {
                            break;
                        }
                    }
                    EnumC0057An2 enumC0057An2 = (EnumC0057An2) obj;
                    if (enumC0057An2 == null) {
                        enumC0057An2 = EnumC0057An2.Q;
                    }
                    int optInt = optJSONObject.optInt("strike", 1);
                    try {
                        rk1 = EnumC8912yn2.valueOf(optJSONObject.optString("stage"));
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    Object obj2 = EnumC8912yn2.P;
                    if (rk1 instanceof RK1) {
                        rk1 = obj2;
                    }
                    EnumC8912yn2 enumC8912yn2 = (EnumC8912yn2) rk1;
                    JSONArray optJSONArray = optJSONObject.optJSONArray("photos");
                    if (optJSONArray != null) {
                        C9204zy0 v2 = BU2.v(i, optJSONArray.length());
                        r8 = new ArrayList();
                        C8954yy0 it3 = v2.iterator();
                        while (it3.P) {
                            String optString2 = optJSONArray.optString(it3.a());
                            if (!(!AbstractC2396Xa2.p(optString2))) {
                                optString2 = null;
                            }
                            if (optString2 != null) {
                                r8.add(optString2);
                            }
                        }
                    } else {
                        r8 = 0;
                    }
                    H30 h304 = r8 == 0 ? h303 : r8;
                    String optString3 = optJSONObject.optString("place");
                    if (!(!AbstractC2396Xa2.p(optString3))) {
                        optString3 = null;
                    }
                    JSONArray optJSONArray2 = optJSONObject.optJSONArray("face_names");
                    if (optJSONArray2 != null) {
                        C9204zy0 v3 = BU2.v(0, optJSONArray2.length());
                        ?? arrayList2 = new ArrayList();
                        C8954yy0 it4 = v3.iterator();
                        h30 = h303;
                        while (it4.P) {
                            String optString4 = optJSONArray2.optString(it4.a());
                            if (!(!AbstractC2396Xa2.p(optString4))) {
                                optString4 = null;
                            }
                            if (optString4 != null) {
                                arrayList2.add(optString4);
                            }
                        }
                        h302 = arrayList2;
                    } else {
                        h30 = h303;
                        h302 = null;
                    }
                    i = 0;
                    c0889In2 = new C0889In2(optLong, enumC0057An2, optInt, enumC8912yn2, h304, optString3, h302 == null ? h30 : h302, optJSONObject.optInt("unknown_faces", 0));
                }
                if (c0889In2 != null) {
                    try {
                        arrayList.add(c0889In2);
                    } catch (Exception unused) {
                        return h30;
                    }
                }
                h303 = h30;
            }
            return arrayList;
        } catch (Exception unused2) {
            h30 = h303;
            return h30;
        }
    }

    public final EnumC8662xn2 d() {
        C2366Wt0 c2366Wt0 = EnumC8662xn2.P;
        Object obj = null;
        String string = this.b.getString("sensitivity", null);
        c2366Wt0.getClass();
        Iterator it = EnumC8662xn2.S.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (TX2.b(((EnumC8662xn2) next).N, string)) {
                obj = next;
                break;
            }
        }
        EnumC8662xn2 enumC8662xn2 = (EnumC8662xn2) obj;
        return enumC8662xn2 == null ? EnumC8662xn2.Q : enumC8662xn2;
    }

    public final void e(boolean z) {
        SharedPreferences.Editor putBoolean = this.b.edit().putBoolean("armed", z);
        if (z) {
            putBoolean.putLong("armed_at", System.currentTimeMillis()).putInt("strike", 0).putLong("last_trip", 0L).putInt("since_armed", 0);
        } else {
            putBoolean.remove("armed_at");
        }
        putBoolean.apply();
    }

    public final int f() {
        C0161Bn2 c0161Bn2 = C0161Bn2.a;
        return BU2.l(this.b.getInt("siren_sec", 30), 0, 120);
    }

    public final boolean g() {
        return this.b.getBoolean("stealth", false);
    }

    public final void i(List list) {
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C0889In2 c0889In2 = (C0889In2) it.next();
                JSONObject put = new JSONObject().put("at", c0889In2.a).put("trip", c0889In2.b.N).put("strike", c0889In2.c).put("stage", c0889In2.d.name());
                JSONArray jSONArray2 = new JSONArray();
                Iterator it2 = c0889In2.e.iterator();
                while (it2.hasNext()) {
                    jSONArray2.put((String) it2.next());
                }
                JSONObject put2 = put.put("photos", jSONArray2);
                String str = c0889In2.f;
                if (str == null) {
                    str = "";
                }
                JSONObject put3 = put2.put("place", str);
                JSONArray jSONArray3 = new JSONArray();
                Iterator it3 = c0889In2.g.iterator();
                while (it3.hasNext()) {
                    jSONArray3.put((String) it3.next());
                }
                jSONArray.put(put3.put("face_names", jSONArray3).put("unknown_faces", c0889In2.h));
            }
            AbstractC4084fU2.j(new File(this.a.getFilesDir(), "touch_guard_incidents.json"), jSONArray.toString());
        } catch (Exception unused) {
        }
    }
}
