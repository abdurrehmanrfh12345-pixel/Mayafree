package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Lt, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1221Lt {
    public static final C0767Hj0 i = new C0767Hj0(21);
    public static volatile C1221Lt j;
    public final File a;
    public final Object b = new Object();
    public boolean c;
    public volatile boolean d;
    public final M92 e;
    public final ME1 f;
    public final M92 g;
    public final ME1 h;

    public C1221Lt(Context context) {
        this.a = new File(context.getFilesDir(), "business.json");
        M92 b = AbstractC8066vP2.b(H30.N);
        this.e = b;
        this.f = new ME1(b);
        M92 b2 = AbstractC8066vP2.b(0L);
        this.g = b2;
        this.h = new ME1(b2);
    }

    public static List f(String str, JSONObject jSONObject) {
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

    public static JSONObject g(C8683xt c8683xt) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", c8683xt.a);
        jSONObject.put("name", c8683xt.b);
        jSONObject.put("type", c8683xt.c);
        jSONObject.put("location", c8683xt.d);
        jSONObject.put("audience", c8683xt.e);
        jSONObject.put("services", new JSONArray((Collection) c8683xt.f));
        jSONObject.put("usps", new JSONArray((Collection) c8683xt.g));
        jSONObject.put("tone", c8683xt.h);
        jSONObject.put("offers", new JSONArray((Collection) c8683xt.i));
        jSONObject.put("faqs", new JSONArray((Collection) c8683xt.j));
        jSONObject.put("handle", c8683xt.k);
        jSONObject.put("platforms", new JSONArray((Collection) c8683xt.l));
        jSONObject.put("pillars", new JSONArray((Collection) c8683xt.m));
        jSONObject.put("language", c8683xt.n);
        jSONObject.put("phone", c8683xt.o);
        jSONObject.put("website", c8683xt.p);
        jSONObject.put("createdAt", c8683xt.q);
        return jSONObject;
    }

    public static C8683xt h(JSONObject jSONObject) {
        String optString = jSONObject.optString("name");
        if (AbstractC2396Xa2.p(optString)) {
            return null;
        }
        return new C8683xt(jSONObject.optLong("id", 0L), optString, jSONObject.optString("type"), jSONObject.optString("location"), jSONObject.optString("audience"), f("services", jSONObject), f("usps", jSONObject), jSONObject.optString("tone"), f("offers", jSONObject), f("faqs", jSONObject), jSONObject.optString("handle"), f("platforms", jSONObject), f("pillars", jSONObject), jSONObject.optString("language"), jSONObject.optString("phone"), jSONObject.optString("website"), jSONObject.optLong("createdAt", 0L));
    }

    public final Object a(DS ds) {
        return KX2.h(AbstractC7349sY.b, new C0286Ct(this, null), ds);
    }

    public final C8683xt b() {
        Object obj;
        C8683xt c8683xt;
        synchronized (this.b) {
            try {
                d();
                Iterator it = ((Iterable) this.e.getValue()).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (((C8683xt) obj).a == ((Number) this.g.getValue()).longValue()) {
                        break;
                    }
                }
                c8683xt = (C8683xt) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c8683xt;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, CS cs) {
        C0494Et c0494Et;
        int i2;
        AbstractC0182Bt abstractC0182Bt;
        if (cs instanceof C0494Et) {
            c0494Et = (C0494Et) cs;
            int i3 = c0494Et.S;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0494Et.S = i3 - Integer.MIN_VALUE;
                Object obj = c0494Et.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c0494Et.S;
                if (i2 != 0) {
                    LX2.c(obj);
                    c0494Et.S = 1;
                    obj = KX2.h(AbstractC7349sY.b, new C0598Ft(this, null, str), c0494Et);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                abstractC0182Bt = (AbstractC0182Bt) obj;
                if (!(abstractC0182Bt instanceof C0078At)) {
                    return ((C0078At) abstractC0182Bt).a;
                }
                if (abstractC0182Bt instanceof C8933yt) {
                    return ((C8933yt) abstractC0182Bt).a;
                }
                if (TX2.b(abstractC0182Bt, C9183zt.a)) {
                    return null;
                }
                throw new RuntimeException();
            }
        }
        c0494Et = new C0494Et(this, cs);
        Object obj2 = c0494Et.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c0494Et.S;
        if (i2 != 0) {
        }
        abstractC0182Bt = (AbstractC0182Bt) obj2;
        if (!(abstractC0182Bt instanceof C0078At)) {
        }
    }

    public final void d() {
        if (this.c) {
            return;
        }
        int i2 = 1;
        this.c = true;
        try {
            C1074Ki c = T03.c(this.a, new C4514hC2(i2, 28));
            this.d = T03.d(c);
            String str = c.a;
            if (str == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            JSONArray optJSONArray = jSONObject.optJSONArray("profiles");
            if (optJSONArray == null) {
                optJSONArray = new JSONArray();
            }
            int i3 = 0;
            C9204zy0 v = BU2.v(0, optJSONArray.length());
            ArrayList arrayList = new ArrayList();
            C8954yy0 it = v.iterator();
            while (true) {
                if (!it.P) {
                    break;
                }
                JSONObject optJSONObject = optJSONArray.optJSONObject(it.a());
                C8683xt h = optJSONObject != null ? h(optJSONObject) : null;
                if (h != null) {
                    arrayList.add(h);
                }
            }
            ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Long.valueOf(((C8683xt) it2.next()).a));
            }
            List c2 = NU2.c(arrayList2);
            if (c2 == arrayList2) {
                i2 = 0;
            }
            if (i2 != 0) {
                ArrayList arrayList3 = new ArrayList(UK.t(arrayList, 10));
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    Object next = it3.next();
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        TK.s();
                        throw null;
                    }
                    arrayList3.add(C8683xt.a((C8683xt) next, ((Number) c2.get(i3)).longValue(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131070));
                    i3 = i4;
                }
                arrayList = arrayList3;
            }
            long optLong = jSONObject.optLong("activeId", 0L);
            if (!arrayList.isEmpty()) {
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    if (((C8683xt) it4.next()).a == optLong) {
                        break;
                    }
                }
            }
            C8683xt c8683xt = (C8683xt) SK.T(arrayList);
            optLong = c8683xt != null ? c8683xt.a : 0L;
            M92 m92 = this.e;
            m92.getClass();
            m92.j(null, arrayList);
            M92 m922 = this.g;
            Long valueOf = Long.valueOf(optLong);
            m922.getClass();
            m922.j(null, valueOf);
            if (i2 == 0 && optLong == jSONObject.optLong("activeId", 0L)) {
                return;
            }
            e(arrayList, optLong);
        } catch (Exception unused) {
        }
    }

    public final void e(List list, long j2) {
        this.e.i(list);
        M92 m92 = this.g;
        Long valueOf = Long.valueOf(j2);
        m92.getClass();
        m92.j(null, valueOf);
        boolean z = this.d;
        boolean isEmpty = list.isEmpty();
        if (z && isEmpty) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("activeId", j2);
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(g((C8683xt) it.next()));
            }
            jSONObject.put("profiles", jSONArray);
            AbstractC4084fU2.j(this.a, jSONObject.toString());
        } catch (Exception unused) {
        }
    }
}
