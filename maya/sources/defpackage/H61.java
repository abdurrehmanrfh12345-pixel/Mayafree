package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class H61 {
    public final UD0 a;
    public boolean c;
    public boolean d;
    public JQ i;
    public final WW b = new WW(6);
    public final C6527pF2 e = new C6527pF2(10);
    public final C2199Vd1 f = new C2199Vd1(new UD0[16]);
    public final long g = 1;
    public final C2199Vd1 h = new C2199Vd1(new G61[16]);

    public H61(UD0 ud0) {
        this.a = ud0;
    }

    public static boolean b(UD0 ud0, JQ jq) {
        boolean I0;
        UD0 ud02 = ud0.P;
        if (ud02 == null) {
            return false;
        }
        C3016bE0 c3016bE0 = ud0.k0;
        if (jq != null) {
            if (ud02 != null) {
                I0 = c3016bE0.s.I0(jq.a);
            }
            I0 = false;
        } else {
            ZD0 zd0 = c3016bE0.s;
            JQ jq2 = zd0 != null ? zd0.Z : null;
            if (jq2 != null && ud02 != null) {
                I0 = zd0.I0(jq2.a);
            }
            I0 = false;
        }
        UD0 s = ud0.s();
        if (I0 && s != null) {
            if (s.P == null) {
                UD0.U(s, false, 3);
            } else if (ud0.q() == 1) {
                UD0.S(s, false, 3);
            } else if (ud0.q() == 2) {
                s.R(false);
            }
        }
        return I0;
    }

    public static boolean c(UD0 ud0, JQ jq) {
        boolean M = jq != null ? ud0.M(jq) : UD0.N(ud0);
        UD0 s = ud0.s();
        if (M && s != null) {
            int i = ud0.k0.r.X;
            if (i == 1) {
                UD0.U(s, false, 3);
            } else if (i == 2) {
                s.T(false);
            }
        }
        return M;
    }

    public static boolean h(UD0 ud0) {
        return ud0.k0.d && i(ud0);
    }

    public static boolean i(UD0 ud0) {
        C2765aE0 c2765aE0 = ud0.k0.r;
        return c2765aE0.X == 1 || c2765aE0.h0.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x002a, code lost:
    
        if (r4 < r7) goto L9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) {
        Object[] objArr;
        C6527pF2 c6527pF2 = this.e;
        if (z) {
            C2199Vd1 c2199Vd1 = (C2199Vd1) c6527pF2.O;
            c2199Vd1.h();
            UD0 ud0 = this.a;
            c2199Vd1.c(ud0);
            ud0.s0 = true;
        }
        C6108na c6108na = C6108na.f;
        C2199Vd1 c2199Vd12 = (C2199Vd1) c6527pF2.O;
        Arrays.sort(c2199Vd12.N, 0, c2199Vd12.P, c6108na);
        int i = c2199Vd12.P;
        UD0[] ud0Arr = (UD0[]) c6527pF2.P;
        if (ud0Arr != null) {
            int length = ud0Arr.length;
            objArr = ud0Arr;
        }
        objArr = new UD0[Math.max(16, i)];
        c6527pF2.P = null;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = c2199Vd12.N[i2];
        }
        c2199Vd12.h();
        for (int i3 = i - 1; -1 < i3; i3--) {
            UD0 ud02 = objArr[i3];
            if (ud02.s0) {
                C6527pF2.c(ud02);
            }
        }
        c6527pF2.P = objArr;
    }

    public final void d() {
        C2199Vd1 c2199Vd1 = this.h;
        if (c2199Vd1.m()) {
            int i = c2199Vd1.P;
            if (i > 0) {
                Object[] objArr = c2199Vd1.N;
                int i2 = 0;
                do {
                    G61 g61 = (G61) objArr[i2];
                    if (g61.a.E()) {
                        boolean z = g61.b;
                        boolean z2 = g61.c;
                        UD0 ud0 = g61.a;
                        if (z) {
                            UD0.S(ud0, z2, 2);
                        } else {
                            UD0.U(ud0, z2, 2);
                        }
                    }
                    i2++;
                } while (i2 < i);
            }
            c2199Vd1.h();
        }
    }

    public final void e(UD0 ud0) {
        C2199Vd1 v = ud0.v();
        int i = v.P;
        if (i > 0) {
            Object[] objArr = v.N;
            int i2 = 0;
            do {
                UD0 ud02 = (UD0) objArr[i2];
                if (TX2.b(ud02.G(), Boolean.TRUE) && !ud02.t0) {
                    if (this.b.g(ud02, true)) {
                        ud02.H();
                    }
                    e(ud02);
                }
                i2++;
            } while (i2 < i);
        }
    }

    public final void f(UD0 ud0, boolean z) {
        WW ww = this.b;
        if (((C3416cp2) ((C4862ib) (z ? ww.O : ww.P)).Q).isEmpty()) {
            return;
        }
        if (!this.c) {
            EX2.e("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
            throw null;
        }
        if (!(z ? ud0.k0.g : ud0.k0.d)) {
            g(ud0, z);
        } else {
            EX2.d("node not yet measured");
            throw null;
        }
    }

    public final void g(UD0 ud0, boolean z) {
        ZD0 zd0;
        VD0 vd0;
        C2199Vd1 v = ud0.v();
        int i = v.P;
        WW ww = this.b;
        if (i > 0) {
            Object[] objArr = v.N;
            int i2 = 0;
            do {
                UD0 ud02 = (UD0) objArr[i2];
                if ((!z && i(ud02)) || (z && (ud02.q() == 1 || ((zd0 = ud02.k0.s) != null && (vd0 = zd0.e0) != null && vd0.f())))) {
                    boolean b = RY2.b(ud02);
                    C3016bE0 c3016bE0 = ud02.k0;
                    if (b && !z) {
                        if (c3016bE0.g && ww.g(ud02, true)) {
                            m(ud02, true, false);
                        } else {
                            f(ud02, true);
                        }
                    }
                    if ((z ? c3016bE0.g : c3016bE0.d) && ww.g(ud02, z)) {
                        m(ud02, z, false);
                    }
                    if (!(z ? c3016bE0.g : c3016bE0.d)) {
                        g(ud02, z);
                    }
                }
                i2++;
            } while (i2 < i);
        }
        C3016bE0 c3016bE02 = ud0.k0;
        if ((z ? c3016bE02.g : c3016bE02.d) && ww.g(ud0, z)) {
            m(ud0, z, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean j(C3103ba c3103ba) {
        boolean z;
        UD0 ud0;
        WW ww = this.b;
        UD0 ud02 = this.a;
        if (!ud02.E()) {
            EX2.d("performMeasureAndLayout called with unattached root");
            throw null;
        }
        if (!ud02.F()) {
            EX2.d("performMeasureAndLayout called with unplaced root");
            throw null;
        }
        if (!(!this.c)) {
            EX2.d("performMeasureAndLayout called during measure layout");
            throw null;
        }
        int i = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (this.i != null) {
            this.c = true;
            this.d = true;
            try {
                if (ww.q()) {
                    z = false;
                    while (true) {
                        boolean q = ww.q();
                        C4862ib c4862ib = (C4862ib) ww.O;
                        if (!q) {
                            break;
                        }
                        boolean z2 = !((C3416cp2) c4862ib.Q).isEmpty();
                        if (z2) {
                            ud0 = (UD0) ((C3416cp2) c4862ib.Q).first();
                        } else {
                            c4862ib = (C4862ib) ww.P;
                            ud0 = (UD0) ((C3416cp2) c4862ib.Q).first();
                        }
                        c4862ib.v(ud0);
                        boolean m = m(ud0, z2, true);
                        if (ud0 == ud02 && m) {
                            z = true;
                        }
                    }
                    if (c3103ba != null) {
                        c3103ba.a();
                    }
                } else {
                    z = false;
                }
            } finally {
                this.c = false;
                this.d = false;
            }
        } else {
            z = false;
        }
        C2199Vd1 c2199Vd1 = this.f;
        int i2 = c2199Vd1.P;
        if (i2 > 0) {
            Object[] objArr3 = c2199Vd1.N;
            do {
                ((UD0) objArr3[i]).K();
                i++;
            } while (i < i2);
        }
        c2199Vd1.h();
        return z;
    }

    public final void k(UD0 ud0, long j) {
        if (ud0.t0) {
            return;
        }
        UD0 ud02 = this.a;
        if (!(!ud0.equals(ud02))) {
            EX2.d("measureAndLayout called on root");
            throw null;
        }
        if (!ud02.E()) {
            EX2.d("performMeasureAndLayout called with unattached root");
            throw null;
        }
        if (!ud02.F()) {
            EX2.d("performMeasureAndLayout called with unplaced root");
            throw null;
        }
        if (!(!this.c)) {
            EX2.d("performMeasureAndLayout called during measure layout");
            throw null;
        }
        int i = 0;
        if (this.i != null) {
            this.c = true;
            this.d = false;
            try {
                WW ww = this.b;
                ((C4862ib) ww.O).v(ud0);
                ((C4862ib) ww.P).v(ud0);
                boolean b = b(ud0, new JQ(j));
                C3016bE0 c3016bE0 = ud0.k0;
                if ((b || c3016bE0.h) && TX2.b(ud0.G(), Boolean.TRUE)) {
                    ud0.H();
                }
                e(ud0);
                c(ud0, new JQ(j));
                if (c3016bE0.e && ud0.F()) {
                    ud0.Q();
                    ((C2199Vd1) this.e.O).c(ud0);
                    ud0.s0 = true;
                }
                d();
                this.c = false;
                this.d = false;
            } catch (Throwable th) {
                this.c = false;
                this.d = false;
                throw th;
            }
        }
        C2199Vd1 c2199Vd1 = this.f;
        int i2 = c2199Vd1.P;
        if (i2 > 0) {
            Object[] objArr = c2199Vd1.N;
            do {
                ((UD0) objArr[i]).K();
                i++;
            } while (i < i2);
        }
        c2199Vd1.h();
    }

    public final void l() {
        WW ww = this.b;
        if (ww.q()) {
            UD0 ud0 = this.a;
            if (!ud0.E()) {
                EX2.d("performMeasureAndLayout called with unattached root");
                throw null;
            }
            if (!ud0.F()) {
                EX2.d("performMeasureAndLayout called with unplaced root");
                throw null;
            }
            if (!(!this.c)) {
                EX2.d("performMeasureAndLayout called during measure layout");
                throw null;
            }
            if (this.i != null) {
                this.c = true;
                this.d = false;
                try {
                    if (!((C3416cp2) ((C4862ib) ww.O).Q).isEmpty()) {
                        if (ud0.P != null) {
                            o(ud0, true);
                        } else {
                            n(ud0);
                        }
                    }
                    o(ud0, false);
                    this.c = false;
                    this.d = false;
                } catch (Throwable th) {
                    this.c = false;
                    this.d = false;
                    throw th;
                }
            }
        }
    }

    public final boolean m(UD0 ud0, boolean z, boolean z2) {
        AbstractC8443wv1 placementScope;
        C5451kx0 c5451kx0;
        UD0 s;
        ZD0 zd0;
        VD0 vd0;
        ZD0 zd02;
        VD0 vd02;
        if (ud0.t0) {
            return false;
        }
        boolean F = ud0.F();
        C3016bE0 c3016bE0 = ud0.k0;
        if (F || c3016bE0.r.g0 || h(ud0) || TX2.b(ud0.G(), Boolean.TRUE) || ((c3016bE0.g && (ud0.q() == 1 || ((zd02 = c3016bE0.s) != null && (vd02 = zd02.e0) != null && vd02.f()))) || c3016bE0.r.h0.f() || ((zd0 = c3016bE0.s) != null && (vd0 = zd0.e0) != null && vd0.f()))) {
            UD0 ud02 = this.a;
            JQ jq = ud0 == ud02 ? this.i : null;
            if (z) {
                r1 = c3016bE0.g ? b(ud0, jq) : false;
                if (z2 && ((r1 || c3016bE0.h) && TX2.b(ud0.G(), Boolean.TRUE))) {
                    ud0.H();
                }
            } else {
                boolean c = c3016bE0.d ? c(ud0, jq) : false;
                if (z2 && c3016bE0.e && (ud0 == ud02 || ((s = ud0.s()) != null && s.F() && c3016bE0.r.g0))) {
                    if (ud0 == ud02) {
                        if (ud0.u0 == 3) {
                            ud0.g();
                        }
                        UD0 s2 = ud0.s();
                        if (s2 == null || (c5451kx0 = (C5451kx0) s2.j0.c) == null || (placementScope = c5451kx0.V) == null) {
                            placementScope = ((C4105fa) XD0.a(ud0)).getPlacementScope();
                        }
                        AbstractC8443wv1.f(placementScope, c3016bE0.r, 0, 0);
                    } else {
                        ud0.Q();
                    }
                    ((C2199Vd1) this.e.O).c(ud0);
                    ud0.s0 = true;
                }
                r1 = c;
            }
            d();
        }
        return r1;
    }

    public final void n(UD0 ud0) {
        C2199Vd1 v = ud0.v();
        int i = v.P;
        if (i > 0) {
            Object[] objArr = v.N;
            int i2 = 0;
            do {
                UD0 ud02 = (UD0) objArr[i2];
                if (i(ud02)) {
                    if (RY2.b(ud02)) {
                        o(ud02, true);
                    } else {
                        n(ud02);
                    }
                }
                i2++;
            } while (i2 < i);
        }
    }

    public final void o(UD0 ud0, boolean z) {
        if (ud0.t0) {
            return;
        }
        JQ jq = ud0 == this.a ? this.i : null;
        if (z) {
            b(ud0, jq);
        } else {
            c(ud0, jq);
        }
    }

    public final boolean p(UD0 ud0, boolean z) {
        int C = AbstractC8195vw.C(ud0.k0.c);
        if (C == 0 || C == 1) {
            return false;
        }
        if (C == 2 || C == 3) {
            this.h.c(new G61(ud0, false, z));
            return false;
        }
        if (C != 4) {
            throw new RuntimeException();
        }
        C3016bE0 c3016bE0 = ud0.k0;
        if (c3016bE0.d && !z) {
            return false;
        }
        c3016bE0.d = true;
        if (ud0.t0) {
            return false;
        }
        if (!ud0.F() && !h(ud0)) {
            return false;
        }
        UD0 s = ud0.s();
        if (s == null || !s.k0.d) {
            this.b.a(ud0, false);
        }
        return !this.d;
    }

    public final void q(long j) {
        JQ jq = this.i;
        if (jq == null ? false : JQ.c(jq.a, j)) {
            return;
        }
        if (!(!this.c)) {
            EX2.d("updateRootConstraints called while measuring");
            throw null;
        }
        this.i = new JQ(j);
        UD0 ud0 = this.a;
        UD0 ud02 = ud0.P;
        C3016bE0 c3016bE0 = ud0.k0;
        if (ud02 != null) {
            c3016bE0.g = true;
        }
        c3016bE0.d = true;
        this.b.a(ud0, ud02 != null);
    }
}
