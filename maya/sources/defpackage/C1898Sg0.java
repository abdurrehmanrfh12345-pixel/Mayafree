package defpackage;

import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: Sg0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1898Sg0 {
    public static final C1898Sg0 d = new C1898Sg0();
    public static final ZoneId e = ZoneId.of("America/Los_Angeles");
    public static final char[] f = "0123456789abcdef".toCharArray();
    public final InterfaceC0439Ef0 a = C1378Ng0.P;
    public final HashMap b = new HashMap();
    public volatile InterfaceC0439Ef0 c;

    public static void b(C1482Og0 c1482Og0, long j, EnumC3257cC enumC3257cC, long j2) {
        long j3 = c1482Og0.m;
        if (j > j3 || j3 <= j2) {
            c1482Og0.m = j;
            c1482Og0.n = enumC3257cC;
            c1482Og0.o = j2;
        }
    }

    public static Long c(C1898Sg0 c1898Sg0, String str, ArrayList arrayList) {
        Long l;
        long j;
        long longValue = ((Number) c1898Sg0.a.a()).longValue();
        synchronized (c1898Sg0.b) {
            try {
                Iterator it = arrayList.iterator();
                l = null;
                while (it.hasNext()) {
                    AbstractC4327gS2 e2 = e(c1898Sg0.i(longValue, str, (String) it.next()), longValue, 0);
                    if (e2 instanceof C1586Pg0) {
                        j = longValue;
                    } else if (e2 instanceof C1690Qg0) {
                        j = ((C1690Qg0) e2).a + longValue;
                    } else {
                        if (!(e2 instanceof C1794Rg0)) {
                            throw new RuntimeException();
                        }
                        if (((C1794Rg0) e2).a != EnumC3257cC.W) {
                            j = ((C1794Rg0) e2).b;
                        }
                    }
                    if (l == null || j < l.longValue()) {
                        l = Long.valueOf(j);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return l;
    }

    public static AbstractC4327gS2 e(C1482Og0 c1482Og0, long j, int i) {
        long j2 = c1482Og0.q;
        if (j2 > j) {
            return new C1794Rg0(j2, EnumC3257cC.W);
        }
        long j3 = c1482Og0.m;
        if (j3 > j) {
            EnumC3257cC enumC3257cC = c1482Og0.n;
            if (enumC3257cC == null) {
                enumC3257cC = EnumC3257cC.R;
            }
            if (enumC3257cC == EnumC3257cC.O) {
                return new C1794Rg0(j3, enumC3257cC);
            }
            long j4 = j3 - j;
            return j4 <= 3000 ? new C1690Qg0(j4, enumC3257cC) : new C1794Rg0(j3, enumC3257cC);
        }
        int i2 = c1482Og0.k;
        if (i2 <= 0 || j - c1482Og0.l >= 259200000) {
            i2 = 0;
        }
        if (i2 > 0 && c1482Og0.f >= i2) {
            EnumC3257cC enumC3257cC2 = EnumC3257cC.O;
            Instant ofEpochMilli = Instant.ofEpochMilli(j);
            ZoneId zoneId = e;
            return new C1794Rg0(ofEpochMilli.atZone(zoneId).toLocalDate().plusDays(1L).atStartOfDay(zoneId).toInstant().toEpochMilli(), enumC3257cC2);
        }
        f(c1482Og0, j);
        int i3 = c1482Og0.g;
        if (i3 <= 0 || j - c1482Og0.h >= 259200000) {
            i3 = 0;
        }
        Integer valueOf = Integer.valueOf(i3);
        if (i3 <= 0) {
            valueOf = null;
        }
        int intValue = valueOf != null ? valueOf.intValue() : 10;
        C3886ei c3886ei = c1482Og0.a;
        if (c3886ei.P >= intValue) {
            return new C1690Qg0(BU2.f(((((Number) c3886ei.first()).longValue() + 60000) - j) + 250, 250L), EnumC3257cC.P);
        }
        long j5 = c1482Og0.i;
        if (j5 <= 0 || j - c1482Og0.j >= 259200000) {
            j5 = 0;
        }
        if (j5 > 0) {
            long j6 = c1482Og0.d;
            if (j6 > 0) {
                long j7 = i;
                if (j6 + j7 > j5) {
                    C3886ei c3886ei2 = c1482Og0.b;
                    int i4 = c3886ei2.P;
                    long j8 = j;
                    for (int i5 = 0; i5 < i4; i5++) {
                        j6 -= ((Number) c1482Og0.c.get(i5)).longValue();
                        j8 = ((Number) c3886ei2.get(i5)).longValue();
                        if (j6 + j7 <= j5) {
                            break;
                        }
                    }
                    return new C1690Qg0(BU2.f(((j8 + 60000) - j) + 250, 250L), EnumC3257cC.Q);
                }
            }
        }
        return C1586Pg0.a;
    }

    public static void f(C1482Og0 c1482Og0, long j) {
        C3886ei c3886ei;
        long j2 = j - 60000;
        while (true) {
            C3886ei c3886ei2 = c1482Og0.a;
            if (!(!c3886ei2.isEmpty()) || ((Number) c3886ei2.first()).longValue() > j2) {
                break;
            } else {
                c3886ei2.o();
            }
        }
        while (true) {
            c3886ei = c1482Og0.b;
            if (!(!c3886ei.isEmpty()) || ((Number) c3886ei.first()).longValue() > j2) {
                break;
            }
            c3886ei.o();
            c1482Og0.d -= ((Number) c1482Og0.c.o()).longValue();
        }
        if (c3886ei.isEmpty()) {
            c1482Og0.d = 0L;
        }
    }

    public final AbstractC4327gS2 a(int i, long j, String str, String str2) {
        AbstractC4327gS2 e2;
        boolean z;
        InterfaceC0439Ef0 interfaceC0439Ef0;
        synchronized (this.b) {
            try {
                C1482Og0 i2 = i(j, str, str2);
                e2 = e(i2, j, i);
                if (e2 instanceof C1586Pg0) {
                    f(i2, j);
                    i2.a.h(Long.valueOf(j));
                } else if (e2 instanceof C1794Rg0) {
                    if (((C1794Rg0) e2).a == EnumC3257cC.O && j - i2.p >= 3600000) {
                        i2.p = j;
                        f(i2, j);
                        i2.a.h(Long.valueOf(j));
                        e2 = C1586Pg0.a;
                        z = true;
                    }
                } else if (!(e2 instanceof C1690Qg0)) {
                    throw new RuntimeException();
                }
                z = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z && (interfaceC0439Ef0 = this.c) != null) {
            interfaceC0439Ef0.a();
        }
        return e2;
    }

    public final void d(JSONObject jSONObject, long j) {
        Object rk1;
        C1898Sg0 c1898Sg0 = this;
        JSONObject optJSONObject = jSONObject.optJSONObject("rows");
        if (optJSONObject == null) {
            return;
        }
        synchronized (c1898Sg0.b) {
            long epochDay = Instant.ofEpochMilli(j).atZone(e).toLocalDate().toEpochDay();
            Iterator<String> keys = optJSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                JSONObject optJSONObject2 = optJSONObject.optJSONObject(next);
                if (optJSONObject2 != null) {
                    if (AbstractC1564Pa2.y(next, '|')) {
                        try {
                            int K = AbstractC1564Pa2.K(next, '|', 0, false, 6);
                            C1482Og0 i = c1898Sg0.i(j, next.substring(0, K), next.substring(K + 1));
                            if (optJSONObject2.optLong("day", Long.MIN_VALUE) == epochDay) {
                                i.f = Math.max(i.f, optJSONObject2.optInt("dc", 0));
                            }
                            long optLong = optJSONObject2.optLong("rpmAt", 0L);
                            if (optLong > i.h && optJSONObject2.optInt("rpm", 0) > 0) {
                                i.g = optJSONObject2.optInt("rpm");
                                i.h = optLong;
                            }
                            long optLong2 = optJSONObject2.optLong("tpmAt", 0L);
                            if (optLong2 > i.j && optJSONObject2.optLong("tpm", 0L) > 0) {
                                i.i = optJSONObject2.optLong("tpm");
                                i.j = optLong2;
                            }
                            long optLong3 = optJSONObject2.optLong("rpdAt", 0L);
                            if (optLong3 > i.l && optJSONObject2.optInt("rpd", 0) > 0) {
                                i.k = optJSONObject2.optInt("rpd");
                                i.l = optLong3;
                            }
                            long optLong4 = optJSONObject2.optLong("bu", 0L);
                            if (optLong4 > j && optLong4 > i.m) {
                                i.m = optLong4;
                                try {
                                    rk1 = EnumC3257cC.valueOf(optJSONObject2.optString("bk"));
                                } catch (Throwable th) {
                                    rk1 = new RK1(th);
                                }
                                Object obj = EnumC3257cC.R;
                                if (rk1 instanceof RK1) {
                                    rk1 = obj;
                                }
                                i.n = (EnumC3257cC) rk1;
                                i.o = optJSONObject2.optLong("bs", 0L);
                            }
                            i.p = Math.max(i.p, optJSONObject2.optLong("probe", 0L));
                            long optLong5 = optJSONObject2.optLong("gone", 0L);
                            if (optLong5 > j && optLong5 > i.q) {
                                i.q = optLong5;
                                i.r = optJSONObject2.optLong("gs", 0L);
                                i.s = optJSONObject2.optBoolean("tier0", false);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    c1898Sg0 = this;
                }
            }
        }
    }

    public final void g(String str, String str2, AbstractC5387kh0 abstractC5387kh0, long j) {
        Long l;
        synchronized (this.b) {
            try {
                C1482Og0 i = i(j, str, str2);
                if (abstractC5387kh0 instanceof C3132bh0) {
                    Long l2 = ((C3132bh0) abstractC5387kh0).g;
                    if (l2 != null) {
                        l = l2.longValue() > 0 ? l2 : null;
                        if (l != null) {
                            i.g = (int) BU2.i(l.longValue(), 100000L);
                            i.h = j;
                        }
                    }
                    Long l3 = ((C3132bh0) abstractC5387kh0).f;
                    b(i, j + (l3 != null ? l3.longValue() : 30000L), EnumC3257cC.P, j);
                } else if (abstractC5387kh0 instanceof C4886ih0) {
                    Long l4 = ((C4886ih0) abstractC5387kh0).g;
                    if (l4 != null) {
                        l = l4.longValue() > 0 ? l4 : null;
                        if (l != null) {
                            i.i = l.longValue();
                            i.j = j;
                        }
                    }
                    Long l5 = ((C4886ih0) abstractC5387kh0).f;
                    b(i, j + (l5 != null ? l5.longValue() : 30000L), EnumC3257cC.Q, j);
                } else if (abstractC5387kh0 instanceof C5136jh0) {
                    Long l6 = ((C5136jh0) abstractC5387kh0).f;
                    b(i, j + (l6 != null ? l6.longValue() : 30000L), EnumC3257cC.R, j);
                } else if (abstractC5387kh0 instanceof C2626Zg0) {
                    Long l7 = ((C2626Zg0) abstractC5387kh0).f;
                    if (l7 != null) {
                        l = l7.longValue() > 0 ? l7 : null;
                        if (l != null) {
                            i.k = (int) BU2.i(l.longValue(), 10000000L);
                            i.l = j;
                        }
                    }
                    Instant ofEpochMilli = Instant.ofEpochMilli(j);
                    ZoneId zoneId = e;
                    b(i, ofEpochMilli.atZone(zoneId).toLocalDate().plusDays(1L).atStartOfDay(zoneId).toInstant().toEpochMilli(), EnumC3257cC.O, j);
                    i.p = j;
                } else {
                    boolean z = true;
                    if (abstractC5387kh0 instanceof C4134fh0) {
                        int i2 = i.t + 1;
                        i.t = i2;
                        b(i, j + Math.min(60000L, 10000 << (BU2.l(i2, 1, 4) - 1)), EnumC3257cC.S, j);
                    } else if (abstractC5387kh0 instanceof C4636hh0) {
                        b(i, j + 20000, EnumC3257cC.T, j);
                    } else if (abstractC5387kh0 instanceof C3382ch0) {
                        i.q = 86400000 + j;
                        i.r = j;
                        i.s = ((C3382ch0) abstractC5387kh0).g;
                    } else {
                        if (!(abstractC5387kh0 instanceof C2881ah0 ? true : abstractC5387kh0 instanceof C4385gh0 ? true : abstractC5387kh0 instanceof C3633dh0)) {
                            z = abstractC5387kh0 instanceof C3883eh0;
                        }
                        if (z) {
                            return;
                        }
                    }
                }
                InterfaceC0439Ef0 interfaceC0439Ef0 = this.c;
                if (interfaceC0439Ef0 != null) {
                    interfaceC0439Ef0.a();
                }
            } finally {
            }
        }
    }

    public final void h(String str, String str2, Integer num, long j, long j2) {
        synchronized (this.b) {
            try {
                C1482Og0 i = i(j2, str, str2);
                int i2 = i.f + 1;
                i.f = i2;
                int i3 = i.k;
                if (i3 > 0 && i2 > i3) {
                    i.k = 0;
                    i.l = 0L;
                }
                if (num != null && num.intValue() > 0) {
                    f(i, j2);
                    i.b.h(Long.valueOf(j2));
                    i.c.h(num);
                    i.d += num.intValue();
                }
                i.t = 0;
                if (i.m > 0 && i.o <= j) {
                    i.m = 0L;
                    i.n = null;
                }
                if (i.q > 0 && i.r <= j) {
                    i.q = 0L;
                    i.s = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        InterfaceC0439Ef0 interfaceC0439Ef0 = this.c;
        if (interfaceC0439Ef0 != null) {
            interfaceC0439Ef0.a();
        }
    }

    public final C1482Og0 i(long j, String str, String str2) {
        HashMap hashMap = this.b;
        String j2 = AbstractC3830eU.j(str, "|", str2);
        Object obj = hashMap.get(j2);
        if (obj == null) {
            obj = new C1482Og0();
            hashMap.put(j2, obj);
        }
        C1482Og0 c1482Og0 = (C1482Og0) obj;
        long epochDay = Instant.ofEpochMilli(j).atZone(e).toLocalDate().toEpochDay();
        if (c1482Og0.e != epochDay) {
            c1482Og0.e = epochDay;
            c1482Og0.f = 0;
        }
        return c1482Og0;
    }

    public final JSONObject j(long j) {
        JSONObject jSONObject = new JSONObject();
        synchronized (this.b) {
            try {
                long epochDay = Instant.ofEpochMilli(j).atZone(e).toLocalDate().toEpochDay();
                for (Map.Entry entry : this.b.entrySet()) {
                    String str = (String) entry.getKey();
                    C1482Og0 c1482Og0 = (C1482Og0) entry.getValue();
                    JSONObject jSONObject2 = new JSONObject();
                    long j2 = c1482Og0.e;
                    if (j2 == epochDay && c1482Og0.f > 0) {
                        jSONObject2.put("day", j2);
                        jSONObject2.put("dc", c1482Og0.f);
                    }
                    int i = c1482Og0.g;
                    if (((i <= 0 || j - c1482Og0.h >= 259200000) ? 0 : i) > 0) {
                        jSONObject2.put("rpm", i);
                        jSONObject2.put("rpmAt", c1482Og0.h);
                    }
                    long j3 = c1482Og0.i;
                    if (((j3 <= 0 || j - c1482Og0.j >= 259200000) ? 0L : j3) > 0) {
                        jSONObject2.put("tpm", j3);
                        jSONObject2.put("tpmAt", c1482Og0.j);
                    }
                    int i2 = c1482Og0.k;
                    if (((i2 <= 0 || j - c1482Og0.l >= 259200000) ? 0 : i2) > 0) {
                        jSONObject2.put("rpd", i2);
                        jSONObject2.put("rpdAt", c1482Og0.l);
                    }
                    long j4 = c1482Og0.m;
                    if (j4 > j) {
                        jSONObject2.put("bu", j4);
                        EnumC3257cC enumC3257cC = c1482Og0.n;
                        if (enumC3257cC == null) {
                            enumC3257cC = EnumC3257cC.R;
                        }
                        jSONObject2.put("bk", enumC3257cC.name());
                        jSONObject2.put("bs", c1482Og0.o);
                        long j5 = c1482Og0.p;
                        if (j5 > 0) {
                            jSONObject2.put("probe", j5);
                        }
                    }
                    long j6 = c1482Og0.q;
                    if (j6 > j) {
                        jSONObject2.put("gone", j6);
                        jSONObject2.put("gs", c1482Og0.r);
                        jSONObject2.put("tier0", c1482Og0.s);
                    }
                    if (jSONObject2.length() > 0) {
                        jSONObject.put(str, jSONObject2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return new JSONObject().put("v", 1).put("rows", jSONObject);
    }
}
