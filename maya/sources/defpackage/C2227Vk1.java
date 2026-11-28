package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: Vk1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2227Vk1 implements E72 {
    public final InterfaceC7329sT N;
    public final E40 O;
    public final InterfaceC0439Ef0 P;
    public final InterfaceC0543Ff0 Q;
    public final InterfaceC0543Ff0 R;
    public final InterfaceC0543Ff0 S;
    public final InterfaceC0439Ef0 T;
    public final long U;
    public final long V;
    public final InterfaceC0439Ef0 W;
    public final InterfaceC0959Jf0 X;
    public final InterfaceC0543Ff0 Y;
    public final InterfaceC0439Ef0 Z;
    public final C4625he1 a0;
    public final AtomicInteger b0;
    public volatile boolean c0;
    public volatile long d0;
    public volatile String e0;
    public String f0;
    public C6420op1 g0;
    public final C6006nA1 h0;
    public volatile long i0;
    public long j0;
    public boolean k0;
    public boolean l0;
    public final TT1 m0;
    public int n0;
    public C8206vy2 o0;
    public InterfaceC7669tp1 p0;
    public String q0;
    public boolean r0;
    public boolean s0;

    public C2227Vk1(InterfaceC7329sT interfaceC7329sT, C6819qQ0 c6819qQ0, InterfaceC0543Ff0 interfaceC0543Ff0, C7981v41 c7981v41, C4495h8 c4495h8, Q7 q7, C6819qQ0 c6819qQ02) {
        GA1 ga1 = GA1.a;
        P31 p31 = P31.U;
        C6864qb1 c6864qb1 = C6864qb1.T;
        C1499Ok1 c1499Ok1 = C1499Ok1.V;
        this.N = interfaceC7329sT;
        this.O = ga1;
        this.P = c6819qQ0;
        this.Q = interfaceC0543Ff0;
        this.R = p31;
        this.S = c7981v41;
        this.T = c1499Ok1;
        this.U = 5000L;
        this.V = 180000L;
        this.W = c6864qb1;
        this.X = c4495h8;
        this.Y = q7;
        this.Z = c6819qQ02;
        this.a0 = SN2.a();
        this.b0 = new AtomicInteger();
        this.e0 = "";
        this.f0 = "";
        this.h0 = new C6006nA1();
        this.m0 = new TT1();
        this.n0 = -1;
        this.o0 = new C8206vy2(null, 3);
        this.p0 = C6920qp1.a;
        this.q0 = "";
    }

    public static String c(double d) {
        return String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
    }

    public final String a() {
        return ((Number) this.T.a()).longValue() < this.d0 ? this.e0 : "";
    }

    @Override // defpackage.E72
    public final void b() {
        if (this.c0) {
            return;
        }
        KX2.d(this.N, AbstractC7349sY.b, 0, new C2123Uk1(this, null), 2);
    }

    @Override // defpackage.E72
    public final void close() {
        this.c0 = true;
        ((GA1) this.O).a(this);
    }

    public final void d() {
        TT1 tt1 = this.m0;
        tt1.v = 1;
        tt1.h.b = 0;
        tt1.j = 0;
        tt1.l = 0;
        tt1.m.b = 0;
        tt1.n = false;
        tt1.o = 0;
        tt1.p = false;
        tt1.q = false;
        tt1.r = 0L;
        this.o0.d();
        C6006nA1 c6006nA1 = this.h0;
        c6006nA1.b = true;
        c6006nA1.c = -1L;
        c6006nA1.d = 0L;
        c6006nA1.e = 0L;
        c6006nA1.f = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x041d, code lost:
    
        if ((!defpackage.TX2.b(r7.d(), r13.d())) != false) goto L132;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0645  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x067c  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x039a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Object, TG1] */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Object, TG1] */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.lang.Object, TG1] */
    /* JADX WARN: Type inference failed for: r2v14, types: [op1, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, int i, boolean z, CS cs) {
        C1707Qk1 c1707Qk1;
        int i2;
        C4366gc1 c4366gc1;
        Object obj;
        C6420op1 c6420op1;
        Object obj2;
        Object obj3;
        long max;
        Object obj4;
        String str2;
        double d;
        Object rk1;
        String str3;
        C1707Qk1 c1707Qk12;
        J40 j40;
        int i3;
        List list;
        Object j;
        EnumC7579tT enumC7579tT;
        boolean z2;
        String str4;
        C2227Vk1 c2227Vk1;
        long j2;
        TG1 tg1;
        TG1 tg12;
        TG1 tg13;
        QG1 qg1;
        String str5;
        C6420op1 c6420op12;
        String str6;
        int i4;
        int i5;
        Object next;
        long j3;
        double d2;
        C6420op1 c6420op13;
        C6420op1 c6420op14;
        Object c6170np1;
        J40 j402;
        if (cs instanceof C1707Qk1) {
            c1707Qk1 = (C1707Qk1) cs;
            int i6 = c1707Qk1.h0;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                c1707Qk1.h0 = i6 - Integer.MIN_VALUE;
                C1707Qk1 c1707Qk13 = c1707Qk1;
                Object obj5 = c1707Qk13.f0;
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                i2 = c1707Qk13.h0;
                C4115fc1 c4115fc1 = C4115fc1.b;
                String str7 = "";
                if (i2 != 0) {
                    LX2.c(obj5);
                    if (this.c0) {
                        return new C4366gc1("closed");
                    }
                    String a = a();
                    if (a.length() <= 0) {
                        a = null;
                    }
                    if (a != null) {
                        return new C4366gc1(a);
                    }
                    if (this.i0 == 0) {
                        c4366gc1 = null;
                    } else {
                        long longValue = ((Number) this.T.a()).longValue();
                        if (longValue < this.i0 || longValue - this.j0 < 4000) {
                            this.j0 = longValue;
                            c4366gc1 = new C4366gc1(AbstractC2628Zg2.y(6).concat(": too_slow resting"));
                        } else {
                            this.i0 = 0L;
                            this.k0 = true;
                            C6006nA1 c6006nA1 = this.h0;
                            c6006nA1.b = true;
                            c6006nA1.c = -1L;
                            c6006nA1.d = 0L;
                            c6006nA1.e = 0L;
                            c6006nA1.f = false;
                            InterfaceC0543Ff0 interfaceC0543Ff0 = this.R;
                            C6420op1 c6420op15 = this.g0;
                            interfaceC0543Ff0.l("VOICE hunter_local back after rest rests=" + (c6420op15 != null ? c6420op15.d : 0));
                            c4366gc1 = null;
                        }
                    }
                    if (c4366gc1 != null) {
                        return c4366gc1;
                    }
                    InterfaceC3916ep1 interfaceC3916ep1 = (InterfaceC3916ep1) this.P.a();
                    if (!(interfaceC3916ep1 instanceof C3665dp1)) {
                        if (interfaceC3916ep1 instanceof C3415cp1) {
                            return f(((C3415cp1) interfaceC3916ep1).a);
                        }
                        throw new RuntimeException();
                    }
                    J40 j403 = ((C3665dp1) interfaceC3916ep1).a;
                    C6420op1 c6420op16 = this.g0;
                    if (c6420op16 == null) {
                        try {
                            obj = new Double(((Number) this.Y.l(j403)).doubleValue());
                        } catch (Throwable th) {
                            obj = new RK1(th);
                        }
                        Double d3 = new Double(0.5d);
                        boolean z3 = obj instanceof RK1;
                        Object obj6 = obj;
                        if (z3) {
                            obj6 = d3;
                        }
                        double doubleValue = ((Number) obj6).doubleValue();
                        ?? obj7 = new Object();
                        obj7.a = doubleValue;
                        obj7.b = doubleValue;
                        this.g0 = obj7;
                        c6420op1 = obj7;
                    } else {
                        c6420op1 = c6420op16;
                    }
                    C6534pH1 c6534pH1 = AbstractC6427or0.a;
                    String p0 = AbstractC1564Pa2.p0(1200, AbstractC6427or0.a(str, this.f0));
                    Map map = C1395Nk1.a;
                    InterfaceC1188Lk1 e = C1395Nk1.e(p0, "neutral", j403.c());
                    if (!(e instanceof C0876Ik1)) {
                        if (e.equals(C1084Kk1.a)) {
                            return c4115fc1;
                        }
                        if (!(e instanceof C0980Jk1)) {
                            throw new RuntimeException();
                        }
                        C0980Jk1 c0980Jk1 = (C0980Jk1) e;
                        this.R.l("VOICE hunter_local fault=SCRIPT started=false latin_words=" + c0980Jk1.a.size());
                        return new C4366gc1(AbstractC2628Zg2.y(4) + ": " + c0980Jk1.a.size() + " words in Latin letters");
                    }
                    List list2 = ((C0876Ik1) e).a;
                    InterfaceC7669tp1 a2 = j403.a();
                    if (!TX2.b(j403.b(), this.q0) || !TX2.b(a2, this.p0)) {
                        C7956uy2 i7 = DQ2.i(this.p0);
                        C7956uy2 i8 = DQ2.i(a2);
                        this.q0 = j403.b();
                        this.p0 = a2;
                        if (!TX2.b(i8, i7)) {
                            this.o0 = new C8206vy2(i8, 2);
                        }
                        if (!(a2 instanceof C6920qp1) || !TX2.b(i8, i7)) {
                            this.R.l(AbstractC3830eU.k("VOICE hunter_local ", DQ2.f(a2), " pack=", j403.b()));
                        }
                    }
                    boolean booleanValue = ((Boolean) this.W.a()).booleanValue();
                    if (booleanValue != this.r0) {
                        this.o0.d();
                        this.r0 = booleanValue;
                    }
                    long longValue2 = ((Number) this.T.a()).longValue();
                    Object obj8 = new Object();
                    Object obj9 = new Object();
                    ?? obj10 = new Object();
                    ?? obj11 = new Object();
                    ?? obj12 = new Object();
                    this.m0.d();
                    C6006nA1 c6006nA12 = this.h0;
                    c6006nA12.a(longValue2);
                    if (c6006nA12.b) {
                        obj2 = obj9;
                        max = c6006nA12.d / 1000;
                        obj3 = obj8;
                    } else {
                        obj2 = obj9;
                        obj3 = obj8;
                        max = Math.max(0L, (c6006nA12.e / 1000) - longValue2);
                    }
                    boolean z4 = max < 300;
                    long length = str.length() * 70;
                    if (max < 300) {
                        obj4 = obj3;
                        str2 = p0;
                        d = c6420op1.a;
                    } else {
                        obj4 = obj3;
                        str2 = p0;
                        d = c6420op1.b;
                    }
                    long round = Math.round(((d * 1.2d) - 1.0d) * length) - Math.max(0L, max);
                    long min = round >= 120 ? Math.min(round, 900L) : 0L;
                    try {
                        rk1 = (String) this.Z.a();
                    } catch (Throwable th2) {
                        rk1 = new RK1(th2);
                    }
                    boolean z5 = rk1 instanceof RK1;
                    Object obj13 = rk1;
                    if (z5) {
                        obj13 = "";
                    }
                    String p02 = AbstractC1564Pa2.p0(80, (String) obj13);
                    C6006nA1 c6006nA13 = this.h0;
                    c6006nA13.f = false;
                    c6006nA13.a(longValue2);
                    E40 e40 = this.O;
                    long j4 = this.U;
                    long j5 = this.V;
                    TG1 tg14 = obj2;
                    str3 = "closed";
                    long j6 = min;
                    String str8 = str2;
                    C6420op1 c6420op17 = c6420op1;
                    C1915Sk1 c1915Sk1 = new C1915Sk1(i, min, longValue2, max, this, obj4, obj12, obj11, tg14, obj10, str, (ArrayList) list2, z4);
                    c1707Qk12 = c1707Qk13;
                    c1707Qk12.Q = this;
                    c1707Qk12.R = str;
                    j40 = j403;
                    c1707Qk12.S = j40;
                    c1707Qk12.T = c6420op17;
                    c1707Qk12.U = str8;
                    c1707Qk12.V = list2;
                    QG1 qg12 = obj4;
                    c1707Qk12.W = qg12;
                    c1707Qk12.X = tg14;
                    c1707Qk12.Y = obj10;
                    c1707Qk12.Z = obj12;
                    c1707Qk12.a0 = p02;
                    c1707Qk12.b0 = i;
                    c1707Qk12.d0 = z;
                    c1707Qk12.c0 = z4 ? 1 : 0;
                    c1707Qk12.e0 = j6;
                    c1707Qk12.h0 = 1;
                    i3 = z4 ? 1 : 0;
                    list = list2;
                    j = ((GA1) e40).j(j40, this, j4, j5, c1915Sk1, c1707Qk12);
                    enumC7579tT = enumC7579tT2;
                    if (j == enumC7579tT) {
                        return enumC7579tT;
                    }
                    z2 = z;
                    str4 = p02;
                    c2227Vk1 = this;
                    j2 = j6;
                    tg1 = obj12;
                    tg12 = tg14;
                    tg13 = obj10;
                    qg1 = qg12;
                    str5 = str8;
                    c6420op12 = c6420op17;
                    str6 = str;
                    i4 = i;
                } else {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            LX2.c(obj5);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j7 = c1707Qk13.e0;
                    int i9 = c1707Qk13.c0;
                    z2 = c1707Qk13.d0;
                    i4 = c1707Qk13.b0;
                    String str9 = c1707Qk13.a0;
                    TG1 tg15 = c1707Qk13.Z;
                    TG1 tg16 = c1707Qk13.Y;
                    TG1 tg17 = c1707Qk13.X;
                    QG1 qg13 = c1707Qk13.W;
                    List list3 = c1707Qk13.V;
                    String str10 = c1707Qk13.U;
                    C6420op1 c6420op18 = c1707Qk13.T;
                    J40 j404 = c1707Qk13.S;
                    String str11 = c1707Qk13.R;
                    C2227Vk1 c2227Vk12 = c1707Qk13.Q;
                    LX2.c(obj5);
                    i3 = i9;
                    str3 = "closed";
                    qg1 = qg13;
                    list = list3;
                    tg13 = tg16;
                    c1707Qk12 = c1707Qk13;
                    str5 = str10;
                    j40 = j404;
                    str4 = str9;
                    tg12 = tg17;
                    c6420op12 = c6420op18;
                    tg1 = tg15;
                    enumC7579tT = enumC7579tT2;
                    j2 = j7;
                    c2227Vk1 = c2227Vk12;
                    j = obj5;
                    str6 = str11;
                }
                D40 d40 = (D40) j;
                long j8 = j2;
                c2227Vk1.h0.f = false;
                i5 = c2227Vk1.b0.get();
                C4115fc1 c4115fc12 = C4115fc1.a;
                if (i5 == i4) {
                    return c4115fc12;
                }
                if (c2227Vk1.c0) {
                    return new C4366gc1(str3);
                }
                if (TX2.b(d40, A40.a)) {
                    c2227Vk1.R.l("VOICE hunter_local fault=BUSY started=false still loading after " + c2227Vk1.U + "ms");
                    return new C4366gc1(AbstractC2628Zg2.y(3).concat(": the voice is still loading"));
                }
                if (d40 instanceof C40) {
                    if (!z2) {
                        InterfaceC8645xj1 interfaceC8645xj1 = ((C40) d40).a;
                        InterfaceC3916ep1 interfaceC3916ep12 = (InterfaceC3916ep1) c2227Vk1.P.a();
                        if (interfaceC8645xj1.equals(C8145vj1.a) || (interfaceC8645xj1 instanceof C7895uj1)) {
                            C3665dp1 c3665dp1 = interfaceC3916ep12 instanceof C3665dp1 ? (C3665dp1) interfaceC3916ep12 : null;
                            if (c3665dp1 != null) {
                                j402 = c3665dp1.a;
                                if (j402 != null) {
                                }
                            }
                        }
                    }
                    j402 = null;
                    if (j402 == null) {
                        return c2227Vk1.f(((C40) d40).a);
                    }
                    InterfaceC0543Ff0 interfaceC0543Ff02 = c2227Vk1.R;
                    String b = j40.b();
                    String b2 = j402.b();
                    String b3 = ((C40) d40).a.b();
                    StringBuilder o = AbstractC8195vw.o("VOICE hunter_local pack moved ", b, " -> ", b2, " (");
                    o.append(b3);
                    o.append("): the line is said with it");
                    interfaceC0543Ff02.l(o.toString());
                    c1707Qk12.Q = null;
                    c1707Qk12.R = null;
                    c1707Qk12.S = null;
                    c1707Qk12.T = null;
                    c1707Qk12.U = null;
                    c1707Qk12.V = null;
                    c1707Qk12.W = null;
                    c1707Qk12.X = null;
                    c1707Qk12.Y = null;
                    c1707Qk12.Z = null;
                    c1707Qk12.a0 = null;
                    c1707Qk12.h0 = 2;
                    obj5 = c2227Vk1.e(str6, i4, true, c1707Qk12);
                    return obj5 == enumC7579tT ? enumC7579tT : obj5;
                }
                if (!(d40 instanceof B40)) {
                    throw new RuntimeException();
                }
                D72 d72 = (D72) ((B40) d40).a;
                if (!qg1.N) {
                    C2227Vk1 c2227Vk13 = c2227Vk1;
                    if (d72 instanceof A72) {
                        return c2227Vk13.f(new C6646pj1(((A72) d72).a));
                    }
                    if (TX2.b(d72, C8994z72.a)) {
                        return c4115fc12;
                    }
                    if (TX2.b(d72, B72.a) ? true : TX2.b(d72, C72.a)) {
                        return c4115fc1;
                    }
                    throw new RuntimeException();
                }
                C1486Oh0 c1486Oh0 = new C1486Oh0(C6534pH1.c(AbstractC6427or0.a, str5));
                if (c1486Oh0.hasNext()) {
                    next = c1486Oh0.next();
                    while (c1486Oh0.hasNext()) {
                        next = c1486Oh0.next();
                    }
                } else {
                    next = null;
                }
                C3577dT0 c3577dT0 = (C3577dT0) next;
                String group = c3577dT0 != null ? c3577dT0.a.group() : null;
                if (group != null) {
                    c2227Vk1.f0 = group;
                }
                long j9 = (tg12.N * 1000) / 48000;
                double d4 = j9 > 0 ? tg1.N / j9 : 0.0d;
                C2625Zg d5 = c2227Vk1.m0.d();
                C6006nA1 c6006nA14 = c2227Vk1.h0;
                int i10 = c6006nA14.g;
                long j10 = c6006nA14.h;
                J40 j405 = j40;
                c6006nA14.g = 0;
                c6006nA14.h = 0L;
                c6006nA14.i = 0L;
                InterfaceC0543Ff0 interfaceC0543Ff03 = c2227Vk1.R;
                int size = list.size();
                long j11 = tg1.N;
                String c = c(d4);
                double d6 = d4;
                long j12 = (tg13.N * 1000) / 48000;
                long j13 = d5.a;
                C2227Vk1 c2227Vk14 = c2227Vk1;
                int i11 = d5.c;
                long j14 = d5.b;
                boolean z6 = i3 != 0;
                if (i3 != 0) {
                    j3 = j14;
                    d2 = c6420op12.a;
                } else {
                    j3 = j14;
                    d2 = c6420op12.b;
                }
                String c2 = c(d2);
                String concat = str4.length() > 0 ? " ".concat(str4) : "";
                boolean z7 = d72 instanceof A72;
                if (z7) {
                    c6420op13 = c6420op12;
                    str7 = " ended_early=".concat(AbstractC1564Pa2.p0(60, ((A72) d72).a));
                } else {
                    c6420op13 = c6420op12;
                }
                String str12 = str7;
                StringBuilder sb = new StringBuilder("VOICE hunter_local line segs=");
                sb.append(size);
                sb.append(" audio_ms=");
                sb.append(j9);
                YK1.f(sb, " gen_ms=", j11, " rtf=");
                sb.append(c);
                sb.append(" played_ms=");
                sb.append(j12);
                YK1.f(sb, " trimmed_ms=", j13, " joins=");
                sb.append(i11);
                sb.append(" wait_ms=");
                sb.append(j3);
                YK1.f(sb, " dry_ms=", j10, " dries=");
                sb.append(i10);
                sb.append(" hold_ms=");
                sb.append(j8);
                sb.append(" first=");
                sb.append(z6);
                sb.append(" pace=");
                sb.append(c2);
                sb.append(concat);
                sb.append(str12);
                interfaceC0543Ff03.l(sb.toString());
                if (z7) {
                    c2227Vk14.d();
                }
                boolean z8 = i3 != 0;
                c6420op13.getClass();
                if (j9 < 1000 || d6 <= 0.0d) {
                    c6420op14 = c6420op13;
                } else {
                    c6420op14 = c6420op13;
                    if (z8) {
                        double d7 = c6420op14.a;
                        double d8 = d6 - d7;
                        c6420op14.a = (d6 > d7 ? d8 * 0.6d : d8 * 0.25d) + d7;
                    } else {
                        double d9 = c6420op14.b;
                        double d10 = d6 - d9;
                        c6420op14.b = (d6 > d9 ? d10 * 0.6d : d10 * 0.25d) + d9;
                    }
                }
                C5920mp1 c5920mp1 = C5920mp1.a;
                C5670lp1 c5670lp1 = C5670lp1.a;
                if (j10 < 250) {
                    c6420op14.c = 0;
                } else {
                    int i12 = c6420op14.c + 1;
                    c6420op14.c = i12;
                    if (i12 >= 3) {
                        c6420op14.c = 0;
                        int i13 = c6420op14.d;
                        if (i13 >= 3) {
                            c6170np1 = c5670lp1;
                        } else {
                            long j15 = C6420op1.e[Math.min(i13, 2)];
                            int i14 = c6420op14.d + 1;
                            c6420op14.d = i14;
                            c6170np1 = new C6170np1(i14, j15);
                        }
                        if (c6170np1.equals(c5920mp1)) {
                            try {
                                if (c6170np1 instanceof C6170np1) {
                                    c2227Vk14.k0 = false;
                                    C6170np1 c6170np12 = (C6170np1) c6170np1;
                                    Object obj14 = c6170np1;
                                    c2227Vk14.i0 = ((Number) c2227Vk14.T.a()).longValue() + c6170np12.a;
                                    c2227Vk14.j0 = ((Number) c2227Vk14.T.a()).longValue();
                                    c2227Vk14.R.l("VOICE hunter_local resting rest_ms=" + c6170np12.a + " rests=" + c6170np12.b + " rtf=" + c(d6) + " dry_ms=" + j10 + " pace=" + c(c6420op14.a) + "/" + c(c6420op14.b));
                                    if (!c2227Vk14.l0) {
                                        c2227Vk14.l0 = true;
                                        c2227Vk14.S.l(PO2.g(new C8395wj1(d6, ((C6170np1) obj14).a)));
                                    }
                                } else if (c6170np1.equals(c5670lp1)) {
                                    c2227Vk14.i0 = 0L;
                                    c2227Vk14.f(new C8395wj1(d6, 0L));
                                    if (!c2227Vk14.s0) {
                                        c2227Vk14.s0 = true;
                                        c2227Vk14.X.j(j405, Double.valueOf(d6));
                                    }
                                }
                            } catch (Throwable unused) {
                            }
                        } else if (c2227Vk14.k0 && j10 < 250) {
                            c2227Vk14.k0 = false;
                            InterfaceC0543Ff0 interfaceC0543Ff04 = c2227Vk14.R;
                            int i15 = c6420op14.d;
                            String c3 = c(d6);
                            String c4 = c(c6420op14.a);
                            String c5 = c(c6420op14.b);
                            StringBuilder l = AbstractC8195vw.l("VOICE hunter_local recovered after rest rests=", i15, " rtf=", c3, " pace=");
                            l.append(c4);
                            l.append("/");
                            l.append(c5);
                            interfaceC0543Ff04.l(l.toString());
                        }
                        return C4115fc1.c;
                    }
                }
                c6170np1 = c5920mp1;
                if (c6170np1.equals(c5920mp1)) {
                }
                return C4115fc1.c;
            }
        }
        c1707Qk1 = new C1707Qk1(this, cs);
        C1707Qk1 c1707Qk132 = c1707Qk1;
        Object obj52 = c1707Qk132.f0;
        EnumC7579tT enumC7579tT22 = EnumC7579tT.N;
        i2 = c1707Qk132.h0;
        C4115fc1 c4115fc13 = C4115fc1.b;
        String str72 = "";
        if (i2 != 0) {
        }
        D40 d402 = (D40) j;
        long j82 = j2;
        c2227Vk1.h0.f = false;
        i5 = c2227Vk1.b0.get();
        C4115fc1 c4115fc122 = C4115fc1.a;
        if (i5 == i4) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x006f, code lost:
    
        if (defpackage.AbstractC2396Xa2.u(r6.e0, defpackage.AbstractC2628Zg2.r(r7.a), false) == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C4366gc1 f(InterfaceC8645xj1 interfaceC8645xj1) {
        C1548Ow2 a = interfaceC8645xj1.a();
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.R;
        int i = a.a;
        interfaceC0543Ff0.l("VOICE hunter_local fault=" + AbstractC2628Zg2.y(i) + " started=false " + AbstractC1564Pa2.p0(120, a.b));
        int i2 = a.a;
        String str = AbstractC2628Zg2.y(i2) + ": " + AbstractC1564Pa2.p0(80, a.b);
        if (a.c > 0) {
            boolean z = a().length() == 0;
            this.d0 = ((Number) this.T.a()).longValue() + a.c;
            this.e0 = str;
            if (z) {
                this.R.l("VOICE hunter_local standing down for " + (a.c / 1000) + "s: " + str);
                try {
                    this.S.l(a);
                } catch (Throwable unused) {
                }
            }
        }
        return new C4366gc1(str);
    }

    @Override // defpackage.E72
    public final void g() {
        this.b0.incrementAndGet();
        ((GA1) this.O).a(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0092 A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:12:0x002d, B:13:0x0088, B:15:0x0092), top: B:11:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0069 A[Catch: all -> 0x006f, TryCatch #1 {all -> 0x006f, blocks: (B:27:0x005f, B:29:0x0069, B:30:0x0074), top: B:26:0x005f }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0083 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // defpackage.E72
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(String str, CS cs) {
        C2019Tk1 c2019Tk1;
        EnumC7579tT enumC7579tT;
        int i;
        C4625he1 c4625he1;
        C2227Vk1 c2227Vk1;
        Throwable th;
        InterfaceC3872ee1 interfaceC3872ee1;
        int i2;
        Object e;
        C2227Vk1 c2227Vk12;
        AbstractC4617hc1 abstractC4617hc1;
        try {
            if (cs instanceof C2019Tk1) {
                c2019Tk1 = (C2019Tk1) cs;
                int i3 = c2019Tk1.V;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    c2019Tk1.V = i3 - Integer.MIN_VALUE;
                    Object obj = c2019Tk1.T;
                    enumC7579tT = EnumC7579tT.N;
                    i = c2019Tk1.V;
                    if (i != 0) {
                        LX2.c(obj);
                        c2019Tk1.Q = this;
                        c2019Tk1.R = str;
                        c4625he1 = this.a0;
                        c2019Tk1.S = c4625he1;
                        c2019Tk1.V = 1;
                        if (c4625he1.d(c2019Tk1, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c2227Vk1 = this;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            interfaceC3872ee1 = (InterfaceC3872ee1) c2019Tk1.R;
                            c2227Vk12 = c2019Tk1.Q;
                            try {
                                LX2.c(obj);
                                abstractC4617hc1 = (AbstractC4617hc1) obj;
                                if (!TX2.b(abstractC4617hc1, C4115fc1.c)) {
                                    c2227Vk12.d();
                                }
                                ((C4625he1) interfaceC3872ee1).f(null);
                                return abstractC4617hc1;
                            } catch (Throwable th2) {
                                th = th2;
                                ((C4625he1) interfaceC3872ee1).f(null);
                                throw th;
                            }
                        }
                        C4625he1 c4625he12 = c2019Tk1.S;
                        String str2 = (String) c2019Tk1.R;
                        c2227Vk1 = c2019Tk1.Q;
                        LX2.c(obj);
                        c4625he1 = c4625he12;
                        str = str2;
                    }
                    i2 = c2227Vk1.b0.get();
                    if (c2227Vk1.n0 != i2) {
                        c2227Vk1.d();
                        c2227Vk1.n0 = i2;
                    }
                    c2019Tk1.Q = c2227Vk1;
                    c2019Tk1.R = c4625he1;
                    c2019Tk1.S = null;
                    c2019Tk1.V = 2;
                    e = c2227Vk1.e(str, i2, false, c2019Tk1);
                    if (e != enumC7579tT) {
                        return enumC7579tT;
                    }
                    c2227Vk12 = c2227Vk1;
                    C4625he1 c4625he13 = c4625he1;
                    obj = e;
                    interfaceC3872ee1 = c4625he13;
                    abstractC4617hc1 = (AbstractC4617hc1) obj;
                    if (!TX2.b(abstractC4617hc1, C4115fc1.c)) {
                    }
                    ((C4625he1) interfaceC3872ee1).f(null);
                    return abstractC4617hc1;
                }
            }
            i2 = c2227Vk1.b0.get();
            if (c2227Vk1.n0 != i2) {
            }
            c2019Tk1.Q = c2227Vk1;
            c2019Tk1.R = c4625he1;
            c2019Tk1.S = null;
            c2019Tk1.V = 2;
            e = c2227Vk1.e(str, i2, false, c2019Tk1);
            if (e != enumC7579tT) {
            }
        } catch (Throwable th3) {
            C4625he1 c4625he14 = c4625he1;
            th = th3;
            interfaceC3872ee1 = c4625he14;
            ((C4625he1) interfaceC3872ee1).f(null);
            throw th;
        }
        c2019Tk1 = new C2019Tk1(this, cs);
        Object obj2 = c2019Tk1.T;
        enumC7579tT = EnumC7579tT.N;
        i = c2019Tk1.V;
        if (i != 0) {
        }
    }
}
