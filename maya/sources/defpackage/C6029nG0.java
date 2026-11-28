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

/* renamed from: nG0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6029nG0 {
    public static final C1310Mp0 i = new C1310Mp0(2);
    public static volatile C6029nG0 j;
    public final File a;
    public final Object b = new Object();
    public boolean c;
    public volatile boolean d;
    public final M92 e;
    public final ME1 f;
    public final M92 g;
    public volatile List h;

    public C6029nG0(Context context) {
        this.a = new File(context.getFilesDir(), "leads.json");
        H30 h30 = H30.N;
        M92 b = AbstractC8066vP2.b(h30);
        this.e = b;
        this.f = new ME1(b);
        this.g = AbstractC8066vP2.b(h30);
        this.h = C5719m10.a;
    }

    public static final VF0 a(C6029nG0 c6029nG0, VF0 vf0) {
        c6029nG0.e();
        long currentTimeMillis = System.currentTimeMillis();
        Iterable iterable = (Iterable) c6029nG0.e.getValue();
        ArrayList arrayList = new ArrayList(UK.t(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((VF0) it.next()).a));
        }
        Long l = (Long) SK.U(arrayList);
        long longValue = l != null ? l.longValue() : 0L;
        long j2 = currentTimeMillis > longValue ? currentTimeMillis : longValue + 1;
        List list = C5719m10.a;
        VF0 a = VF0.a(vf0, j2, 0L, null, null, null, null, null, null, null, null, null, null, currentTimeMillis, currentTimeMillis, 0L, C5719m10.a(currentTimeMillis, 0, c6029nG0.h, currentTimeMillis), 0, 86014);
        ArrayList e0 = SK.e0(a, (Collection) c6029nG0.e.getValue());
        int size = e0.size() - 1500;
        if (size > 0) {
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = e0.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (((VF0) next).k.a()) {
                    arrayList2.add(next);
                }
            }
            Iterator it3 = SK.l0(SK.k0(arrayList2, new C4528hG0(0)), size).iterator();
            while (it3.hasNext()) {
                hashSet.add(Long.valueOf(((VF0) it3.next()).a));
                size--;
            }
            if (size > 0) {
                ArrayList arrayList3 = new ArrayList();
                Iterator it4 = e0.iterator();
                while (it4.hasNext()) {
                    Object next2 = it4.next();
                    if (!hashSet.contains(Long.valueOf(((VF0) next2).a))) {
                        arrayList3.add(next2);
                    }
                }
                Iterator it5 = SK.l0(SK.k0(arrayList3, new C4528hG0(1)), size).iterator();
                while (it5.hasNext()) {
                    hashSet.add(Long.valueOf(((VF0) it5.next()).a));
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it6 = e0.iterator();
            while (it6.hasNext()) {
                Object next3 = it6.next();
                if (!hashSet.contains(Long.valueOf(((VF0) next3).a))) {
                    arrayList4.add(next3);
                }
            }
            e0 = arrayList4;
        }
        c6029nG0.f(e0, (List) c6029nG0.g.getValue());
        return a;
    }

    public static JSONObject g(VF0 vf0) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", vf0.a);
        jSONObject.put("businessId", vf0.b);
        jSONObject.put("name", vf0.c);
        jSONObject.put("phone", vf0.d);
        jSONObject.put("email", vf0.e);
        jSONObject.put("source", vf0.f);
        jSONObject.put("service", vf0.g);
        jSONObject.put("budget", vf0.h);
        jSONObject.put("location", vf0.i);
        jSONObject.put("urgency", vf0.j);
        jSONObject.put("stage", vf0.k.N);
        JSONArray jSONArray = new JSONArray();
        for (WF0 wf0 : vf0.l) {
            jSONArray.put(new JSONObject().put("at", wf0.a).put("text", wf0.b));
        }
        jSONObject.put("notes", jSONArray);
        jSONObject.put("createdAt", vf0.m);
        jSONObject.put("updatedAt", vf0.n);
        jSONObject.put("lastContactAt", vf0.o);
        jSONObject.put("nextFollowUpAt", vf0.p);
        jSONObject.put("dripStep", vf0.q);
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static VF0 h(JSONObject jSONObject) {
        Object obj;
        String str;
        String str2;
        String str3;
        ZF0 zf0;
        H30 h30;
        String optString = jSONObject.optString("name");
        if (AbstractC2396Xa2.p(optString)) {
            return null;
        }
        long optLong = jSONObject.optLong("id");
        long optLong2 = jSONObject.optLong("businessId");
        String optString2 = jSONObject.optString("phone");
        String optString3 = jSONObject.optString("email");
        String optString4 = jSONObject.optString("source");
        String optString5 = jSONObject.optString("service");
        String optString6 = jSONObject.optString("budget");
        String optString7 = jSONObject.optString("location");
        String optString8 = jSONObject.optString("urgency");
        C2980b50 c2980b50 = ZF0.X;
        C2957b0 j2 = AbstractC3637di0.j(c2980b50, c2980b50);
        while (true) {
            if (!j2.hasNext()) {
                obj = null;
                break;
            }
            Object next = j2.next();
            C2957b0 c2957b0 = j2;
            if (TX2.b(((ZF0) next).N, jSONObject.optString("stage"))) {
                obj = next;
                break;
            }
            j2 = c2957b0;
        }
        ZF0 zf02 = (ZF0) obj;
        ZF0 zf03 = zf02 == null ? ZF0.Q : zf02;
        JSONArray optJSONArray = jSONObject.optJSONArray("notes");
        if (optJSONArray != null) {
            zf0 = zf03;
            C9204zy0 v = BU2.v(0, optJSONArray.length());
            ArrayList arrayList = new ArrayList();
            C8954yy0 it = v.iterator();
            str3 = optString8;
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
                arrayList2.add(new WF0(jSONObject2.optLong("at"), jSONObject2.optString("text")));
                it2 = it2;
                optString6 = optString6;
                optString7 = optString7;
            }
            str = optString6;
            str2 = optString7;
            h30 = arrayList2;
        } else {
            str = optString6;
            str2 = optString7;
            str3 = optString8;
            zf0 = zf03;
            h30 = H30.N;
        }
        return new VF0(optLong, optLong2, optString, optString2, optString3, optString4, optString5, str, str2, str3, zf0, h30, jSONObject.optLong("createdAt"), jSONObject.optLong("updatedAt"), jSONObject.optLong("lastContactAt"), jSONObject.optLong("nextFollowUpAt"), jSONObject.optInt("dripStep"));
    }

    public final List b() {
        List list;
        synchronized (this.b) {
            e();
            list = (List) this.e.getValue();
        }
        return list;
    }

    public final Object c(long j2, String str, DS ds) {
        return KX2.h(AbstractC7349sY.b, new C4779iG0(str, this, j2, null), ds);
    }

    public final Object d(long j2, DS ds) {
        return KX2.h(AbstractC7349sY.b, new C5028jG0(this, j2, null), ds);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0166 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x011c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e() {
        C8251w91 c8251w91;
        if (this.c) {
            return;
        }
        this.c = true;
        try {
            C1074Ki c = T03.c(this.a, new C3071bS(1, 3));
            this.d = T03.d(c);
            String str = c.a;
            if (str == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            JSONArray optJSONArray = jSONObject.optJSONArray("leads");
            if (optJSONArray == null) {
                optJSONArray = new JSONArray();
            }
            C9204zy0 v = BU2.v(0, optJSONArray.length());
            ArrayList arrayList = new ArrayList();
            C8954yy0 it = v.iterator();
            while (true) {
                if (!it.P) {
                    break;
                }
                JSONObject optJSONObject = optJSONArray.optJSONObject(it.a());
                VF0 h = optJSONObject != null ? h(optJSONObject) : null;
                if (h != null) {
                    arrayList.add(h);
                }
            }
            ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Long.valueOf(((VF0) it2.next()).a));
            }
            List c2 = NU2.c(arrayList2);
            if (c2 != arrayList2) {
                ArrayList arrayList3 = new ArrayList(UK.t(arrayList, 10));
                Iterator it3 = arrayList.iterator();
                int i2 = 0;
                while (it3.hasNext()) {
                    Object next = it3.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        TK.s();
                        throw null;
                    }
                    arrayList3.add(VF0.a((VF0) next, ((Number) c2.get(i2)).longValue(), 0L, null, null, null, null, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131070));
                    i2 = i3;
                }
                arrayList = arrayList3;
            }
            JSONArray optJSONArray2 = jSONObject.optJSONArray("templates");
            if (optJSONArray2 == null) {
                optJSONArray2 = new JSONArray();
            }
            C9204zy0 v2 = BU2.v(0, optJSONArray2.length());
            ArrayList arrayList4 = new ArrayList();
            C8954yy0 it4 = v2.iterator();
            while (it4.P) {
                JSONObject optJSONObject2 = optJSONArray2.optJSONObject(it4.a());
                if (optJSONObject2 != null) {
                    arrayList4.add(optJSONObject2);
                }
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator it5 = arrayList4.iterator();
            while (it5.hasNext()) {
                JSONObject jSONObject2 = (JSONObject) it5.next();
                String optString = jSONObject2.optString("key");
                String optString2 = jSONObject2.optString("body");
                if (!AbstractC2396Xa2.p(optString) && !AbstractC2396Xa2.p(optString2)) {
                    c8251w91 = new C8251w91(jSONObject2.optLong("id"), optString, jSONObject2.optString("title", optString), optString2, jSONObject2.optString("subject"), false, 32);
                    if (c8251w91 == null) {
                        arrayList5.add(c8251w91);
                    }
                }
                c8251w91 = null;
                if (c8251w91 == null) {
                }
            }
            JSONArray optJSONArray3 = jSONObject.optJSONArray("drip");
            if (optJSONArray3 != null) {
                C9204zy0 v3 = BU2.v(0, optJSONArray3.length());
                ArrayList arrayList6 = new ArrayList(UK.t(v3, 10));
                C8954yy0 it6 = v3.iterator();
                while (it6.P) {
                    arrayList6.add(Integer.valueOf(optJSONArray3.optInt(it6.a(), -1)));
                }
                ArrayList arrayList7 = new ArrayList();
                Iterator it7 = arrayList6.iterator();
                while (it7.hasNext()) {
                    Object next2 = it7.next();
                    int intValue = ((Number) next2).intValue();
                    if (intValue >= 0 && intValue < 91) {
                        arrayList7.add(next2);
                    }
                }
                List j0 = SK.j0(SK.E(arrayList7));
                if (!(true ^ j0.isEmpty())) {
                    j0 = null;
                }
                if (j0 != null) {
                    this.h = j0;
                }
            }
            M92 m92 = this.e;
            m92.getClass();
            m92.j(null, arrayList);
            M92 m922 = this.g;
            m922.getClass();
            m922.j(null, arrayList5);
            if (c2 != arrayList2) {
                f(arrayList, arrayList5);
            }
        } catch (Exception unused) {
        }
    }

    public final void f(List list, List list2) {
        this.e.i(list);
        this.g.i(list2);
        boolean z = this.d;
        boolean z2 = list.isEmpty() && list2.isEmpty();
        if (z && z2) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("drip", new JSONArray((Collection) this.h));
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(g((VF0) it.next()));
            }
            jSONObject.put("leads", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                C8251w91 c8251w91 = (C8251w91) it2.next();
                jSONArray2.put(new JSONObject().put("id", c8251w91.a).put("key", c8251w91.b).put("title", c8251w91.c).put("body", c8251w91.d).put("subject", c8251w91.e));
            }
            jSONObject.put("templates", jSONArray2);
            AbstractC4084fU2.j(this.a, jSONObject.toString());
        } catch (Exception unused) {
        }
    }

    public final Object i(VF0 vf0, CS cs) {
        return KX2.h(AbstractC7349sY.b, new C5779mG0(this, vf0, null), cs);
    }
}
