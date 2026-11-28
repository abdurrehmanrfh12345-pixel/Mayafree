package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Wn2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2344Wn2 {
    public static final C3160bo0 i = new C3160bo0(17);
    public static volatile C2344Wn2 j;
    public final File a;
    public final AS b;
    public final M92 c;
    public final ME1 d;
    public final M92 e;
    public final ME1 f;
    public volatile boolean g;
    public volatile boolean h;

    public C2344Wn2(Context context) {
        this.a = new File(context.getFilesDir(), "trade_analysis.json");
        AS a = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
        this.b = a;
        M92 b = AbstractC8066vP2.b(null);
        this.c = b;
        this.d = new ME1(b);
        M92 b2 = AbstractC8066vP2.b(H30.N);
        this.e = b2;
        this.f = new ME1(b2);
        KX2.d(a, null, 0, new C2136Un2(this, null), 3);
    }

    public static final JSONObject a(C2344Wn2 c2344Wn2, Y8 y8) {
        c2344Wn2.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", y8.a);
        jSONObject.put("kind", y8.b.N);
        jSONObject.put("symbol", y8.c);
        jSONObject.put("title", y8.d);
        jSONObject.put("status", y8.e);
        jSONObject.put("angles", new JSONArray((Collection) y8.f));
        JSONArray jSONArray = new JSONArray();
        for (C2744a9 c2744a9 : y8.g) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("angle", c2744a9.a);
            jSONObject2.put("summary", c2744a9.b);
            jSONObject2.put("sources", new JSONArray((Collection) c2744a9.c));
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("findings", jSONArray);
        jSONObject.put("report", y8.h);
        jSONObject.put("startedAt", y8.i);
        Long l = y8.j;
        if (l != null) {
            jSONObject.put("endedAt", l.longValue());
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.ArrayList] */
    public static Y8 i(JSONObject jSONObject) {
        EnumC2995b9 enumC2995b9;
        ?? r11;
        try {
            String string = jSONObject.getString("id");
            String optString = jSONObject.optString("kind");
            EnumC2995b9[] values = EnumC2995b9.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    enumC2995b9 = null;
                    break;
                }
                enumC2995b9 = values[i2];
                if (TX2.b(enumC2995b9.N, optString)) {
                    break;
                }
                i2++;
            }
            EnumC2995b9 enumC2995b92 = enumC2995b9 == null ? EnumC2995b9.P : enumC2995b9;
            String optString2 = jSONObject.optString("symbol");
            String optString3 = jSONObject.optString("title");
            String optString4 = jSONObject.optString("status", "failed");
            List j2 = j(jSONObject.optJSONArray("angles"));
            JSONArray optJSONArray = jSONObject.optJSONArray("findings");
            if (optJSONArray != null) {
                C9204zy0 v = BU2.v(0, optJSONArray.length());
                r11 = new ArrayList();
                C8954yy0 it = v.iterator();
                while (it.P) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(it.a());
                    C2744a9 c2744a9 = optJSONObject != null ? new C2744a9(optJSONObject.optString("angle"), optJSONObject.optString("summary"), j(optJSONObject.optJSONArray("sources"))) : null;
                    if (c2744a9 != null) {
                        r11.add(c2744a9);
                    }
                }
            } else {
                r11 = H30.N;
            }
            return new Y8(string, enumC2995b92, optString2, optString3, optString4, j2, r11, jSONObject.optString("report"), jSONObject.optLong("startedAt"), jSONObject.has("endedAt") ? Long.valueOf(jSONObject.optLong("endedAt")) : null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static List j(JSONArray jSONArray) {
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

    public final synchronized void b(String str, C2744a9 c2744a9) {
        Y8 y8 = (Y8) this.c.getValue();
        if (y8 != null && TX2.b(y8.a, str)) {
            M92 m92 = this.c;
            Y8 a = Y8.a(y8, null, null, SK.e0(c2744a9, y8.g), null, null, 959);
            m92.getClass();
            m92.j(null, a);
            f();
        }
    }

    public final synchronized Y8 c(EnumC2995b9 enumC2995b9, String str, String str2) {
        Y8 y8;
        d();
        String uuid = UUID.randomUUID().toString();
        H30 h30 = H30.N;
        y8 = new Y8(uuid, enumC2995b9, str, str2, "running", h30, h30, "", System.currentTimeMillis(), null);
        M92 m92 = this.c;
        m92.getClass();
        m92.j(null, y8);
        f();
        return y8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [H30] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList] */
    public final synchronized void d() {
        String str;
        Object obj;
        Y8 i2;
        try {
            if (this.g) {
                return;
            }
            this.g = true;
            try {
                C1074Ki c = T03.c(this.a, new C3071bS(1, 9));
                this.h = T03.d(c);
                str = c.a;
            } catch (Exception unused) {
            }
            if (str == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            M92 m92 = this.e;
            JSONArray optJSONArray = jSONObject.optJSONArray("recent");
            if (optJSONArray != null) {
                C9204zy0 v = BU2.v(0, optJSONArray.length());
                obj = new ArrayList();
                C8954yy0 it = v.iterator();
                while (it.P) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(it.a());
                    Y8 i3 = optJSONObject != null ? i(optJSONObject) : null;
                    if (i3 != null) {
                        obj.add(i3);
                    }
                }
            } else {
                obj = H30.N;
            }
            m92.getClass();
            m92.j(null, obj);
            JSONObject optJSONObject2 = jSONObject.optJSONObject("current");
            if (optJSONObject2 != null && (i2 = i(optJSONObject2)) != null) {
                M92 m922 = this.e;
                List l0 = SK.l0(SK.d0((Iterable) this.e.getValue(), Collections.singletonList(Y8.a(i2, "failed", null, null, null, null, 1007))), 12);
                m922.getClass();
                m922.j(null, l0);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void e(String str, String str2, String str3) {
        Y8 y8 = (Y8) this.c.getValue();
        if (y8 == null) {
            return;
        }
        if (TX2.b(y8.a, str)) {
            Y8 a = Y8.a(y8, str2, null, null, str3, Long.valueOf(System.currentTimeMillis()), 367);
            this.c.i(null);
            M92 m92 = this.e;
            List l0 = SK.l0(SK.d0((Iterable) this.e.getValue(), Collections.singletonList(a)), 12);
            m92.getClass();
            m92.j(null, l0);
            f();
        }
    }

    public final void f() {
        KX2.d(this.b, null, 0, new C2240Vn2(this, (Y8) this.c.getValue(), (List) this.e.getValue(), null), 3);
    }

    public final synchronized void g(String str, ArrayList arrayList) {
        Y8 y8 = (Y8) this.c.getValue();
        if (y8 != null && TX2.b(y8.a, str)) {
            M92 m92 = this.c;
            Y8 a = Y8.a(y8, null, arrayList, null, null, null, 991);
            m92.getClass();
            m92.j(null, a);
            f();
        }
    }

    public final String h() {
        d();
        Y8 y8 = (Y8) this.c.getValue();
        if (y8 == null) {
            Y8 y82 = (Y8) SK.M((List) this.e.getValue());
            if (y82 == null) {
                return "Abhi koi market analysis nahi chal rahi.";
            }
            return "Pichhli analysis (" + y82.e + "): \"" + y82.d + "\"\n" + y82.h;
        }
        List<C2744a9> list = y8.g;
        int size = list.size();
        int size2 = y8.f.size();
        if (size2 < size) {
            size2 = size;
        }
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder("Analysis chal rahi hai: \"");
        AbstractC6454oy.h(size, y8.d, "\" — ", "/", sb2);
        sb2.append(size2);
        sb2.append(" angle ho gaye.\n");
        sb.append(sb2.toString());
        for (C2744a9 c2744a9 : list) {
            sb.append(AT0.i("• ", c2744a9.a, ": ", AbstractC1564Pa2.p0(180, c2744a9.b), "\n"));
        }
        if (size < size2) {
            sb.append("Baaki abhi chal rahe hain.");
        }
        return sb.toString();
    }
}
