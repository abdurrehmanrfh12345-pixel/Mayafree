package defpackage;

import com.getmaya.android.agentic.ondevice.PocketTtsNative;

/* loaded from: classes.dex */
public final class GA1 implements E40 {
    public static C6510pB1 f;
    public static C1727Qp1 g;
    public static Object h;
    public static F82 i;
    public static long j;
    public static final GA1 a = new Object();
    public static final AS b = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
    public static final C0021Ae2 c = new C0021Ae2(C6864qb1.o0);
    public static final C4625he1 d = SN2.a();
    public static final Object e = new Object();
    public static volatile long k = -1;

    public static V50 b() {
        return (V50) c.getValue();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [vd2, Jf0] */
    public static void c(long j2) {
        synchronized (e) {
            j = Math.max(j, System.currentTimeMillis() + j2);
            F82 f82 = i;
            if (f82 != null) {
                f82.g(null);
            }
            i = KX2.d(b, null, 0, new AbstractC8122vd2(2, null), 3);
        }
    }

    public static InterfaceC5592lW d(J40 j40) {
        C6510pB1 c6510pB1 = f;
        if (c6510pB1 != null) {
            if (!TX2.b((String) c6510pB1.P, j40.d())) {
                c6510pB1 = null;
            }
            if (c6510pB1 != null) {
                C6506pA1 c6506pA1 = C6506pA1.a;
                NL nl = new NL(null);
                nl.h0(c6506pA1);
                return nl;
            }
        }
        C1727Qp1 c1727Qp1 = g;
        if (c1727Qp1 != null) {
            if (!TX2.b(c1727Qp1.N, j40.d()) || ((C5004jA0) ((InterfaceC5592lW) c1727Qp1.O)).d0()) {
                c1727Qp1 = null;
            }
            if (c1727Qp1 != null) {
                return (InterfaceC5592lW) c1727Qp1.O;
            }
        }
        C5842mW b2 = KX2.b(b, null, new C7755uA1(j40, null), 3);
        g = new C1727Qp1(j40.d(), b2);
        return b2;
    }

    public static long f(boolean z) {
        Object rk1;
        try {
            rk1 = Long.valueOf(PocketTtsNative.nativeRssKb(z) / 1024);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = -1L;
        }
        return ((Number) rk1).longValue();
    }

    public static void g(String str) {
        try {
            W5.c(str);
        } catch (Throwable unused) {
        }
    }

    public static void h(String str) {
        boolean z;
        synchronized (e) {
            z = f == null;
        }
        if (z) {
            return;
        }
        if (d.e(null)) {
            KX2.d(b, null, 0, new C8255wA1(str, null), 3);
            return;
        }
        g("TTS-LOCAL trim " + str + ": kept, a line is being made");
    }

    public static void i(String str) {
        C6510pB1 c6510pB1;
        Object rk1;
        Object rk12;
        synchronized (e) {
            c6510pB1 = f;
            f = null;
            j = 0L;
        }
        if (c6510pB1 == null) {
            return;
        }
        long f2 = f(false);
        try {
            C1371Ne1 c1371Ne1 = (C1371Ne1) c6510pB1.O;
            c1371Ne1.d = true;
            PocketTtsNative.nativeClose(c1371Ne1.a);
        } catch (Throwable unused) {
        }
        long f3 = f(false);
        try {
            rk1 = Integer.valueOf(PocketTtsNative.nativePurge());
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = -1;
        }
        int intValue = ((Number) rk1).intValue();
        String str2 = ((C1371Ne1) c6510pB1.O).b;
        long f4 = f(false);
        try {
            rk12 = Integer.valueOf(PocketTtsNative.nativeLiveEngines());
        } catch (Throwable th2) {
            rk12 = new RK1(th2);
        }
        if (rk12 instanceof RK1) {
            rk12 = -1;
        }
        StringBuilder o = AbstractC8195vw.o("TTS-LOCAL unloaded pack=", str2, " why=", str, " rss_mb=");
        o.append(f4);
        YK1.f(o, " before_mb=", f2, " after_free_mb=");
        o.append(f3);
        o.append(" purge=");
        o.append(intValue);
        o.append(" engines=");
        o.append(rk12);
        g(o.toString());
        KX2.d(b, null, 0, new C8505xA1(f2, null), 3);
    }

    public final void a(Object obj) {
        C6510pB1 c6510pB1;
        C1371Ne1 c1371Ne1;
        synchronized (e) {
            if (h == obj && (c6510pB1 = f) != null && (c1371Ne1 = (C1371Ne1) c6510pB1.O) != null && !c1371Ne1.d) {
                PocketTtsNative.nativeCut(c1371Ne1.a);
            }
        }
    }

    public final void e(J40 j40, long j2) {
        char c2;
        synchronized (e) {
            try {
                C6510pB1 c6510pB1 = f;
                if (TX2.b(c6510pB1 != null ? (String) c6510pB1.P : null, j40.d())) {
                    c2 = 1;
                } else {
                    C1727Qp1 c1727Qp1 = g;
                    c2 = 0;
                    boolean z = (c1727Qp1 == null || !TX2.b(c1727Qp1.N, j40.d()) || ((C5004jA0) ((InterfaceC5592lW) c1727Qp1.O)).d0()) ? false : true;
                    d(j40);
                    if (!z) {
                        c2 = 2;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c2 == 2) {
            g("TTS-LOCAL prepare pack=" + j40.b() + ": loading ahead of the reply");
        }
        if (c2 == 1) {
            c(j2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01b1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0123 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v8, types: [ee1, CS] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x0155 -> B:25:0x01aa). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x018d -> B:16:0x0190). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(J40 j40, Object obj, long j2, long j3, InterfaceC0543Ff0 interfaceC0543Ff0, CS cs) {
        DA1 da1;
        GA1 ga1;
        int i2;
        InterfaceC3872ee1 interfaceC3872ee1;
        long j4;
        long j5;
        InterfaceC0543Ff0 interfaceC0543Ff02;
        int i3;
        DA1 da12;
        GA1 ga12;
        int i4;
        J40 j402;
        Object obj2;
        long j6;
        InterfaceC0543Ff0 interfaceC0543Ff03;
        long j7;
        int i5;
        GA1 ga13;
        J40 j403;
        Object obj3;
        int i6;
        C1371Ne1 c1371Ne1;
        Object obj4;
        J40 j404;
        Object obj5;
        InterfaceC0543Ff0 interfaceC0543Ff04;
        long j8;
        long j9;
        int i7;
        InterfaceC6756qA1 interfaceC6756qA1;
        InterfaceC5592lW d2;
        DA1 da13;
        try {
            if (cs instanceof DA1) {
                da1 = (DA1) cs;
                int i8 = da1.b0;
                if ((i8 & Integer.MIN_VALUE) != 0) {
                    da1.b0 = i8 - Integer.MIN_VALUE;
                    ga1 = this;
                    Object obj6 = da1.Z;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i2 = da1.b0;
                    ?? r5 = 0;
                    Object obj7 = null;
                    if (i2 != 0) {
                        LX2.c(obj6);
                        j4 = j2;
                        j5 = j3;
                        interfaceC0543Ff02 = interfaceC0543Ff0;
                        i3 = 0;
                        da12 = da1;
                        ga12 = ga1;
                        i4 = 2;
                        j402 = j40;
                        obj2 = obj;
                        if (i3 < i4) {
                        }
                    } else if (i2 == 1) {
                        i6 = da1.Y;
                        i7 = da1.X;
                        j9 = da1.W;
                        j8 = da1.V;
                        interfaceC0543Ff04 = da1.T;
                        obj5 = da1.S;
                        j404 = da1.R;
                        ga12 = da1.Q;
                        LX2.c(obj6);
                        interfaceC6756qA1 = (InterfaceC6756qA1) obj6;
                        if (interfaceC6756qA1 == null) {
                        }
                    } else if (i2 == 2) {
                        i6 = da1.Y;
                        int i9 = da1.X;
                        long j10 = da1.W;
                        long j11 = da1.V;
                        InterfaceC3872ee1 interfaceC3872ee12 = da1.U;
                        InterfaceC0543Ff0 interfaceC0543Ff05 = da1.T;
                        Object obj8 = da1.S;
                        J40 j405 = da1.R;
                        GA1 ga14 = da1.Q;
                        LX2.c(obj6);
                        i5 = i9;
                        obj3 = obj8;
                        interfaceC3872ee1 = interfaceC3872ee12;
                        j6 = j10;
                        j403 = j405;
                        ga13 = ga14;
                        interfaceC0543Ff03 = interfaceC0543Ff05;
                        j7 = j11;
                        synchronized (e) {
                        }
                    } else {
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i6 = da1.Y;
                        i5 = da1.X;
                        j6 = da1.W;
                        j7 = da1.V;
                        interfaceC3872ee1 = da1.U;
                        interfaceC0543Ff03 = da1.T;
                        obj3 = da1.S;
                        j403 = da1.R;
                        ga13 = da1.Q;
                        try {
                            LX2.c(obj6);
                            Object h2 = obj6;
                            B40 b40 = new B40(h2);
                            synchronized (e) {
                                da13 = da1;
                                obj4 = null;
                                h = null;
                            }
                            c(j6);
                            int i10 = i5;
                            long j12 = j6;
                            da12 = da13;
                            B40 b402 = b40;
                            GA1 ga15 = ga13;
                            j5 = j12;
                            ((C4625he1) interfaceC3872ee1).f(obj4);
                            if (b402 == null) {
                                return b402;
                            }
                            i3 = i6 + 1;
                            ga12 = ga15;
                            obj2 = obj3;
                            j402 = j403;
                            j4 = j7;
                            interfaceC0543Ff02 = interfaceC0543Ff03;
                            r5 = 0;
                            i4 = i10;
                            if (i3 < i4) {
                                return A40.a;
                            }
                            synchronized (e) {
                                d2 = d(j402);
                            }
                            EA1 ea1 = new EA1(d2, r5);
                            da12.Q = ga12;
                            da12.R = j402;
                            da12.S = obj2;
                            da12.T = interfaceC0543Ff02;
                            da12.U = r5;
                            da12.V = j4;
                            da12.W = j5;
                            da12.X = i4;
                            da12.Y = i3;
                            da12.b0 = 1;
                            Object e2 = AbstractC6067nP2.e(j4, ea1, da12);
                            if (e2 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            j404 = j402;
                            obj6 = e2;
                            int i11 = i4;
                            obj5 = obj2;
                            da1 = da12;
                            int i12 = i3;
                            interfaceC0543Ff04 = interfaceC0543Ff02;
                            i6 = i12;
                            long j13 = j4;
                            i7 = i11;
                            j9 = j5;
                            j8 = j13;
                            obj7 = r5;
                            interfaceC6756qA1 = (InterfaceC6756qA1) obj6;
                            if (interfaceC6756qA1 == null) {
                                return A40.a;
                            }
                            if (interfaceC6756qA1 instanceof C6256oA1) {
                                return new C40(((C6256oA1) interfaceC6756qA1).a);
                            }
                            C4625he1 c4625he1 = d;
                            da1.Q = ga12;
                            da1.R = j404;
                            da1.S = obj5;
                            da1.T = interfaceC0543Ff04;
                            da1.U = c4625he1;
                            da1.V = j8;
                            da1.W = j9;
                            da1.X = i7;
                            da1.Y = i6;
                            da1.b0 = 2;
                            if (c4625he1.d(da1, obj7) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            interfaceC0543Ff03 = interfaceC0543Ff04;
                            GA1 ga16 = ga12;
                            interfaceC3872ee1 = c4625he1;
                            long j14 = j8;
                            i5 = i7;
                            j6 = j9;
                            obj3 = obj5;
                            j403 = j404;
                            ga13 = ga16;
                            j7 = j14;
                            synchronized (e) {
                                C6510pB1 c6510pB1 = f;
                                if (c6510pB1 != null) {
                                    C6510pB1 c6510pB12 = TX2.b((String) c6510pB1.P, j403.d()) ? c6510pB1 : null;
                                    if (c6510pB12 != null && (c1371Ne1 = (C1371Ne1) c6510pB12.O) != null) {
                                        h = obj3;
                                        F82 f82 = i;
                                        if (f82 != null) {
                                            f82.g(null);
                                        }
                                    }
                                }
                                c1371Ne1 = null;
                            }
                            if (c1371Ne1 == null) {
                                ga15 = ga13;
                                i10 = i5;
                                j5 = j6;
                                b402 = null;
                                da12 = da1;
                                obj4 = null;
                                ((C4625he1) interfaceC3872ee1).f(obj4);
                                if (b402 == null) {
                                }
                            } else {
                                V50 b2 = b();
                                C0652Gg1 c0652Gg1 = C0652Gg1.O;
                                b2.getClass();
                                InterfaceC5580lT c2 = AbstractC6588pV.c(b2, c0652Gg1);
                                FA1 fa1 = new FA1(interfaceC0543Ff03, c1371Ne1, null);
                                da1.Q = ga13;
                                da1.R = j403;
                                da1.S = obj3;
                                da1.T = interfaceC0543Ff03;
                                da1.U = interfaceC3872ee1;
                                da1.V = j7;
                                da1.W = j6;
                                da1.X = i5;
                                da1.Y = i6;
                                da1.b0 = 3;
                                h2 = KX2.h(c2, fa1, da1);
                                enumC7579tT = enumC7579tT;
                                if (h2 == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                B40 b403 = new B40(h2);
                                synchronized (e) {
                                }
                            }
                        } catch (Throwable th) {
                            synchronized (e) {
                                h = null;
                                c(j6);
                                throw th;
                            }
                        }
                    }
                }
            }
            if (i2 != 0) {
            }
        } catch (Throwable th2) {
            ((C4625he1) interfaceC3872ee1).f(null);
            throw th2;
        }
        ga1 = this;
        da1 = new DA1(ga1, cs);
        Object obj62 = da1.Z;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = da1.b0;
        ?? r52 = 0;
        Object obj72 = null;
    }
}
