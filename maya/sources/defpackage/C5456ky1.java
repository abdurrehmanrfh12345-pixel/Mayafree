package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: ky1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5456ky1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int R;
    public final /* synthetic */ C0204By1 S;
    public final /* synthetic */ AbstractC4701hx1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5456ky1(int i, C0204By1 c0204By1, AbstractC4701hx1 abstractC4701hx1, CS cs) {
        super(2, cs);
        this.R = i;
        this.S = c0204By1;
        this.T = abstractC4701hx1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5456ky1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5456ky1(this.R, this.S, this.T, cs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00cd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005a A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v25, types: [java.util.Map] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C0589Fq2 c0589Fq2;
        C8356wZ2 c8356wZ2;
        Object rk1;
        MY my;
        Object obj2;
        C3299cM1 c3299cM1;
        LinkedHashMap linkedHashMap;
        C0204By1 c0204By1;
        ArrayList arrayList;
        long j;
        C0589Fq2 c0589Fq22;
        Iterator it;
        String u;
        String u2;
        C5756mA1 m;
        C2655Zn1 c2655Zn1;
        C5879mf0 c5879mf0;
        LX2.c(obj);
        int i = this.R;
        C0204By1 c0204By12 = this.S;
        int i2 = c0204By12.G;
        C0589Fq2 c0589Fq23 = C0589Fq2.a;
        if (i != i2) {
            return c0589Fq23;
        }
        AbstractC4701hx1 abstractC4701hx1 = this.T;
        if (abstractC4701hx1 instanceof C4199fx1) {
            JSONObject jSONObject = ((C4199fx1) abstractC4701hx1).a;
            List list = C2954az1.a;
            List b = C2954az1.b("friends", jSONObject);
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = b.iterator();
            while (true) {
                boolean hasNext = it2.hasNext();
                List list2 = C2954az1.a;
                if (!hasNext) {
                    break;
                }
                Object next = it2.next();
                C4628hf0 g = C2954az1.g(next instanceof JSONObject ? (JSONObject) next : null);
                if (g != null) {
                    arrayList2.add(g);
                }
            }
            List b2 = C2954az1.b("requests", jSONObject);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : b2) {
                JSONObject jSONObject2 = obj3 instanceof JSONObject ? (JSONObject) obj3 : null;
                if (jSONObject2 != null) {
                    C5756mA1 m2 = C2954az1.m(jSONObject2.opt("from"));
                    if (m2 != null) {
                        c5879mf0 = new C5879mf0(m2.a, m2.b, false);
                    } else {
                        C5756mA1 m3 = C2954az1.m(jSONObject2.opt("to"));
                        if (m3 != null) {
                            c5879mf0 = new C5879mf0(m3.a, m3.b, true);
                        } else {
                            String u3 = C2954az1.u("id", jSONObject2);
                            if (u3 != null) {
                                c5879mf0 = new C5879mf0(u3, jSONObject2.optString("name"), TX2.b(jSONObject2.optString("dir"), "out") || jSONObject2.optBoolean("outgoing", false));
                            }
                        }
                    }
                    if (c5879mf0 == null) {
                        arrayList3.add(c5879mf0);
                    }
                }
                c5879mf0 = null;
                if (c5879mf0 == null) {
                }
            }
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj4 : C2954az1.b("invites", jSONObject)) {
                JSONObject jSONObject3 = obj4 instanceof JSONObject ? (JSONObject) obj4 : null;
                if (jSONObject3 != null) {
                    if (!jSONObject3.has("to") || jSONObject3.has("from")) {
                        C7196rw0 h = C2954az1.h(jSONObject3);
                        if (h != null) {
                            arrayList4.add(h);
                        }
                    } else {
                        String u4 = C2954az1.u("invite", jSONObject3);
                        if (u4 == null || (m = C2954az1.m(jSONObject3.opt("to"))) == null) {
                            c2655Zn1 = null;
                        } else {
                            String optString = jSONObject3.optString("game");
                            String t = C2954az1.t(jSONObject3);
                            if (t == null) {
                                C0779Hm0 c0779Hm0 = EnumC0831Hz0.P;
                                t = "not_reached";
                            }
                            c2655Zn1 = new C2655Zn1(u4, m, optString, t, C2954az1.r(jSONObject3), BU2.l(jSONObject3.optInt("expires_in", 120), 0, 120));
                        }
                        if (c2655Zn1 != null) {
                            arrayList5.add(c2655Zn1);
                        }
                    }
                }
            }
            ArrayList arrayList6 = new ArrayList();
            HashMap hashMap = new HashMap();
            Iterator it3 = C2954az1.b("dm_unread", jSONObject).iterator();
            while (it3.hasNext()) {
                Object next2 = it3.next();
                JSONObject jSONObject4 = next2 instanceof JSONObject ? (JSONObject) next2 : null;
                if (jSONObject4 != null) {
                    JSONArray optJSONArray = jSONObject4.optJSONArray("messages");
                    if (optJSONArray != null) {
                        C5756mA1 m4 = C2954az1.m(jSONObject4.opt("from"));
                        if ((m4 != null && (u2 = m4.a) != null) || (u2 = C2954az1.u("from", jSONObject4)) != null) {
                            it = it3;
                            int length = optJSONArray.length();
                            c0589Fq22 = c0589Fq23;
                            int i3 = 0;
                            while (i3 < length) {
                                int i4 = length;
                                JSONObject optJSONObject = optJSONArray.optJSONObject(i3);
                                if (optJSONObject != null) {
                                    if (!optJSONObject.has("from")) {
                                        optJSONObject.put("from", u2);
                                    }
                                    LY c = C2954az1.c(optJSONObject);
                                    if (c != null) {
                                        arrayList6.add(c);
                                    }
                                }
                                i3++;
                                length = i4;
                            }
                            if (jSONObject4.has("count")) {
                                int optInt = jSONObject4.optInt("count", 0);
                                if (optInt < 0) {
                                    optInt = 0;
                                }
                                hashMap.put(u2, Integer.valueOf(optInt));
                            }
                        }
                    } else {
                        c0589Fq22 = c0589Fq23;
                        it = it3;
                        if (jSONObject4.has("text")) {
                            LY c2 = C2954az1.c(jSONObject4);
                            if (c2 != null) {
                                arrayList6.add(c2);
                            }
                        } else {
                            C5756mA1 m5 = C2954az1.m(jSONObject4.opt("from"));
                            if ((m5 != null && (u = m5.a) != null) || (u = C2954az1.u("from", jSONObject4)) != null) {
                                int optInt2 = jSONObject4.optInt("count", 0);
                                if (optInt2 < 0) {
                                    optInt2 = 0;
                                }
                                hashMap.put(u, Integer.valueOf(optInt2));
                            }
                        }
                    }
                    it3 = it;
                    c0589Fq23 = c0589Fq22;
                }
            }
            c0589Fq2 = c0589Fq23;
            C5756mA1 m6 = C2954az1.m(jSONObject.opt("me"));
            JSONObject optJSONObject2 = jSONObject.optJSONObject("room");
            C3299cM1 q = optJSONObject2 != null ? C2954az1.q(optJSONObject2) : null;
            c0204By12.F = true;
            c0204By12.H = 0;
            M92 m92 = c0204By12.b;
            C2379Ww1 c2379Ww1 = new C2379Ww1(6, 6, 0L, null);
            m92.getClass();
            m92.j(null, c2379Ww1);
            int size = arrayList2.size();
            int size2 = arrayList3.size();
            int size3 = arrayList5.size() + arrayList4.size();
            boolean z = q != null;
            StringBuilder p = AbstractC5894mj.p(size, size2, "online friends=", " requests=", " invites=");
            p.append(size3);
            p.append(" room=");
            p.append(z);
            C0204By1.S(p.toString());
            long elapsedRealtime = SystemClock.elapsedRealtime();
            C0308Cy1 c0308Cy1 = (C0308Cy1) c0204By12.d.getValue();
            C5756mA1 c5756mA1 = m6 == null ? c0308Cy1.a : m6;
            ArrayList arrayList7 = new ArrayList(UK.t(arrayList2, 10));
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                C4628hf0 c4628hf0 = (C4628hf0) it4.next();
                C4628hf0 b3 = c0308Cy1.b(c4628hf0.a);
                Iterator it5 = it4;
                if (c4628hf0.c != NB1.R || b3 == null) {
                    c0204By1 = c0204By12;
                    arrayList = arrayList4;
                    j = elapsedRealtime;
                } else {
                    j = elapsedRealtime;
                    c0204By1 = c0204By12;
                    arrayList = arrayList4;
                    c4628hf0 = new C4628hf0(c4628hf0.a, c4628hf0.b, b3.c, Math.max(c4628hf0.d, b3.d));
                }
                arrayList7.add(c4628hf0);
                c0204By12 = c0204By1;
                arrayList4 = arrayList;
                it4 = it5;
                elapsedRealtime = j;
            }
            C0204By1 c0204By13 = c0204By12;
            ArrayList arrayList8 = arrayList4;
            long j2 = elapsedRealtime;
            HashSet hashSet = new HashSet();
            ArrayList arrayList9 = new ArrayList();
            Iterator it6 = arrayList7.iterator();
            while (it6.hasNext()) {
                Object next3 = it6.next();
                if (hashSet.add(((C4628hf0) next3).a)) {
                    arrayList9.add(next3);
                }
            }
            List l0 = SK.l0(arrayList9, 250);
            HashSet hashSet2 = new HashSet();
            ArrayList arrayList10 = new ArrayList();
            Iterator it7 = arrayList3.iterator();
            while (it7.hasNext()) {
                Object next4 = it7.next();
                C5879mf0 c5879mf02 = (C5879mf0) next4;
                if (hashSet2.add(new C1727Qp1(c5879mf02.a, Boolean.valueOf(c5879mf02.c)))) {
                    arrayList10.add(next4);
                }
            }
            C0308Cy1 a = C0308Cy1.a(c0308Cy1, c5756mA1, l0, arrayList10, null, null, 24);
            Iterator it8 = SK.k0(arrayList6, AbstractC6467p03.a(C5690lu1.a0, C5690lu1.b0)).iterator();
            while (it8.hasNext()) {
                a = JS2.g(a, (LY) it8.next());
            }
            for (Map.Entry entry : hashMap.entrySet()) {
                String str = (String) entry.getKey();
                int intValue = ((Number) entry.getValue()).intValue();
                Map map = a.e;
                MY my2 = (MY) map.get(str);
                if (my2 == null) {
                    my2 = new MY(str);
                }
                MY a2 = MY.a(my2, null, Math.max(my2.c, intValue), 0L, 11);
                if (map.isEmpty()) {
                    linkedHashMap = Collections.singletonMap(str, a2);
                } else {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(map);
                    linkedHashMap2.put(str, a2);
                    linkedHashMap = linkedHashMap2;
                }
                a = C0308Cy1.a(a, null, null, null, null, linkedHashMap, 15);
            }
            c0204By13.M(a, false);
            Iterator it9 = arrayList8.iterator();
            while (true) {
                boolean hasNext2 = it9.hasNext();
                c8356wZ2 = C8356wZ2.Z;
                if (!hasNext2) {
                    break;
                }
                C7196rw0 c7196rw0 = (C7196rw0) it9.next();
                if (!((C0308Cy1) c0204By13.d.getValue()).c(c7196rw0.b.a)) {
                    C0623Fz0 c3 = c0204By13.y.c(c7196rw0.a);
                    long j3 = j2;
                    c0204By13.y.d(c7196rw0, j3);
                    if (c3 == null) {
                        c8356wZ2.K(c0204By13.a, c7196rw0);
                    }
                    j2 = j3;
                }
            }
            long j4 = j2;
            Iterator it10 = arrayList5.iterator();
            while (it10.hasNext()) {
                C2655Zn1 c2655Zn12 = (C2655Zn1) it10.next();
                C0623Fz0 c4 = c0204By13.y.c(c2655Zn12.a);
                C6502p91 c6502p91 = c0204By13.y;
                LinkedHashMap linkedHashMap3 = c6502p91.a;
                C0623Fz0 c0623Fz0 = (C0623Fz0) linkedHashMap3.get(c2655Zn12.a);
                if (c0623Fz0 != null) {
                    C0623Fz0 e = c6502p91.e(c2655Zn12.a, j4, c2655Zn12.d, c2655Zn12.e);
                    if (e != null) {
                        c0623Fz0 = e;
                    }
                } else {
                    C0779Hm0 c0779Hm02 = EnumC0831Hz0.P;
                    String str2 = c2655Zn12.d;
                    c0779Hm02.getClass();
                    EnumC0831Hz0 l = C0779Hm0.l(str2);
                    if (l == null) {
                        l = EnumC0831Hz0.S;
                    }
                    String str3 = c2655Zn12.a;
                    c0623Fz0 = new C0623Fz0(str3, str3, true, c2655Zn12.b, c2655Zn12.c, l, c2655Zn12.e, j4, (c2655Zn12.f * 1000) + j4, 512);
                    linkedHashMap3.put(str3, c0623Fz0);
                }
                if (c4 != null && !c4.f.O) {
                    c0204By13.V(c0623Fz0);
                }
            }
            c0204By13.C();
            if (q != null) {
                c0204By13.f(new C2179Uy1(q));
            }
            if (q == null && (c3299cM1 = (C3299cM1) c0204By13.h.getValue()) != null) {
                C5756mA1 c5756mA12 = ((C0308Cy1) c0204By13.d.getValue()).a;
                String str4 = c5756mA12 != null ? c5756mA12.a : null;
                if (str4 == null) {
                    str4 = "";
                }
                if (c3299cM1.e(str4)) {
                    c0204By13.h.i(null);
                    M92 m922 = c0204By13.j;
                    H30 h30 = H30.N;
                    m922.getClass();
                    m922.j(null, h30);
                } else {
                    EnumC3550dM1 enumC3550dM1 = c3299cM1.h;
                    if (enumC3550dM1 == EnumC3550dM1.P || enumC3550dM1 == EnumC3550dM1.S) {
                        M92 m923 = c0204By13.h;
                        C3299cM1 a3 = C3299cM1.a(c3299cM1, null, 0, null, EnumC3550dM1.R, "gone", false, null, null, 0, null, null, null, null, 33553791);
                        m923.getClass();
                        m923.j(null, a3);
                    }
                }
            }
            C0308Cy1 c0308Cy12 = (C0308Cy1) c0204By13.d.getValue();
            ArrayList arrayList11 = new ArrayList(UK.t(arrayList6, 10));
            Iterator it11 = arrayList6.iterator();
            while (it11.hasNext()) {
                arrayList11.add(((LY) it11.next()).a);
            }
            for (String str5 : AbstractC7835uU1.f(SK.t0(arrayList11), hashMap.keySet())) {
                if (!TX2.b(str5, c0204By13.t) && (my = (MY) c0308Cy12.e.get(str5)) != null && my.c > 0) {
                    List list3 = my.b;
                    ListIterator listIterator = list3.listIterator(list3.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = listIterator.previous();
                        if (!((LY) obj2).b) {
                            break;
                        }
                    }
                    LY ly = (LY) obj2;
                    if (ly != null) {
                        C4628hf0 b4 = c0308Cy12.b(str5);
                        c8356wZ2.L(c0204By13.a, b4 != null ? new C5756mA1(b4.a, b4.b) : new C5756mA1(str5, ""), ly.c, my.c);
                    }
                }
            }
            Context context = c0204By13.a;
            try {
                rk1 = Boolean.valueOf(context.getApplicationContext().getSharedPreferences("maya_play", 0).getBoolean("name_offered", false));
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            Object obj5 = Boolean.FALSE;
            if (rk1 instanceof RK1) {
                rk1 = obj5;
            }
            if (!((Boolean) rk1).booleanValue()) {
                String str6 = m6 != null ? m6.b : null;
                if (str6 == null || AbstractC2396Xa2.p(str6)) {
                    KX2.d(c0204By13.w, null, 0, new C2071Tx1(c0204By13, null), 3);
                } else {
                    try {
                        context.getApplicationContext().getSharedPreferences("maya_play", 0).edit().putBoolean("name_offered", true).apply();
                    } catch (Throwable unused) {
                    }
                }
            }
            AbstractC2825aT0 abstractC2825aT0 = (AbstractC2825aT0) c0204By13.n.getValue();
            YS0 ys0 = abstractC2825aT0 instanceof YS0 ? (YS0) abstractC2825aT0 : null;
            String str7 = ys0 != null ? ys0.a : null;
            if (str7 != null) {
                AbstractC2825aT0 abstractC2825aT02 = (AbstractC2825aT0) c0204By13.n.getValue();
                int i5 = abstractC2825aT02 instanceof WS0 ? ((WS0) abstractC2825aT02).c : abstractC2825aT02 instanceof YS0 ? ((YS0) abstractC2825aT02).f : 2;
                C0204By1.S("queue rejoin " + str7 + " size=" + i5);
                KX2.d(c0204By13.w, null, 0, new C3200by1(c0204By13, str7, i5, null), 3);
            }
        } else {
            c0589Fq2 = c0589Fq23;
            if (abstractC4701hx1 instanceof C3697dx1) {
                C0204By1.S("hello refused " + ((C3697dx1) abstractC4701hx1).a);
                if (TX2.b(((C3697dx1) this.T).a, "licence_required")) {
                    this.S.n("hello refused");
                    M92 m924 = this.S.b;
                    C2379Ww1 c2379Ww12 = new C2379Ww1(9, 2, 0L, ((C3697dx1) this.T).a);
                    m924.getClass();
                    m924.j(null, c2379Ww12);
                } else {
                    C0204By1 c0204By14 = this.S;
                    c0204By14.Q = null;
                    c0204By14.n("hello err");
                    this.S.G();
                }
            } else {
                C0204By1.S("hello unanswered");
                this.S.n("hello timeout");
                this.S.G();
            }
        }
        return c0589Fq2;
    }
}
