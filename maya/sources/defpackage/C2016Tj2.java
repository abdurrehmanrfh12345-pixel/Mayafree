package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: Tj2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2016Tj2 extends AbstractC0112Bb1 implements OD0, Z00, InterfaceC7081rT1 {
    public C9119zd a0;
    public C6655pl2 b0;
    public InterfaceC0119Bd0 c0;
    public InterfaceC0543Ff0 d0;
    public int e0;
    public boolean f0;
    public int g0;
    public int h0;
    public List i0;
    public InterfaceC0543Ff0 j0;
    public C3824eS1 k0;
    public InterfaceC4296gL l0;
    public InterfaceC0543Ff0 m0;
    public Map n0;
    public C2299Wc1 o0;
    public C1912Sj2 p0;
    public C1808Rj2 q0;

    public C2016Tj2(C9119zd c9119zd, C6655pl2 c6655pl2, InterfaceC0119Bd0 interfaceC0119Bd0, InterfaceC0543Ff0 interfaceC0543Ff0, int i, boolean z, int i2, int i3, List list, InterfaceC0543Ff0 interfaceC0543Ff02, C3824eS1 c3824eS1, InterfaceC4296gL interfaceC4296gL, InterfaceC0543Ff0 interfaceC0543Ff03) {
        this.a0 = c9119zd;
        this.b0 = c6655pl2;
        this.c0 = interfaceC0119Bd0;
        this.d0 = interfaceC0543Ff0;
        this.e0 = i;
        this.f0 = z;
        this.g0 = i2;
        this.h0 = i3;
        this.i0 = list;
        this.j0 = interfaceC0543Ff02;
        this.k0 = c3824eS1;
        this.l0 = interfaceC4296gL;
        this.m0 = interfaceC0543Ff03;
    }

    @Override // defpackage.InterfaceC7081rT1
    public final void N(C6332oT1 c6332oT1) {
        C1912Sj2 c1912Sj2 = this.p0;
        if (c1912Sj2 == null) {
            c1912Sj2 = new C1912Sj2(this, 0);
            this.p0 = c1912Sj2;
        }
        C9119zd c9119zd = this.a0;
        WA0[] wa0Arr = AbstractC9081zT1.a;
        c6332oT1.f(C8581xT1.u, Collections.singletonList(c9119zd));
        C1808Rj2 c1808Rj2 = this.q0;
        if (c1808Rj2 != null) {
            C9119zd c9119zd2 = c1808Rj2.b;
            AT1 at1 = C8581xT1.v;
            WA0[] wa0Arr2 = AbstractC9081zT1.a;
            WA0 wa0 = wa0Arr2[14];
            at1.a(c6332oT1, c9119zd2);
            boolean z = c1808Rj2.c;
            AT1 at12 = C8581xT1.w;
            WA0 wa02 = wa0Arr2[15];
            at12.a(c6332oT1, Boolean.valueOf(z));
        }
        c6332oT1.f(AbstractC6082nT1.j, new I0(null, new C1912Sj2(this, 1)));
        c6332oT1.f(AbstractC6082nT1.k, new I0(null, new C1912Sj2(this, 2)));
        c6332oT1.f(AbstractC6082nT1.l, new I0(null, new C5776mF1(this, 23)));
        AbstractC9081zT1.c(c6332oT1, c1912Sj2);
    }

    public final void Q0(boolean z, boolean z2, boolean z3, boolean z4) {
        if (z2 || z3 || z4) {
            C2299Wc1 R0 = R0();
            C9119zd c9119zd = this.a0;
            C6655pl2 c6655pl2 = this.b0;
            InterfaceC0119Bd0 interfaceC0119Bd0 = this.c0;
            int i = this.e0;
            boolean z5 = this.f0;
            int i2 = this.g0;
            int i3 = this.h0;
            List list = this.i0;
            R0.a = c9119zd;
            R0.b = c6655pl2;
            R0.c = interfaceC0119Bd0;
            R0.d = i;
            R0.e = z5;
            R0.f = i2;
            R0.g = i3;
            R0.h = list;
            R0.l = null;
            R0.n = null;
            R0.p = -1;
            R0.o = -1;
        }
        if (this.Z) {
            if (z2 || (z && this.p0 != null)) {
                AbstractC3102bZ2.c(this);
            }
            if (z2 || z3 || z4) {
                KY2.g(this);
                AbstractC4044fK2.d(this);
            }
            if (z) {
                AbstractC4044fK2.d(this);
            }
        }
    }

    public final C2299Wc1 R0() {
        if (this.o0 == null) {
            this.o0 = new C2299Wc1(this.a0, this.b0, this.c0, this.e0, this.f0, this.g0, this.h0, this.i0);
        }
        return this.o0;
    }

    public final C2299Wc1 S0(PW pw) {
        C2299Wc1 c2299Wc1;
        C1808Rj2 c1808Rj2 = this.q0;
        if (c1808Rj2 != null && c1808Rj2.c && (c2299Wc1 = c1808Rj2.d) != null) {
            c2299Wc1.c(pw);
            return c2299Wc1;
        }
        C2299Wc1 R0 = R0();
        R0.c(pw);
        return R0;
    }

    public final boolean T0(InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02, C3824eS1 c3824eS1, InterfaceC0543Ff0 interfaceC0543Ff03) {
        boolean z;
        if (this.d0 != interfaceC0543Ff0) {
            this.d0 = interfaceC0543Ff0;
            z = true;
        } else {
            z = false;
        }
        if (this.j0 != interfaceC0543Ff02) {
            this.j0 = interfaceC0543Ff02;
            z = true;
        }
        if (!TX2.b(this.k0, c3824eS1)) {
            this.k0 = c3824eS1;
            z = true;
        }
        if (this.m0 == interfaceC0543Ff03) {
            return z;
        }
        this.m0 = interfaceC0543Ff03;
        return true;
    }

    public final boolean U0(C6655pl2 c6655pl2, List list, int i, int i2, boolean z, InterfaceC0119Bd0 interfaceC0119Bd0, int i3) {
        boolean z2 = !this.b0.c(c6655pl2);
        this.b0 = c6655pl2;
        if (!TX2.b(this.i0, list)) {
            this.i0 = list;
            z2 = true;
        }
        if (this.h0 != i) {
            this.h0 = i;
            z2 = true;
        }
        if (this.g0 != i2) {
            this.g0 = i2;
            z2 = true;
        }
        if (this.f0 != z) {
            this.f0 = z;
            z2 = true;
        }
        if (!TX2.b(this.c0, interfaceC0119Bd0)) {
            this.c0 = interfaceC0119Bd0;
            z2 = true;
        }
        if (EO2.a(this.e0, i3)) {
            return z2;
        }
        this.e0 = i3;
        return true;
    }

    public final boolean V0(C9119zd c9119zd) {
        boolean z = true;
        boolean z2 = !TX2.b(this.a0.N, c9119zd.N);
        boolean z3 = !this.a0.b().equals(c9119zd.b());
        List list = this.a0.P;
        List list2 = H30.N;
        if (list == null) {
            list = list2;
        }
        List list3 = c9119zd.P;
        if (list3 != null) {
            list2 = list3;
        }
        boolean z4 = !list.equals(list2);
        boolean z5 = !TX2.b(this.a0.Q, c9119zd.Q);
        if (!z2 && !z3 && !z4 && !z5) {
            z = false;
        }
        if (z) {
            this.a0 = c9119zd;
        }
        if (z2) {
            this.q0 = null;
        }
        return z;
    }

    @Override // defpackage.OD0
    public final int b(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return AbstractC5297kK2.a(S0(interfaceC5459kz0).d(interfaceC5459kz0.getLayoutDirection()).c());
    }

    @Override // defpackage.OD0
    public final int c(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return AbstractC5297kK2.a(S0(interfaceC5459kz0).d(interfaceC5459kz0.getLayoutDirection()).a());
    }

    @Override // defpackage.Z00
    public final void e(WD0 wd0) {
        WR1 wr1;
        C2332Wk2 c2332Wk2;
        if (this.Z) {
            C3824eS1 c3824eS1 = this.k0;
            if (c3824eS1 != null && (wr1 = (WR1) ((DS1) c3824eS1.O).a().e(c3824eS1.N)) != null) {
                VR1 vr1 = wr1.b;
                VR1 vr12 = wr1.a;
                boolean z = wr1.c;
                int i = !z ? vr12.b : vr1.b;
                int i2 = !z ? vr1.b : vr12.b;
                if (i != i2) {
                    C2507Yc1 c2507Yc1 = c3824eS1.R;
                    int b = (c2507Yc1 == null || (c2332Wk2 = (C2332Wk2) c2507Yc1.c.a()) == null) ? 0 : c2507Yc1.b(c2332Wk2);
                    if (i > b) {
                        i = b;
                    }
                    if (i2 > b) {
                        i2 = b;
                    }
                    C2332Wk2 c2332Wk22 = (C2332Wk2) c3824eS1.Q.P;
                    C0526Fb k = c2332Wk22 != null ? c2332Wk22.k(i, i2) : null;
                    if (k != null) {
                        C2332Wk2 c2332Wk23 = (C2332Wk2) c3824eS1.Q.P;
                        if (c2332Wk23 == null || EO2.a(c2332Wk23.a.f, 3) || !c2332Wk23.d()) {
                            InterfaceC2712a10.O(wd0, k, c3824eS1.P, null, 60);
                        } else {
                            float d = C5716m02.d(wd0.N.d());
                            C3954ez c3954ez = wd0.N;
                            float b2 = C5716m02.b(c3954ez.d());
                            C4526hF2 c4526hF2 = c3954ez.O;
                            long C = c4526hF2.C();
                            c4526hF2.t().o();
                            try {
                                ((CP) c4526hF2.O).p(0.0f, 0.0f, d, b2, 1);
                                InterfaceC2712a10.O(wd0, k, c3824eS1.P, null, 60);
                            } finally {
                                AbstractC5894mj.r(c4526hF2, C);
                            }
                        }
                    }
                }
            }
            InterfaceC2489Xy t = wd0.N.O.t();
            C2332Wk2 c2332Wk24 = S0(wd0).n;
            if (c2332Wk24 == null) {
                throw new IllegalStateException("You must call layoutWithConstraints first");
            }
            boolean z2 = c2332Wk24.d() && !EO2.a(this.e0, 3);
            if (z2) {
                long j = c2332Wk24.c;
                WF1 a = XU2.a(0L, KZ2.a((int) (j >> 32), (int) (j & 4294967295L)));
                t.o();
                InterfaceC2489Xy.n(t, a);
            }
            try {
                C7494t72 c7494t72 = this.b0.a;
                C2224Vj2 c2224Vj2 = c7494t72.m;
                if (c2224Vj2 == null) {
                    c2224Vj2 = C2224Vj2.b;
                }
                C2224Vj2 c2224Vj22 = c2224Vj2;
                C4601hY1 c4601hY1 = c7494t72.n;
                if (c4601hY1 == null) {
                    c4601hY1 = C4601hY1.d;
                }
                C4601hY1 c4601hY12 = c4601hY1;
                AbstractC3213c10 abstractC3213c10 = c7494t72.p;
                if (abstractC3213c10 == null) {
                    abstractC3213c10 = C1770Ra0.a;
                }
                AbstractC3213c10 abstractC3213c102 = abstractC3213c10;
                AbstractC1321Ms b3 = c7494t72.a.b();
                C2091Uc1 c2091Uc1 = c2332Wk24.b;
                if (b3 != null) {
                    c2091Uc1.i(t, b3, this.b0.a.a.c(), c4601hY12, c2224Vj22, abstractC3213c102, 3);
                } else {
                    InterfaceC4296gL interfaceC4296gL = this.l0;
                    long a2 = interfaceC4296gL != null ? interfaceC4296gL.a() : ZK.h;
                    if (a2 == 16) {
                        a2 = this.b0.b() != 16 ? this.b0.b() : ZK.b;
                    }
                    C2091Uc1.h(c2091Uc1, t, a2, c4601hY12, c2224Vj22, abstractC3213c102, 0, 32);
                }
                if (z2) {
                    t.k();
                }
                C1808Rj2 c1808Rj2 = this.q0;
                if (!((c1808Rj2 == null || !c1808Rj2.c) ? AbstractC4044fK2.c(this.a0) : false)) {
                    List list = this.i0;
                    if (list == null || list.isEmpty()) {
                        return;
                    }
                }
                wd0.b();
            } catch (Throwable th) {
                if (z2) {
                    t.k();
                }
                throw th;
            }
        }
    }

    @Override // defpackage.OD0
    public final int g(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return S0(interfaceC5459kz0).a(i, interfaceC5459kz0.getLayoutDirection());
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x014d  */
    @Override // defpackage.OD0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final J61 h(K61 k61, F61 f61, long j) {
        boolean z;
        C2332Wk2 c2332Wk2;
        InterfaceC0543Ff0 interfaceC0543Ff0;
        C2299Wc1 S0 = S0(k61);
        HD0 layoutDirection = k61.getLayoutDirection();
        if (S0.g > 1) {
            W91 d = AbstractC4793iJ2.d(S0.i, layoutDirection, S0.b, S0.k, S0.c);
            S0.i = d;
            j = d.a(S0.g, j);
        }
        C2332Wk2 c2332Wk22 = S0.n;
        if (c2332Wk22 != null) {
            C2091Uc1 c2091Uc1 = c2332Wk22.b;
            if (!c2091Uc1.a.b()) {
                C2228Vk2 c2228Vk2 = c2332Wk22.a;
                if (layoutDirection == c2228Vk2.h) {
                    long j2 = c2228Vk2.j;
                    if (JQ.c(j, j2) || (JQ.i(j) == JQ.i(j2) && JQ.h(j) >= c2091Uc1.e && !c2091Uc1.c)) {
                        if (JQ.c(j, S0.n.a.j)) {
                            z = false;
                            c2332Wk2 = S0.n;
                            if (c2332Wk2 == null) {
                                throw new IllegalStateException("You must call layoutWithConstraints first");
                            }
                            c2332Wk2.b.a.b();
                            if (z) {
                                AbstractC4793iJ2.e(this, 2).f1();
                                InterfaceC0543Ff0 interfaceC0543Ff02 = this.d0;
                                if (interfaceC0543Ff02 != null) {
                                    interfaceC0543Ff02.l(c2332Wk2);
                                }
                                C3824eS1 c3824eS1 = this.k0;
                                if (c3824eS1 != null) {
                                    C2332Wk2 c2332Wk23 = (C2332Wk2) c3824eS1.Q.P;
                                    if (c2332Wk23 != null && !TX2.b(c2332Wk23.a.a, c2332Wk2.a.a) && (interfaceC0543Ff0 = ((DS1) c3824eS1.O).i) != null) {
                                        interfaceC0543Ff0.l(Long.valueOf(c3824eS1.N));
                                    }
                                    c3824eS1.Q = C7700tx0.z(c3824eS1.Q, null, c2332Wk2, 1);
                                }
                                Map map = this.n0;
                                if (map == null) {
                                    map = new LinkedHashMap(2);
                                }
                                map.put(S8.a, Integer.valueOf(Math.round(c2332Wk2.d)));
                                map.put(S8.b, Integer.valueOf(Math.round(c2332Wk2.e)));
                                this.n0 = map;
                            }
                            InterfaceC0543Ff0 interfaceC0543Ff03 = this.j0;
                            if (interfaceC0543Ff03 != null) {
                                interfaceC0543Ff03.l(c2332Wk2.f);
                            }
                            long j3 = c2332Wk2.c;
                            int i = (int) (j3 >> 32);
                            int i2 = (int) (j3 & 4294967295L);
                            int min = Math.min(i, 262142);
                            int i3 = Reader.READ_DONE;
                            int min2 = i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i, 262142);
                            int d2 = I03.d(min2 == Integer.MAX_VALUE ? min : min2);
                            if (i2 != Integer.MAX_VALUE) {
                                i3 = Math.min(d2, i2);
                            }
                            return k61.o(i, i2, this.n0, new C2189Vb(f61.b(I03.a(min, min2, Math.min(d2, i2), i3)), 11));
                        }
                        S0.n = S0.e(layoutDirection, j, S0.n.b);
                        z = true;
                        c2332Wk2 = S0.n;
                        if (c2332Wk2 == null) {
                        }
                    }
                }
            }
        }
        S0.n = S0.e(layoutDirection, j, S0.b(j, layoutDirection));
        z = true;
        c2332Wk2 = S0.n;
        if (c2332Wk2 == null) {
        }
    }

    @Override // defpackage.OD0
    public final int i(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return S0(interfaceC5459kz0).a(i, interfaceC5459kz0.getLayoutDirection());
    }

    @Override // defpackage.InterfaceC7081rT1
    public final boolean n0() {
        return true;
    }
}
