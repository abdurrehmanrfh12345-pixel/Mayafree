package defpackage;

import java.io.File;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class N82 implements InterfaceC7666to2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ N82(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    private final void k(String str) {
    }

    private final void l(long j) {
    }

    private final void m() {
    }

    private final void n(int i, String str) {
    }

    private final void o() {
    }

    private final void p() {
    }

    @Override // defpackage.InterfaceC7666to2
    public final void a() {
        switch (this.a) {
            case 0:
                return;
            default:
                ((C7416so2) this.b).F = 0L;
                ((C7416so2) this.b).G = 0;
                ((C7416so2) this.b).V = false;
                return;
        }
    }

    @Override // defpackage.InterfaceC7666to2
    public final void b() {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                long j = ((C7416so2) this.b).U;
                if (j == 0) {
                    return;
                }
                C7416so2 c7416so2 = (C7416so2) this.b;
                synchronized (c7416so2.I) {
                    z = c7416so2.I.length() == 0;
                }
                C7416so2 c7416so22 = (C7416so2) this.b;
                C7416so2.l(c7416so22, ((Number) c7416so22.h.a()).longValue(), j, z);
                return;
        }
    }

    @Override // defpackage.InterfaceC7666to2
    public final void c(int i, String str) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            default:
                C7416so2 c7416so2 = (C7416so2) this.b;
                if (c7416so2.D || c7416so2.q()) {
                    return;
                }
                String obj = AbstractC1564Pa2.s0(str).toString();
                if (obj.length() == 0) {
                    return;
                }
                c7416so2.e0 = i;
                C2258Vs0 c2258Vs0 = c7416so2.s;
                if (c2258Vs0 != null && !((Boolean) c7416so2.c.a()).booleanValue()) {
                    synchronized (c7416so2.I) {
                        z = !obj.equals(c7416so2.Z);
                        if (z) {
                            c7416so2.Z = obj;
                        }
                    }
                    if (z) {
                        c7416so2.a0 = 0L;
                        c2258Vs0.w(c7416so2.Y, obj);
                    }
                }
                C0481Ep2 c0481Ep2 = (C0481Ep2) c7416so2.v.a();
                if (c0481Ep2.a && c7416so2.u.a()) {
                    c7416so2.u.l((List) c7416so2.t.a(), obj, new C3835eV0(c0481Ep2, c7416so2, i, obj));
                    return;
                }
                InterfaceC0543Ff0 interfaceC0543Ff0 = c7416so2.g;
                int length = obj.length();
                String str2 = c7416so2.u.a() ? "off" : "none";
                StringBuilder p = AbstractC5894mj.p(i, length, "EARS quiet id=", " chars=", " model=");
                p.append(str2);
                interfaceC0543Ff0.l(p.toString());
                return;
        }
    }

    @Override // defpackage.InterfaceC7666to2
    public final void d(String str) {
        String str2;
        switch (this.a) {
            case 0:
                if (!AbstractC2396Xa2.p(str)) {
                    ((S82) this.b).i.a();
                    return;
                }
                return;
            default:
                long longValue = ((Number) ((C7416so2) this.b).h.a()).longValue();
                if (!AbstractC2396Xa2.p(str)) {
                    C7416so2 c7416so2 = (C7416so2) this.b;
                    synchronized (c7416so2.I) {
                        try {
                            if (c7416so2.b0.length() > 0 && C7416so2.n(c7416so2, longValue)) {
                                Set set = AbstractC8420wp2.a;
                                if (AbstractC8420wp2.c(c7416so2.b0, str).length() == 0) {
                                    str2 = null;
                                }
                            }
                            c7416so2.W = AbstractC1564Pa2.s0(str).toString();
                            c7416so2.X = longValue;
                            if (c7416so2.I.length() == 0) {
                                str2 = c7416so2.W;
                            } else {
                                StringBuilder sb = c7416so2.I;
                                str2 = ((Object) sb) + " " + c7416so2.W;
                            }
                        } finally {
                        }
                    }
                    if (str2 == null) {
                        return;
                    }
                    ((C7416so2) this.b).T = longValue;
                    if (((C7416so2) this.b).q()) {
                        C7416so2.m((C7416so2) this.b, str2);
                    }
                    C7416so2 c7416so22 = (C7416so2) this.b;
                    if (c7416so22.s != null) {
                        c7416so22.v(longValue);
                    }
                }
                ((C7416so2) this.b).K = longValue;
                if (((C7416so2) this.b).H || !((Boolean) ((C7416so2) this.b).c.a()).booleanValue()) {
                    return;
                }
                ((C7416so2) this.b).H = true;
                ((C7416so2) this.b).b.j();
                return;
        }
    }

    @Override // defpackage.InterfaceC7666to2
    public final void e() {
        switch (this.a) {
            case 0:
                return;
            default:
                ((C7416so2) this.b).f0 = 0;
                ((C7416so2) this.b).x();
                return;
        }
    }

    @Override // defpackage.InterfaceC7666to2
    public final C7916uo2 f() {
        Object rk1;
        boolean z;
        switch (this.a) {
            case 0:
                return null;
            default:
                long j = ((C7416so2) this.b).E;
                try {
                    rk1 = Long.valueOf(((Number) ((C7416so2) this.b).z.a()).longValue());
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (rk1 instanceof RK1) {
                    rk1 = 0L;
                }
                long max = Math.max(j, ((Number) rk1).longValue());
                boolean booleanValue = ((Boolean) ((C7416so2) this.b).c.a()).booleanValue();
                long longValue = max == 0 ? -1L : ((Number) ((C7416so2) this.b).h.a()).longValue() - max;
                C7416so2 c7416so2 = (C7416so2) this.b;
                synchronized (c7416so2.I) {
                    z = c7416so2.I.length() > 0;
                }
                return new C7916uo2(longValue, booleanValue, z);
        }
    }

    @Override // defpackage.InterfaceC7666to2
    public final void g(long j) {
        switch (this.a) {
            case 0:
                return;
            default:
                C7416so2 c7416so2 = (C7416so2) this.b;
                c7416so2.g0 = ((Number) c7416so2.h.a()).longValue();
                ((C7416so2) this.b).h0 = j;
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x007f A[Catch: all -> 0x005a, TryCatch #0 {all -> 0x005a, blocks: (B:8:0x002e, B:10:0x0037, B:12:0x0047, B:14:0x0051, B:17:0x005f, B:18:0x0078, B:53:0x007f, B:55:0x0087, B:56:0x0089, B:58:0x0091, B:59:0x0098), top: B:7:0x002e }] */
    @Override // defpackage.InterfaceC7666to2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(String str) {
        String str2;
        String str3;
        switch (this.a) {
            case 0:
                if (!AbstractC2396Xa2.p(str)) {
                    ((S82) this.b).k.o(str);
                    return;
                }
                return;
            default:
                String obj = AbstractC1564Pa2.s0(str).toString();
                if (obj.length() == 0) {
                    return;
                }
                long longValue = ((Number) ((C7416so2) this.b).h.a()).longValue();
                C7416so2 c7416so2 = (C7416so2) this.b;
                synchronized (c7416so2.I) {
                    try {
                        str2 = null;
                        if (c7416so2.b0.length() > 0) {
                            String str4 = c7416so2.b0;
                            long j = longValue - c7416so2.c0;
                            boolean n = C7416so2.n(c7416so2, longValue);
                            c7416so2.b0 = "";
                            if (n) {
                                String c = AbstractC8420wp2.c(str4, obj);
                                if (TX2.b(c, obj)) {
                                    obj = c;
                                } else {
                                    str3 = "EARS late final " + (c.length() == 0 ? "dropped" : "trimmed") + " after_send_ms=" + j;
                                    obj = c;
                                    if (obj.length() != 0) {
                                        if (c7416so2.I.length() == 0) {
                                            c7416so2.L = longValue;
                                        }
                                        if (c7416so2.I.length() > 0) {
                                            c7416so2.I.append(' ');
                                        }
                                        c7416so2.I.append(obj);
                                        c7416so2.W = "";
                                        str2 = c7416so2.I.toString();
                                    }
                                }
                            }
                        }
                        str3 = null;
                        if (obj.length() != 0) {
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (str3 != null) {
                    ((C7416so2) this.b).g.l(str3);
                }
                if (str2 == null) {
                    return;
                }
                ((C7416so2) this.b).J = longValue;
                ((C7416so2) this.b).T = longValue;
                if (((C7416so2) this.b).q()) {
                    C7416so2.m((C7416so2) this.b, str2);
                    long j2 = ((C7416so2) this.b).U;
                    if (j2 != 0) {
                        InterfaceC8166vo2 interfaceC8166vo2 = ((C7416so2) this.b).A;
                        if (interfaceC8166vo2 == null || !interfaceC8166vo2.d()) {
                            C7416so2.l((C7416so2) this.b, longValue, j2, false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                int i = ((C7416so2) this.b).f0;
                if (i == 0 || i != ((C7416so2) this.b).e0) {
                    return;
                }
                C7416so2 c7416so22 = (C7416so2) this.b;
                C6417oo2 c6417oo2 = (C6417oo2) SK.N(c7416so22.C, c7416so22.i);
                if (c6417oo2 == null || !c6417oo2.c) {
                    return;
                }
                ((C7416so2) this.b).s("early", false);
                return;
        }
    }

    @Override // defpackage.InterfaceC7666to2
    public final void i(String str) {
        switch (this.a) {
            case 0:
                return;
            default:
                if (((C7416so2) this.b).D || !AbstractC2396Xa2.u(str, "[", false)) {
                    return;
                }
                ((C7416so2) this.b).g.l("EARS app note chars=" + str.length());
                ((C7416so2) this.b).a.h(str);
                return;
        }
    }

    @Override // defpackage.InterfaceC7666to2
    public final void j(int i, String str) {
        switch (this.a) {
            case 0:
                File file = W5.a;
                W5.c("EARS lost (" + AbstractC2628Zg2.D(i) + ") " + str);
                S82 s82 = (S82) this.b;
                synchronized (s82) {
                    if (s82.g) {
                        return;
                    }
                    s82.d++;
                    s82.b();
                    s82.d();
                    return;
                }
            default:
                if (((C7416so2) this.b).F == 0) {
                    C7416so2 c7416so2 = (C7416so2) this.b;
                    c7416so2.F = ((Number) c7416so2.h.a()).longValue();
                }
                ((C7416so2) this.b).q0 = i;
                int C = AbstractC8195vw.C(i);
                if (C != 0) {
                    if (C == 1) {
                        C7416so2.o((C7416so2) this.b, str, false);
                        return;
                    } else if (C == 2) {
                        C7416so2.o((C7416so2) this.b, str, true);
                        return;
                    } else {
                        if (C != 3) {
                            return;
                        }
                        C7416so2.o((C7416so2) this.b, str, false);
                        return;
                    }
                }
                if (((C7416so2) this.b).G >= 2) {
                    C7416so2.o((C7416so2) this.b, str, false);
                    return;
                }
                ((C7416so2) this.b).G++;
                C7416so2 c7416so22 = (C7416so2) this.b;
                c7416so22.g.l("STT reconnect " + c7416so22.G + "/2 after " + str);
                InterfaceC8166vo2 interfaceC8166vo2 = ((C7416so2) this.b).A;
                if (interfaceC8166vo2 != null) {
                    interfaceC8166vo2.c();
                    return;
                }
                return;
        }
    }
}
