package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: dS, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3572dS {
    public static final C7562tO2 h = new C7562tO2(25);
    public static volatile C3572dS i;
    public final File a;
    public final Object b = new Object();
    public boolean c;
    public volatile boolean d;
    public List e;
    public final M92 f;
    public final ME1 g;

    public C3572dS(Context context) {
        this.a = new File(context.getFilesDir(), "content.json");
        H30 h30 = H30.N;
        this.e = h30;
        M92 b = AbstractC8066vP2.b(h30);
        this.f = b;
        this.g = new ME1(b);
    }

    public static final List a(C3572dS c3572dS, ArrayList arrayList) {
        c3572dS.getClass();
        if (arrayList.size() <= 400) {
            return arrayList;
        }
        int size = arrayList.size() - 400;
        HashSet hashSet = new HashSet();
        for (UR ur : TK.m(UR.U, UR.Q, UR.R)) {
            if (size <= 0) {
                break;
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((C7571tR) next).n == ur) {
                    arrayList2.add(next);
                }
            }
            Iterator it2 = SK.l0(SK.k0(arrayList2, new C6108na(28)), size).iterator();
            while (it2.hasNext()) {
                hashSet.add(Long.valueOf(((C7571tR) it2.next()).a));
                size--;
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object next2 = it3.next();
            if (!hashSet.contains(Long.valueOf(((C7571tR) next2).a))) {
                arrayList3.add(next2);
            }
        }
        return arrayList3;
    }

    public static List e(String str, JSONObject jSONObject) {
        JSONArray optJSONArray = jSONObject.optJSONArray(str);
        if (optJSONArray == null) {
            return H30.N;
        }
        C9204zy0 v = BU2.v(0, optJSONArray.length());
        ArrayList arrayList = new ArrayList(UK.t(v, 10));
        Iterator it = v.iterator();
        while (((C8954yy0) it).P) {
            arrayList.add(optJSONArray.optString(((AbstractC7704ty0) it).a()));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (!AbstractC2396Xa2.p((String) next)) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C7571tR f(JSONObject jSONObject) {
        Object obj;
        Object obj2;
        Object obj3;
        H30 h30;
        String str;
        H30 h302;
        H30 h303;
        String str2;
        List list;
        H30 h304;
        C2980b50 c2980b50 = EnumC7821uR.X;
        C2957b0 j = AbstractC3637di0.j(c2980b50, c2980b50);
        while (true) {
            obj = null;
            if (!j.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = j.next();
            if (TX2.b(((EnumC7821uR) obj2).N, jSONObject.optString("kind"))) {
                break;
            }
        }
        EnumC7821uR enumC7821uR = (EnumC7821uR) obj2;
        if (enumC7821uR == null) {
            return null;
        }
        C2980b50 c2980b502 = DR.Z;
        C2957b0 j2 = AbstractC3637di0.j(c2980b502, c2980b502);
        while (true) {
            if (!j2.hasNext()) {
                obj3 = null;
                break;
            }
            obj3 = j2.next();
            if (TX2.b(((DR) obj3).N, jSONObject.optString("platform"))) {
                break;
            }
        }
        DR dr = (DR) obj3;
        if (dr == null) {
            return null;
        }
        C2980b50 c2980b503 = UR.W;
        C2957b0 j3 = AbstractC3637di0.j(c2980b503, c2980b503);
        while (true) {
            if (!j3.hasNext()) {
                break;
            }
            Object next = j3.next();
            if (TX2.b(((UR) next).N, jSONObject.optString("status"))) {
                obj = next;
                break;
            }
        }
        UR ur = (UR) obj;
        UR ur2 = ur == null ? UR.Q : ur;
        long optLong = jSONObject.optLong("id", 0L);
        long optLong2 = jSONObject.optLong("businessId", 0L);
        String optString = jSONObject.optString("title");
        String optString2 = jSONObject.optString("hook");
        String optString3 = jSONObject.optString("caption");
        String optString4 = jSONObject.optString("cta");
        String optString5 = jSONObject.optString("body");
        String optString6 = jSONObject.optString("pillar");
        List e = e("hashtags", jSONObject);
        JSONArray optJSONArray = jSONObject.optJSONArray("slides");
        H30 h305 = H30.N;
        if (optJSONArray != null) {
            C9204zy0 v = BU2.v(0, optJSONArray.length());
            ArrayList arrayList = new ArrayList();
            C8954yy0 it = v.iterator();
            h30 = h305;
            while (it.P) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(it.a());
                if (optJSONObject != null) {
                    arrayList.add(optJSONObject);
                }
            }
            ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                JSONObject jSONObject2 = (JSONObject) it2.next();
                arrayList2.add(new P02(jSONObject2.optString("h"), jSONObject2.optString("b")));
                it2 = it2;
                optString4 = optString4;
            }
            str = optString4;
            h302 = arrayList2;
        } else {
            h30 = h305;
            str = optString4;
            h302 = h30;
        }
        JSONArray optJSONArray2 = jSONObject.optJSONArray("scenes");
        if (optJSONArray2 != null) {
            C9204zy0 v2 = BU2.v(0, optJSONArray2.length());
            ArrayList arrayList3 = new ArrayList();
            C8954yy0 it3 = v2.iterator();
            while (it3.P) {
                JSONObject optJSONObject2 = optJSONArray2.optJSONObject(it3.a());
                if (optJSONObject2 != null) {
                    arrayList3.add(optJSONObject2);
                }
            }
            ArrayList arrayList4 = new ArrayList(UK.t(arrayList3, 10));
            Iterator it4 = arrayList3.iterator();
            H30 h306 = h302;
            while (it4.hasNext()) {
                JSONObject jSONObject3 = (JSONObject) it4.next();
                arrayList4.add(new C2806aO1(jSONObject3.optString("t"), jSONObject3.optString("v"), jSONObject3.optString("o"), jSONObject3.optString("vo")));
                it4 = it4;
                h306 = h306;
                e = e;
                optString3 = optString3;
            }
            h303 = h306;
            str2 = optString3;
            list = e;
            h304 = arrayList4;
        } else {
            h303 = h302;
            str2 = optString3;
            list = e;
            h304 = h30;
        }
        return new C7571tR(optLong, optLong2, enumC7821uR, dr, optString, optString2, str2, list, str, optString5, h303, h304, optString6, ur2, jSONObject.optLong("plannedAt", 0L), jSONObject.optLong("createdAt", 0L), jSONObject.optLong("updatedAt", 0L), jSONObject.optLong("publishedAt", 0L), jSONObject.optLong("notifiedAt", 0L), e("images", jSONObject));
    }

    public static JSONObject g(C7571tR c7571tR) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", c7571tR.a);
        jSONObject.put("businessId", c7571tR.b);
        jSONObject.put("kind", c7571tR.c.N);
        jSONObject.put("platform", c7571tR.d.N);
        jSONObject.put("status", c7571tR.n.N);
        jSONObject.put("title", c7571tR.e);
        jSONObject.put("hook", c7571tR.f);
        jSONObject.put("caption", c7571tR.g);
        jSONObject.put("cta", c7571tR.i);
        jSONObject.put("body", c7571tR.j);
        jSONObject.put("pillar", c7571tR.m);
        jSONObject.put("hashtags", new JSONArray((Collection) c7571tR.h));
        JSONArray jSONArray = new JSONArray();
        for (P02 p02 : c7571tR.k) {
            jSONArray.put(new JSONObject().put("h", p02.a).put("b", p02.b));
        }
        jSONObject.put("slides", jSONArray);
        JSONArray jSONArray2 = new JSONArray();
        for (C2806aO1 c2806aO1 : c7571tR.l) {
            jSONArray2.put(new JSONObject().put("t", c2806aO1.a).put("v", c2806aO1.b).put("o", c2806aO1.c).put("vo", c2806aO1.d));
        }
        jSONObject.put("scenes", jSONArray2);
        jSONObject.put("plannedAt", c7571tR.o);
        jSONObject.put("createdAt", c7571tR.p);
        jSONObject.put("updatedAt", c7571tR.q);
        jSONObject.put("publishedAt", c7571tR.r);
        jSONObject.put("notifiedAt", c7571tR.s);
        jSONObject.put("images", new JSONArray((Collection) c7571tR.t));
        return jSONObject;
    }

    public final List b() {
        List list;
        synchronized (this.b) {
            c();
            list = (List) this.f.getValue();
        }
        return list;
    }

    public final void c() {
        if (this.c) {
            return;
        }
        this.c = true;
        try {
            C1074Ki c = T03.c(this.a, new C3071bS(1, 0));
            this.d = T03.d(c);
            String str = c.a;
            if (str == null) {
                return;
            }
            JSONArray jSONArray = new JSONArray(str);
            int i2 = 0;
            C9204zy0 v = BU2.v(0, jSONArray.length());
            ArrayList arrayList = new ArrayList();
            C8954yy0 it = v.iterator();
            while (it.P) {
                JSONObject optJSONObject = jSONArray.optJSONObject(it.a());
                if (optJSONObject != null) {
                    arrayList.add(optJSONObject);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C7571tR f = f((JSONObject) it2.next());
                if (f != null) {
                    arrayList2.add(f);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                Object next = it3.next();
                if (f((JSONObject) next) == null) {
                    arrayList3.add(next);
                }
            }
            this.e = arrayList3;
            ArrayList arrayList4 = new ArrayList(UK.t(arrayList2, 10));
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                arrayList4.add(Long.valueOf(((C7571tR) it4.next()).a));
            }
            List c2 = NU2.c(arrayList4);
            if (c2 == arrayList4) {
                M92 m92 = this.f;
                m92.getClass();
                m92.j(null, arrayList2);
                return;
            }
            ArrayList arrayList5 = new ArrayList(UK.t(arrayList2, 10));
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                Object next2 = it5.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    TK.s();
                    throw null;
                }
                arrayList5.add(C7571tR.a((C7571tR) next2, ((Number) c2.get(i2)).longValue(), null, null, null, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0L, null, 1048574));
                i2 = i3;
            }
            d(arrayList5);
        } catch (Exception unused) {
        }
    }

    public final void d(List list) {
        M92 m92 = this.f;
        m92.getClass();
        m92.j(null, list);
        boolean z = this.d;
        boolean z2 = list.isEmpty() && this.e.isEmpty();
        if (z && z2) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(g((C7571tR) it.next()));
            }
            Iterator it2 = this.e.iterator();
            while (it2.hasNext()) {
                jSONArray.put((JSONObject) it2.next());
            }
            AbstractC4084fU2.j(this.a, jSONArray.toString());
        } catch (Exception unused) {
        }
    }

    public final Object h(C7571tR c7571tR, CS cs) {
        return KX2.h(AbstractC7349sY.b, new C3321cS(this, c7571tR, null), cs);
    }

    public final boolean i(C7571tR c7571tR) {
        boolean z;
        synchronized (this.b) {
            try {
                c();
                Iterable iterable = (Iterable) this.f.getValue();
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        if (((C7571tR) it.next()).a == c7571tR.a) {
                            Iterable<C7571tR> iterable2 = (Iterable) this.f.getValue();
                            ArrayList arrayList = new ArrayList(UK.t(iterable2, 10));
                            for (C7571tR c7571tR2 : iterable2) {
                                if (c7571tR2.a == c7571tR.a) {
                                    c7571tR2 = c7571tR;
                                }
                                arrayList.add(c7571tR2);
                            }
                            d(arrayList);
                            z = true;
                        }
                    }
                }
                z = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }
}
