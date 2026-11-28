package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: ca0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3354ca0 {
    public static final C7363sb1 e = new C7363sb1(28, 0);
    public static volatile C3354ca0 f;
    public final File a;
    public final Object b = new Object();
    public List c;
    public boolean d;

    public C3354ca0(Context context) {
        this.a = new File(context.getFilesDir(), "maya_favorites.json");
    }

    public static boolean b(String str, String str2) {
        String obj = AbstractC1564Pa2.s0(str2).toString();
        if (obj.length() == 0) {
            return false;
        }
        List p = AbstractC8195vw.p("\\s+", 0, str);
        if (p.isEmpty()) {
            return false;
        }
        Iterator it = p.iterator();
        while (it.hasNext()) {
            if (AbstractC2396Xa2.o((String) it.next(), obj)) {
                return true;
            }
        }
        return false;
    }

    public static long d(List list, long j) {
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(Long.valueOf(((V90) it.next()).a));
        }
        while (hashSet.contains(Long.valueOf(j))) {
            j++;
        }
        return j;
    }

    public static boolean e(String str, String str2) {
        String q0 = AbstractC1564Pa2.q0(10, Pattern.compile("\\D").matcher(str).replaceAll(""));
        return q0.length() > 0 && q0.equals(AbstractC1564Pa2.q0(10, Pattern.compile("\\D").matcher(str2).replaceAll("")));
    }

    public final List a() {
        List k0;
        synchronized (this.b) {
            k0 = SK.k0(c(), AbstractC6467p03.a(C5501l90.S, C5501l90.T));
        }
        return k0;
    }

    public final List c() {
        List list = this.c;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        try {
            C1074Ki c = T03.c(this.a, C5501l90.V);
            this.d = T03.d(c);
            String str = c.a;
            if (str != null) {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    arrayList.add(new V90(jSONObject.optLong("id", System.currentTimeMillis() + i), jSONObject.optString("name"), jSONObject.optString("number"), jSONObject.optInt("priority", 5), jSONObject.optBoolean("isSos", true), jSONObject.optBoolean("sms", true), jSONObject.optBoolean("whatsapp", true), jSONObject.optBoolean("call", true)));
                }
            }
        } catch (Exception unused) {
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Long.valueOf(((V90) it.next()).a));
        }
        ArrayList c2 = AbstractC6966r03.c(System.currentTimeMillis(), arrayList2);
        boolean equals = true ^ c2.equals(arrayList2);
        if (equals) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (((V90) arrayList.get(i2)).a != ((Number) c2.get(i2)).longValue()) {
                    V90 v90 = (V90) arrayList.get(i2);
                    arrayList.set(i2, new V90(((Number) c2.get(i2)).longValue(), v90.b, v90.c, v90.d, v90.e, v90.f, v90.g, v90.h));
                }
            }
        }
        this.c = arrayList;
        if (equals) {
            f(arrayList);
        }
        return arrayList;
    }

    public final void f(List list) {
        this.c = list;
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                V90 v90 = (V90) it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", v90.a);
                jSONObject.put("name", v90.b);
                jSONObject.put("number", v90.c);
                jSONObject.put("priority", v90.d);
                jSONObject.put("isSos", v90.e);
                jSONObject.put("sms", v90.f);
                jSONObject.put("whatsapp", v90.g);
                jSONObject.put("call", v90.h);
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

    public final List g() {
        List k0;
        synchronized (this.b) {
            try {
                List c = c();
                ArrayList arrayList = new ArrayList();
                for (Object obj : c) {
                    if (((V90) obj).e && (!AbstractC2396Xa2.p(r5.c))) {
                        arrayList.add(obj);
                    }
                }
                k0 = SK.k0(arrayList, AbstractC6467p03.a(C5501l90.X, C5501l90.Y));
            } catch (Throwable th) {
                throw th;
            }
        }
        return k0;
    }

    public final V90 h(String str, String str2, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        V90 v90;
        synchronized (this.b) {
            try {
                List c = c();
                String obj = AbstractC1564Pa2.s0(str).toString();
                String obj2 = AbstractC1564Pa2.s0(str2).toString();
                Iterator it = c.iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i2 = -1;
                        break;
                    }
                    V90 v902 = (V90) it.next();
                    if (AbstractC2396Xa2.o(v902.b, obj) || e(v902.c, obj2)) {
                        break;
                    }
                    i2++;
                }
                int i3 = i2;
                v90 = new V90(i3 >= 0 ? ((V90) c.get(i3)).a : d(c, System.currentTimeMillis()), obj, obj2, BU2.l(i, 1, 99), z, z2, z3, z4);
                if (i3 >= 0) {
                    c.set(i3, v90);
                } else {
                    c.add(v90);
                }
                f(c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return v90;
    }
}
