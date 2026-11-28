package defpackage;

import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: zb2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9114zb2 {
    public static final HashMap d = new HashMap();
    public static final HashMap e = new HashMap();
    public static final AtomicLong f = new AtomicLong(0);
    public final InterfaceC0439Ef0 a;
    public final InterfaceC0439Ef0 b;
    public final InterfaceC0439Ef0 c;

    public C9114zb2(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, InterfaceC0439Ef0 interfaceC0439Ef03) {
        this.a = interfaceC0439Ef0;
        this.b = interfaceC0439Ef02;
        this.c = interfaceC0439Ef03;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.util.List] */
    public static final List a(C9114zb2 c9114zb2, int i) {
        ArrayList arrayList;
        ArrayList d0;
        ArrayList i2 = c9114zb2.i();
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = i2.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (g(n((C4363gb2) next)) <= currentTimeMillis) {
                arrayList2.add(next);
            }
        }
        boolean z = !arrayList2.isEmpty();
        ArrayList arrayList3 = arrayList2;
        if (!z) {
            arrayList3 = SK.k0(i2, new F10(c9114zb2, 9));
        }
        if (arrayList3.size() <= 1) {
            return arrayList3;
        }
        EnumC5114jb2 enumC5114jb2 = (EnumC5114jb2) c9114zb2.c.a();
        long andIncrement = f.getAndIncrement();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        for (Object obj : arrayList3) {
            if (((C4363gb2) obj).c()) {
                arrayList4.add(obj);
            } else {
                arrayList5.add(obj);
            }
        }
        if (arrayList5.size() <= 1) {
            d0 = SK.d0(arrayList5, arrayList4);
        } else {
            C0779Hm0 c0779Hm0 = EnumC5114jb2.O;
            int size = arrayList5.size();
            c0779Hm0.getClass();
            int i3 = 0;
            if (size <= 1) {
                arrayList = new ArrayList(size);
                while (i3 < size) {
                    arrayList.add(Integer.valueOf(i3));
                    i3++;
                }
            } else if (enumC5114jb2 == EnumC5114jb2.Q) {
                arrayList = new ArrayList(size);
                while (i3 < size) {
                    arrayList.add(Integer.valueOf(i3));
                    i3++;
                }
            } else {
                long j = andIncrement + i;
                ArrayList arrayList6 = new ArrayList(((size + 1) * size) / 2);
                for (int i4 = 0; i4 < size; i4++) {
                    for (int i5 = 0; i5 < size; i5++) {
                        if (size - i5 > i4) {
                            arrayList6.add(Integer.valueOf(i5));
                        }
                    }
                }
                int intValue = ((Number) arrayList6.get((int) (((j % arrayList6.size()) + arrayList6.size()) % arrayList6.size()))).intValue();
                ArrayList arrayList7 = new ArrayList(size);
                while (i3 < size) {
                    arrayList7.add(Integer.valueOf((intValue + i3) % size));
                    i3++;
                }
                arrayList = arrayList7;
            }
            ArrayList arrayList8 = new ArrayList(UK.t(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList8.add((C4363gb2) arrayList5.get(((Number) it2.next()).intValue()));
            }
            d0 = SK.d0(arrayList8, arrayList4);
        }
        return d0;
    }

    public static final void b(C9114zb2 c9114zb2, String str, long j) {
        HashMap hashMap = d;
        synchronized (hashMap) {
            hashMap.put(str, Long.valueOf(System.currentTimeMillis() + j));
        }
    }

    public static final String c(C9114zb2 c9114zb2, C4363gb2 c4363gb2) {
        c9114zb2.getClass();
        if (c4363gb2.b()) {
            String str = (String) SK.M(j(c9114zb2, c4363gb2));
            return str == null ? "gemini" : str;
        }
        boolean a = c4363gb2.a();
        String str2 = c4363gb2.e;
        return (a && AbstractC2396Xa2.p(str2)) ? "claude-haiku-4-5" : str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(C9114zb2 c9114zb2, String str, CS cs) {
        C8614xb2 c8614xb2;
        int i;
        long j;
        HashMap hashMap;
        c9114zb2.getClass();
        if (cs instanceof C8614xb2) {
            c8614xb2 = (C8614xb2) cs;
            int i2 = c8614xb2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8614xb2.T = i2 - Integer.MIN_VALUE;
                Object obj = c8614xb2.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8614xb2.T;
                if (i != 0) {
                    LX2.c(obj);
                    HashMap hashMap2 = e;
                    synchronized (hashMap2) {
                        Long l = (Long) hashMap2.get(str);
                        if (l == null) {
                            l = new Long(0L);
                        }
                        long longValue = l.longValue() + 1100;
                        long currentTimeMillis = System.currentTimeMillis();
                        j = longValue > currentTimeMillis ? longValue - currentTimeMillis : 0L;
                    }
                    if (j > 0) {
                        c8614xb2.Q = str;
                        c8614xb2.T = 1;
                        if (AbstractC4040fJ2.d(j, c8614xb2) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c8614xb2.Q;
                    LX2.c(obj);
                }
                hashMap = e;
                synchronized (hashMap) {
                    hashMap.put(str, new Long(System.currentTimeMillis()));
                }
                return C0589Fq2.a;
            }
        }
        c8614xb2 = new C8614xb2(c9114zb2, cs);
        Object obj2 = c8614xb2.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8614xb2.T;
        if (i != 0) {
        }
        hashMap = e;
        synchronized (hashMap) {
        }
    }

    public static C5365kb2 e(C9114zb2 c9114zb2, C4363gb2 c4363gb2, String str, String str2, String str3, List list, boolean z, int i) {
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            list = C7886uh0.o;
        }
        if ((i & 32) != 0) {
            z = false;
        }
        String h = c9114zb2.h(c4363gb2);
        int i2 = 8192;
        int i3 = 8192;
        if (c4363gb2.c()) {
            C3193bw1 c3193bw1 = new C3193bw1(0, str3, 8192, 57);
            return new C5365kb2(c3193bw1.a(str, str2), c3193bw1.g);
        }
        if (c4363gb2.b()) {
            if (!AbstractC2396Xa2.p(c4363gb2.e)) {
                list = SK.d0(list, Collections.singletonList(c4363gb2.e));
            }
            C7886uh0 c7886uh0 = new C7886uh0(h, list, 0, false, !z, 44);
            return new C5365kb2(c7886uh0.c(str, str2), c7886uh0.h, c7886uh0.i, c7886uh0.j, c7886uh0.k, c7886uh0.l);
        }
        if (!c4363gb2.a()) {
            C1798Rh0 c1798Rh0 = new C1798Rh0(h, c4363gb2.c, c4363gb2.e, c4363gb2.b, (Integer) i3, 32);
            return new C5365kb2(c1798Rh0.a(str, str2), c1798Rh0.a);
        }
        C1158Ld c1158Ld = new C1158Ld(i2, 8, h, c4363gb2.e);
        return new C5365kb2(c1158Ld.a(str, str2), c1158Ld.e);
    }

    public static Object f(C9114zb2 c9114zb2, String str, String str2, DS ds) {
        return KX2.h(AbstractC7349sY.b, new C7614tb2(c9114zb2, 0, new C6365ob2(c9114zb2, str, str2, null), "code", 90000L, null), ds);
    }

    public static long g(String str) {
        Long l;
        HashMap hashMap = d;
        synchronized (hashMap) {
            l = (Long) hashMap.get(str);
            if (l == null) {
                l = 0L;
            }
        }
        return l.longValue();
    }

    public static List j(C9114zb2 c9114zb2, C4363gb2 c4363gb2) {
        List list = C7886uh0.o;
        c9114zb2.getClass();
        String str = c4363gb2.e;
        return AbstractC2396Xa2.p(str) ^ true ? SK.d0(list, Collections.singletonList(str)) : list;
    }

    public static String n(C4363gb2 c4363gb2) {
        StringBuilder i = AbstractC1815Rl1.i(c4363gb2.b, "|");
        i.append(c4363gb2.c);
        i.append("|");
        i.append(c4363gb2.e);
        return i.toString();
    }

    public static Object q(C9114zb2 c9114zb2, String str, String str2, CS cs) {
        c9114zb2.getClass();
        return c9114zb2.p("text", 0, new C8114vb2(c9114zb2, str, str2, null), cs);
    }

    public static Object r(C9114zb2 c9114zb2, String str, String str2, DS ds) {
        c9114zb2.getClass();
        return KX2.h(AbstractC7349sY.b, new C7614tb2(c9114zb2, 0, new C8364wb2(c9114zb2, str, str2, null), "think", 60000L, null), ds);
    }

    public final String h(C4363gb2 c4363gb2) {
        boolean b = c4363gb2.b();
        String str = c4363gb2.d;
        return (b && AbstractC2396Xa2.p(str)) ? (String) this.b.a() : str;
    }

    public final ArrayList i() {
        List list = (List) this.a.a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C4363gb2 c4363gb2 = (C4363gb2) obj;
            if (c4363gb2.g && (c4363gb2.c() || (!AbstractC2396Xa2.p(h(c4363gb2))))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:193:0x0363, code lost:
    
        if (r34 != null) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0365, code lost:
    
        r34.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0368, code lost:
    
        r15.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x03c1, code lost:
    
        if (r34 != null) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x014b, code lost:
    
        if (defpackage.C2586Yw0.a() == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x060e, code lost:
    
        if (r8 < (r0 != null ? r0.longValue() : Long.MAX_VALUE)) goto L219;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x04b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0593  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x05c5 A[EDGE_INSN: B:146:0x05c5->B:143:0x05c5 BREAK  A[LOOP:1: B:81:0x0195->B:140:0x05b2], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0625  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0259  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC6545pK0 k(C4363gb2 c4363gb2, String str, boolean z, String str2, O60 o60, C7562tO2 c7562tO2, InterfaceC1974Sz0 interfaceC1974Sz0) {
        String g;
        EE1 ee1;
        Long valueOf;
        boolean z2;
        C1898Sg0 c1898Sg0;
        int i;
        boolean z3;
        Long l;
        ArrayList arrayList;
        C1898Sg0 c1898Sg02;
        ArrayList arrayList2;
        int C;
        C7044rK0 c7044rK0;
        long j;
        int i2;
        C1898Sg0 c1898Sg03;
        Object rk1;
        AbstractC6545pK0 d2;
        String str3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        boolean z4;
        AbstractC5387kh0 abstractC5387kh0;
        AbstractC5387kh0 abstractC5387kh02;
        String str4;
        int i3;
        boolean z5;
        String str5 = str2;
        O60 o602 = o60;
        InterfaceC1974Sz0 interfaceC1974Sz02 = interfaceC1974Sz0;
        C1898Sg0 c1898Sg04 = C1898Sg0.d;
        C0021Ae2 c0021Ae2 = C7886uh0.n;
        int a = AbstractC6329oS2.a(o602.a, 0, o602.b);
        C2210Vg0 c2210Vg0 = C6887qh0.a;
        ArrayList g2 = C6887qh0.g(str, j(this, c4363gb2));
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        AbstractC6545pK0 c6045nK0 = new C6045nK0("no model", true, false, false, null, null, 60);
        Iterator it = g2.iterator();
        Object obj = null;
        AbstractC6545pK0 abstractC6545pK0 = c6045nK0;
        C6295oK0 c6295oK0 = null;
        Long l2 = null;
        while (it.hasNext()) {
            String str6 = (String) it.next();
            if (interfaceC1974Sz02 != null && !interfaceC1974Sz0.c()) {
                return new C6045nK0("cancelled", false, false, false, null, null, 60);
            }
            long currentTimeMillis = System.currentTimeMillis();
            ArrayList arrayList7 = g2;
            C6295oK0 c6295oK02 = c6295oK0;
            int i4 = a;
            AbstractC6545pK0 abstractC6545pK02 = abstractC6545pK0;
            Long l3 = l2;
            int i5 = a;
            ArrayList arrayList8 = arrayList6;
            AbstractC4327gS2 a2 = c1898Sg04.a(i4, currentTimeMillis, str2, str6);
            if (a2 instanceof C1690Qg0) {
                C1690Qg0 c1690Qg0 = (C1690Qg0) a2;
                arrayList5.add(c1690Qg0.b);
                arrayList8.add(str6 + ":pace" + (c1690Qg0.a / 1000) + "s");
                if (c1690Qg0.b.b()) {
                    valueOf = Long.valueOf(Math.min(l3 != null ? l3.longValue() : Long.MAX_VALUE, c1690Qg0.a));
                    l2 = valueOf;
                }
                l2 = l3;
            } else if (a2 instanceof C1794Rg0) {
                C1794Rg0 c1794Rg0 = (C1794Rg0) a2;
                arrayList5.add(c1794Rg0.a);
                arrayList8.add(str6 + ":" + c1794Rg0.a.name());
                if (c1794Rg0.a.b()) {
                    valueOf = Long.valueOf(Math.min(l3 != null ? l3.longValue() : Long.MAX_VALUE, BU2.f(c1794Rg0.b - currentTimeMillis, 0L)));
                    l2 = valueOf;
                }
                l2 = l3;
            } else {
                a2.equals(C1586Pg0.a);
                C8544xK0 c8544xK0 = C8544xK0.a;
                if (!AbstractC2396Xa2.p(str)) {
                    if (!z) {
                        C5744m71 c5744m71 = C2586Yw0.a;
                    }
                    z2 = true;
                    if (z2 && C8544xK0.e.contains(str6)) {
                        arrayList3 = arrayList7;
                        abstractC6545pK0 = new C6045nK0(str6.concat(" relay allowlist me nahi (cached)"), false, true, false, null, EnumC3257cC.W, 24);
                        l = l3;
                        arrayList4 = arrayList5;
                        str4 = str5;
                        c1898Sg02 = c1898Sg04;
                        arrayList2 = arrayList8;
                    } else {
                        c1898Sg0 = C1898Sg0.d;
                        i = !AbstractC2396Xa2.u(str6, "gemini-3", false) ? 1 : 2;
                        z3 = true;
                        while (true) {
                            JSONObject jSONObject = new JSONObject();
                            if (!AbstractC2396Xa2.p(o602.a)) {
                                l = l3;
                                arrayList = arrayList5;
                                c1898Sg02 = c1898Sg04;
                            } else {
                                l = l3;
                                arrayList = arrayList5;
                                c1898Sg02 = c1898Sg04;
                                jSONObject.put("system_instruction", new JSONObject().put("parts", new JSONArray().put(new JSONObject().put("text", o602.a))));
                            }
                            arrayList2 = arrayList8;
                            jSONObject.put("contents", new JSONArray().put(AbstractC8195vw.q("role", "user").put("parts", new JSONArray().put(new JSONObject().put("text", o602.b)))));
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("maxOutputTokens", o602.c);
                            C = AbstractC8195vw.C(i);
                            if (C != 0) {
                                jSONObject2.put("thinkingConfig", new JSONObject().put("thinkingLevel", "medium").put("includeThoughts", true));
                            } else if (C == 1) {
                                jSONObject2.put("thinkingConfig", new JSONObject().put("thinkingBudget", -1).put("includeThoughts", true));
                            }
                            jSONObject.put("generationConfig", jSONObject2);
                            String jSONObject3 = jSONObject.toString();
                            long currentTimeMillis2 = System.currentTimeMillis();
                            if (!z3) {
                                synchronized (c1898Sg0.b) {
                                    C1482Og0 i6 = c1898Sg0.i(currentTimeMillis2, str5, str6);
                                    C1898Sg0.f(i6, currentTimeMillis2);
                                    i6.a.h(Long.valueOf(currentTimeMillis2));
                                }
                            }
                            c7044rK0 = new C7044rK0();
                            if (z2) {
                                j = currentTimeMillis2;
                                i2 = i;
                                c1898Sg03 = c1898Sg0;
                                try {
                                    C5744m71 c5744m712 = C2586Yw0.a;
                                    AX2 k = C2586Yw0.k(str6, jSONObject3, new C2893ak0(c7044rK0, 15));
                                    if (k instanceof C2066Tw0) {
                                        JK1 jk1 = ((C2066Tw0) k).b;
                                        BY V = interfaceC1974Sz02 != null ? interfaceC1974Sz02.V(new C2893ak0(jk1, 14)) : null;
                                        try {
                                            try {
                                                d2 = c8544xK0.a(str6, jk1.T.w(), c7562tO2, interfaceC1974Sz0, c7044rK0);
                                            } catch (Exception e2) {
                                                if (interfaceC1974Sz02 == null || interfaceC1974Sz0.c()) {
                                                    String message = e2.getMessage();
                                                    if (message == null) {
                                                        message = e2.getClass().getSimpleName();
                                                    }
                                                    d2 = new C6045nK0("stream broke: ".concat(message), true, false, false, new C3633dh0(e2.getClass().getSimpleName()), null, 44);
                                                } else {
                                                    d2 = new C6045nK0("cancelled", false, false, false, null, null, 60);
                                                }
                                            }
                                        } catch (Throwable th) {
                                            if (V != null) {
                                                V.a();
                                            }
                                            try {
                                                jk1.close();
                                            } catch (Throwable unused) {
                                            }
                                            throw th;
                                        }
                                    } else if (k instanceof C1754Qw0) {
                                        try {
                                            rk1 = new JSONObject(((C1754Qw0) k).c).optString("error");
                                        } catch (Throwable th2) {
                                            rk1 = new RK1(th2);
                                        }
                                        if (rk1 instanceof RK1) {
                                            rk1 = "";
                                        }
                                        if (TX2.b(rk1, "model_denied")) {
                                            C8544xK0.e.add(str6);
                                            d2 = new C6045nK0(str6.concat(" relay allowlist me nahi"), false, true, false, null, EnumC3257cC.W, 24);
                                        } else {
                                            d2 = C8544xK0.d(((C1754Qw0) k).b, str6, null, ((C1754Qw0) k).c);
                                        }
                                    } else if (k instanceof C1962Sw0) {
                                        d2 = new C5545lK0(AbstractC1564Pa2.s0("relay " + ((C1962Sw0) k).b + ": " + ((C1962Sw0) k).c).toString());
                                    } else if (k instanceof C2170Uw0) {
                                        d2 = new C6045nK0("relay: " + ((C2170Uw0) k).b, true, false, false, new C3633dh0(AbstractC1564Pa2.p0(60, ((C2170Uw0) k).b)), null, 44);
                                    } else {
                                        if (!k.equals(C1858Rw0.b)) {
                                            throw new RuntimeException();
                                        }
                                        d2 = new C6045nK0(str6.concat(": no relay and no key"), false, false, false, null, EnumC3257cC.V, 28);
                                    }
                                } finally {
                                }
                                c7044rK0.b();
                            }
                            IW1.g.getClass();
                            if (UU1.f(str)) {
                                OJ1 oj1 = new OJ1();
                                oj1.f("https://generativelanguage.googleapis.com/v1beta/models/" + str6 + ":streamGenerateContent?alt=sse");
                                oj1.c.p("x-goog-api-key", str);
                                Charset charset = GC.a;
                                C5744m71 c5744m713 = C8544xK0.b;
                                if (c5744m713 != null) {
                                    Charset a3 = c5744m713.a(null);
                                    if (a3 == null) {
                                        Pattern pattern = C5744m71.d;
                                        c5744m713 = AbstractC8195vw.c(c5744m713, "; charset=utf-8");
                                    } else {
                                        charset = a3;
                                    }
                                }
                                byte[] bytes = jSONObject3.getBytes(charset);
                                int length = bytes.length;
                                AbstractC1013Js2.c(bytes.length, 0, length);
                                oj1.d("POST", new RJ1(c5744m713, length, bytes, 0));
                                j = currentTimeMillis2;
                                i2 = i;
                                c1898Sg03 = c1898Sg0;
                                d2 = C8544xK0.b(oj1.a(), interfaceC1974Sz02, c7044rK0, new C5480l4(str6, c7562tO2, interfaceC1974Sz0, c7044rK0, 16));
                            } else {
                                d2 = new C6045nK0("key has whitespace", false, false, true, null, EnumC3257cC.U, 20);
                                j = currentTimeMillis2;
                                i2 = i;
                                c1898Sg03 = c1898Sg0;
                            }
                            synchronized (c7044rK0.a) {
                                str3 = c7044rK0.e;
                            }
                            if (str3 != null && ((interfaceC1974Sz02 == null || interfaceC1974Sz0.c()) && (!(d2 instanceof C5795mK0) || ((C5795mK0) d2).b))) {
                                boolean equals = str3.equals("first byte");
                                d2 = new C6045nK0(AbstractC2628Zg2.l(str6, ": too slow (", equals ? "no first word in 60s" : "not done in 300s", ")"), true, false, false, new C4636hh0(System.currentTimeMillis() - c7044rK0.b, equals), null, 44);
                            }
                            long currentTimeMillis3 = System.currentTimeMillis();
                            if (d2 instanceof C5795mK0) {
                                int i7 = ((C5795mK0) d2).c;
                                arrayList3 = arrayList7;
                                arrayList4 = arrayList;
                                z4 = true;
                                c1898Sg03.h(str2, str6, i7 > 0 ? Integer.valueOf(i7) : null, j, currentTimeMillis3);
                            } else {
                                arrayList3 = arrayList7;
                                arrayList4 = arrayList;
                                z4 = true;
                                if (d2 instanceof C6295oK0) {
                                    abstractC5387kh02 = ((C6295oK0) d2).c;
                                } else if (d2 instanceof C6045nK0) {
                                    abstractC5387kh02 = ((C6045nK0) d2).e;
                                } else {
                                    if (!(d2 instanceof C5545lK0)) {
                                        throw new RuntimeException();
                                    }
                                    abstractC5387kh0 = null;
                                    if (abstractC5387kh0 != null) {
                                        c1898Sg03.g(str2, str6, abstractC5387kh0, currentTimeMillis3);
                                        try {
                                            File file = W5.a;
                                            String a4 = abstractC5387kh0.a();
                                            long j2 = currentTimeMillis3 - j;
                                            StringBuilder sb = new StringBuilder("GEMINI fault model=");
                                            sb.append(str6);
                                            sb.append(" ");
                                            sb.append(a4);
                                            sb.append(" route=");
                                            str4 = str2;
                                            try {
                                                sb.append(str4);
                                                sb.append(" ms=");
                                                sb.append(j2);
                                                sb.append(" stream=1");
                                                W5.c(sb.toString());
                                            } catch (Throwable unused2) {
                                            }
                                        } catch (Throwable unused3) {
                                        }
                                        if (!(d2 instanceof C6045nK0)) {
                                            C6045nK0 c6045nK02 = (C6045nK0) d2;
                                            if (!AbstractC1564Pa2.x(c6045nK02.a, "thinking", z4) || !AbstractC1564Pa2.x(c6045nK02.a, "400", false)) {
                                                break;
                                            }
                                            i3 = 3;
                                            if (i2 == 3) {
                                                break;
                                            }
                                            if (i2 == z4) {
                                                i3 = 2;
                                            }
                                            str5 = str4;
                                            arrayList7 = arrayList3;
                                            arrayList5 = arrayList4;
                                            c1898Sg0 = c1898Sg03;
                                            l3 = l;
                                            c1898Sg04 = c1898Sg02;
                                            arrayList8 = arrayList2;
                                            o602 = o60;
                                            interfaceC1974Sz02 = interfaceC1974Sz0;
                                            i = i3;
                                            z3 = false;
                                        } else {
                                            break;
                                        }
                                    }
                                }
                                abstractC5387kh0 = abstractC5387kh02;
                                if (abstractC5387kh0 != null) {
                                }
                            }
                            str4 = str2;
                            if (!(d2 instanceof C6045nK0)) {
                            }
                        }
                        abstractC6545pK0 = d2;
                    }
                    if (!(abstractC6545pK0 instanceof C5795mK0) || (abstractC6545pK0 instanceof C5545lK0)) {
                        return abstractC6545pK0;
                    }
                    z5 = abstractC6545pK0 instanceof C6045nK0;
                    if (!z5 && ((C6045nK0) abstractC6545pK0).d) {
                        return abstractC6545pK0;
                    }
                    if (!(abstractC6545pK0 instanceof C6295oK0)) {
                        c6295oK0 = (C6295oK0) abstractC6545pK0;
                        EnumC3257cC enumC3257cC = c6295oK0.d;
                        if (enumC3257cC == null) {
                            enumC3257cC = EnumC3257cC.R;
                        }
                        arrayList4.add(enumC3257cC);
                        EE1 ee12 = c6295oK0.a;
                        if (!ee12.b) {
                            if (c6295oK02 != null) {
                                Long l4 = ee12.a;
                                long longValue = l4 != null ? l4.longValue() : Long.MAX_VALUE;
                                Long l5 = c6295oK02.a.a;
                            }
                            str5 = str4;
                        }
                        c6295oK0 = c6295oK02;
                        str5 = str4;
                    } else if (z5) {
                        C6045nK0 c6045nK03 = (C6045nK0) abstractC6545pK0;
                        EnumC3257cC enumC3257cC2 = c6045nK03.f;
                        if (enumC3257cC2 == null) {
                            enumC3257cC2 = c6045nK03.c ? EnumC3257cC.W : EnumC3257cC.a0;
                        }
                        arrayList4.add(enumC3257cC2);
                        if (c6045nK03.e instanceof C3382ch0) {
                            C2210Vg0 c2210Vg02 = C6887qh0.a;
                            C6887qh0.f(str);
                        }
                        str5 = str4;
                        c6295oK0 = c6295oK02;
                    } else {
                        str5 = str4;
                        c6295oK0 = c6295oK02;
                        g2 = arrayList3;
                        arrayList5 = arrayList4;
                        a = i5;
                        abstractC6545pK0 = abstractC6545pK02;
                        l2 = l;
                        c1898Sg04 = c1898Sg02;
                        arrayList6 = arrayList2;
                        obj = null;
                        o602 = o60;
                        interfaceC1974Sz02 = interfaceC1974Sz0;
                    }
                    g2 = arrayList3;
                    arrayList5 = arrayList4;
                    a = i5;
                    l2 = l;
                    c1898Sg04 = c1898Sg02;
                    arrayList6 = arrayList2;
                    obj = null;
                    o602 = o60;
                    interfaceC1974Sz02 = interfaceC1974Sz0;
                }
                z2 = false;
                if (z2) {
                }
                c1898Sg0 = C1898Sg0.d;
                i = !AbstractC2396Xa2.u(str6, "gemini-3", false) ? 1 : 2;
                z3 = true;
                while (true) {
                    JSONObject jSONObject4 = new JSONObject();
                    if (!AbstractC2396Xa2.p(o602.a)) {
                    }
                    arrayList2 = arrayList8;
                    jSONObject4.put("contents", new JSONArray().put(AbstractC8195vw.q("role", "user").put("parts", new JSONArray().put(new JSONObject().put("text", o602.b)))));
                    JSONObject jSONObject22 = new JSONObject();
                    jSONObject22.put("maxOutputTokens", o602.c);
                    C = AbstractC8195vw.C(i);
                    if (C != 0) {
                    }
                    jSONObject4.put("generationConfig", jSONObject22);
                    String jSONObject32 = jSONObject4.toString();
                    long currentTimeMillis22 = System.currentTimeMillis();
                    if (!z3) {
                    }
                    c7044rK0 = new C7044rK0();
                    if (z2) {
                    }
                    synchronized (c7044rK0.a) {
                    }
                    str5 = str4;
                    arrayList7 = arrayList3;
                    arrayList5 = arrayList4;
                    c1898Sg0 = c1898Sg03;
                    l3 = l;
                    c1898Sg04 = c1898Sg02;
                    arrayList8 = arrayList2;
                    o602 = o60;
                    interfaceC1974Sz02 = interfaceC1974Sz0;
                    i = i3;
                    z3 = false;
                }
                abstractC6545pK0 = d2;
                if (!(abstractC6545pK0 instanceof C5795mK0)) {
                    return abstractC6545pK0;
                }
                z5 = abstractC6545pK0 instanceof C6045nK0;
                if (!z5) {
                }
                if (!(abstractC6545pK0 instanceof C6295oK0)) {
                }
                g2 = arrayList3;
                arrayList5 = arrayList4;
                a = i5;
                l2 = l;
                c1898Sg04 = c1898Sg02;
                arrayList6 = arrayList2;
                obj = null;
                o602 = o60;
                interfaceC1974Sz02 = interfaceC1974Sz0;
            }
            g2 = arrayList7;
            arrayList6 = arrayList8;
            a = i5;
            c6295oK0 = c6295oK02;
            abstractC6545pK0 = abstractC6545pK02;
            obj = null;
        }
        boolean z6 = true;
        AbstractC6545pK0 abstractC6545pK03 = abstractC6545pK0;
        Long l6 = l2;
        ArrayList arrayList9 = arrayList6;
        ArrayList arrayList10 = g2;
        ArrayList arrayList11 = arrayList5;
        String str7 = str5;
        C1898Sg0 c1898Sg05 = c1898Sg04;
        C6295oK0 c6295oK03 = c6295oK0;
        if (!arrayList9.isEmpty()) {
            File file2 = W5.a;
            W5.c("  CODE gemini pace/skip ".concat(AbstractC1564Pa2.p0(300, SK.R(arrayList9, " ", null, null, null, 62))));
        }
        List list = EnumC3257cC.N;
        EnumC3257cC m = AbstractC5106jZ2.m(arrayList11);
        Long c = m.a() ? C1898Sg0.c(c1898Sg05, str7, arrayList10) : null;
        if (m == EnumC3257cC.O) {
            return new C6295oK0(new EE1((Long) null, true, 4), "gemini: every model is out of today's quota", null, m, c, 4);
        }
        if (m.b() || c6295oK03 != null) {
            Long l7 = (Long) SK.Z(AbstractC6140ni.v(new Long[]{(c6295oK03 == null || (ee1 = c6295oK03.a) == null) ? null : ee1.a, l6}));
            if (c6295oK03 != null || l7 != null) {
                EE1 ee13 = new EE1(l7, false, 6);
                if (c6295oK03 == null || (g = c6295oK03.b) == null) {
                    g = AbstractC1815Rl1.g("gemini: every model is pacing (", AbstractC1564Pa2.p0(120, SK.R(arrayList9, ",", null, null, null, 62)), ")");
                }
                return new C6295oK0(ee13, g, c6295oK03 != null ? c6295oK03.c : null, m, c);
            }
        }
        if (!(abstractC6545pK03 instanceof C6045nK0)) {
            if (!(abstractC6545pK03 instanceof C6295oK0)) {
                return abstractC6545pK03;
            }
            C6295oK0 c6295oK04 = (C6295oK0) abstractC6545pK03;
            return new C6295oK0(c6295oK04.a, c6295oK04.b, c6295oK04.c, m, c);
        }
        C6045nK0 c6045nK04 = (C6045nK0) abstractC6545pK03;
        boolean z7 = m == EnumC3257cC.W;
        if (!c6045nK04.b && m != EnumC3257cC.S && m != EnumC3257cC.T && m != EnumC3257cC.Y) {
            z6 = false;
        }
        return new C6045nK0(c6045nK04.a, z6, z7, c6045nK04.d, c6045nK04.e, m);
    }

    public final boolean l() {
        return !i().isEmpty();
    }

    public final boolean m() {
        return !i().isEmpty();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(String str, String str2, CS cs) {
        C6865qb2 c6865qb2;
        int i;
        if (cs instanceof C6865qb2) {
            c6865qb2 = (C6865qb2) cs;
            int i2 = c6865qb2.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6865qb2.S = i2 - Integer.MIN_VALUE;
                Object obj = c6865qb2.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6865qb2.S;
                if (i != 0) {
                    LX2.c(obj);
                    C7114rb2 c7114rb2 = new C7114rb2(this, str, str2, null);
                    c6865qb2.S = 1;
                    obj = KX2.h(AbstractC7349sY.b, new C7614tb2(this, 0, c7114rb2, "text", 5000L, null), c6865qb2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return ((C5615lb2) obj).a;
            }
        }
        c6865qb2 = new C6865qb2(this, cs);
        Object obj2 = c6865qb2.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6865qb2.S;
        if (i != 0) {
        }
        return ((C5615lb2) obj2).a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(String str, int i, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        C7364sb2 c7364sb2;
        int i2;
        if (cs instanceof C7364sb2) {
            c7364sb2 = (C7364sb2) cs;
            int i3 = c7364sb2.S;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c7364sb2.S = i3 - Integer.MIN_VALUE;
                Object obj = c7364sb2.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c7364sb2.S;
                if (i2 != 0) {
                    LX2.c(obj);
                    c7364sb2.S = 1;
                    obj = KX2.h(AbstractC7349sY.b, new C7614tb2(this, i, interfaceC0959Jf0, str, 60000L, null), c7364sb2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return ((C5615lb2) obj).a;
            }
        }
        c7364sb2 = new C7364sb2(this, cs);
        Object obj2 = c7364sb2.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c7364sb2.S;
        if (i2 != 0) {
        }
        return ((C5615lb2) obj2).a;
    }

    public final Object s(String str, String str2, List list, CS cs) {
        return p("vision", 0, new C8864yb2(this, str, str2, list, null), cs);
    }

    public C9114zb2(String str, List list) {
        this(new C8406wm0(1, list), new C5776mF1(str, 18), C5253k92.S);
    }
}
