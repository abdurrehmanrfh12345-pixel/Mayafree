package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class UD0 implements BO, InterfaceC2659Zo1, KO {
    public static final C4553hM1 w0 = new C4553hM1("Undefined intrinsics block and it is required", 1);
    public static final RD0 x0 = new Object();
    public static final C4356ga y0 = new C4356ga(4);
    public final boolean N;
    public int O;
    public UD0 P;
    public int Q;
    public final WW R;
    public C2199Vd1 S;
    public boolean T;
    public UD0 U;
    public InterfaceC1723Qo1 V;
    public AbstractC0530Fc W;
    public int X;
    public boolean Y;
    public C6332oT1 Z;
    public final C2199Vd1 a0;
    public boolean b0;
    public I61 c0;
    public C7700tx0 d0;
    public PW e0;
    public HD0 f0;
    public InterfaceC5194jv2 g0;
    public InterfaceC3059bP h0;
    public boolean i0;
    public final XO j0;
    public final C3016bE0 k0;
    public C5271kE0 l0;
    public AbstractC8883yg1 m0;
    public boolean n0;
    public InterfaceC0216Cb1 o0;
    public InterfaceC0216Cb1 p0;
    public InterfaceC0543Ff0 q0;
    public InterfaceC0543Ff0 r0;
    public boolean s0;
    public boolean t0;
    public int u0;
    public int v0;

    public UD0(int i, int i2, boolean z) {
        this((i & 1) != 0 ? false : z, AbstractC6832qT1.a.addAndGet(1));
    }

    public static boolean N(UD0 ud0) {
        C2765aE0 c2765aE0 = ud0.k0.r;
        return ud0.M(c2765aE0.V ? new JQ(c2765aE0.Q) : null);
    }

    public static void S(UD0 ud0, boolean z, int i) {
        UD0 s;
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = (i & 2) != 0;
        boolean z3 = (i & 4) != 0;
        if (ud0.P == null) {
            EX2.e("Lookahead measure cannot be requested on a node that is not a part of theLookaheadScope");
            throw null;
        }
        InterfaceC1723Qo1 interfaceC1723Qo1 = ud0.V;
        if (interfaceC1723Qo1 == null || ud0.Y || ud0.N) {
            return;
        }
        ((C4105fa) interfaceC1723Qo1).v(ud0, true, z, z2);
        if (z3) {
            C3016bE0 c3016bE0 = ud0.k0.s.l0;
            UD0 s2 = c3016bE0.a.s();
            int i2 = c3016bE0.a.u0;
            if (s2 == null || i2 == 3) {
                return;
            }
            while (s2.u0 == i2 && (s = s2.s()) != null) {
                s2 = s;
            }
            int C = AbstractC8195vw.C(i2);
            if (C == 0) {
                if (s2.P != null) {
                    S(s2, z, 6);
                    return;
                } else {
                    U(s2, z, 6);
                    return;
                }
            }
            if (C != 1) {
                throw new IllegalStateException("Intrinsics isn't used by the parent".toString());
            }
            if (s2.P != null) {
                s2.R(z);
            } else {
                s2.T(z);
            }
        }
    }

    public static void U(UD0 ud0, boolean z, int i) {
        InterfaceC1723Qo1 interfaceC1723Qo1;
        UD0 s;
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = (i & 2) != 0;
        boolean z3 = (i & 4) != 0;
        if (ud0.Y || ud0.N || (interfaceC1723Qo1 = ud0.V) == null) {
            return;
        }
        ((C4105fa) interfaceC1723Qo1).v(ud0, false, z, z2);
        if (z3) {
            C3016bE0 c3016bE0 = ud0.k0.r.u0;
            UD0 s2 = c3016bE0.a.s();
            int i2 = c3016bE0.a.u0;
            if (s2 == null || i2 == 3) {
                return;
            }
            while (s2.u0 == i2 && (s = s2.s()) != null) {
                s2 = s;
            }
            int C = AbstractC8195vw.C(i2);
            if (C == 0) {
                U(s2, z, 6);
            } else {
                if (C != 1) {
                    throw new IllegalStateException("Intrinsics isn't used by the parent".toString());
                }
                s2.T(z);
            }
        }
    }

    public static void V(UD0 ud0) {
        int i = TD0.a[AbstractC8195vw.C(ud0.k0.c)];
        C3016bE0 c3016bE0 = ud0.k0;
        if (i != 1) {
            throw new IllegalStateException("Unexpected state ".concat(IB0.o(c3016bE0.c)));
        }
        if (c3016bE0.g) {
            S(ud0, true, 6);
            return;
        }
        if (c3016bE0.h) {
            ud0.R(true);
        }
        if (c3016bE0.d) {
            U(ud0, true, 6);
        } else if (c3016bE0.e) {
            ud0.T(true);
        }
    }

    public final void A() {
        if (this.P != null) {
            S(this, false, 7);
        } else {
            U(this, false, 7);
        }
    }

    public final void B() {
        this.Z = null;
        ((C4105fa) XD0.a(this)).y();
    }

    @Override // defpackage.InterfaceC2659Zo1
    public final boolean C() {
        return E();
    }

    public final void D() {
        UD0 ud0;
        if (this.Q > 0) {
            this.T = true;
        }
        if (!this.N || (ud0 = this.U) == null) {
            return;
        }
        ud0.D();
    }

    public final boolean E() {
        return this.V != null;
    }

    public final boolean F() {
        return this.k0.r.f0;
    }

    public final Boolean G() {
        ZD0 zd0 = this.k0.s;
        if (zd0 != null) {
            return Boolean.valueOf(zd0.d0);
        }
        return null;
    }

    public final void H() {
        UD0 s;
        if (this.u0 == 3) {
            g();
        }
        ZD0 zd0 = this.k0.s;
        try {
            zd0.S = true;
            if (!zd0.X) {
                EX2.e("replace() called on item that was not placed");
                throw null;
            }
            zd0.k0 = false;
            boolean z = zd0.d0;
            zd0.H0(zd0.a0, zd0.b0, zd0.c0);
            if (z && !zd0.k0 && (s = zd0.l0.a.s()) != null) {
                s.R(false);
            }
        } finally {
            zd0.S = false;
        }
    }

    public final void I(int i, int i2, int i3) {
        if (i == i2) {
            return;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i > i2 ? i + i4 : i;
            int i6 = i > i2 ? i2 + i4 : (i2 + i3) - 2;
            WW ww = this.R;
            Object o = ((C2199Vd1) ww.O).o(i5);
            InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) ww.P;
            interfaceC0439Ef0.a();
            ((C2199Vd1) ww.O).a(i6, (UD0) o);
            interfaceC0439Ef0.a();
        }
        L();
        D();
        A();
    }

    public final void J(UD0 ud0) {
        if (ud0.k0.n > 0) {
            this.k0.b(r0.n - 1);
        }
        if (this.V != null) {
            ud0.i();
        }
        ud0.U = null;
        ((AbstractC8883yg1) ud0.j0.d).b0 = null;
        if (ud0.N) {
            this.Q--;
            C2199Vd1 c2199Vd1 = (C2199Vd1) ud0.R.O;
            int i = c2199Vd1.P;
            if (i > 0) {
                Object[] objArr = c2199Vd1.N;
                int i2 = 0;
                do {
                    ((AbstractC8883yg1) ((UD0) objArr[i2]).j0.d).b0 = null;
                    i2++;
                } while (i2 < i);
            }
        }
        D();
        L();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v2, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final void K() {
        AbstractC0112Bb1 abstractC0112Bb1;
        XO xo = this.j0;
        C5451kx0 c5451kx0 = (C5451kx0) xo.c;
        boolean h = AbstractC9133zg1.h(128);
        if (h) {
            abstractC0112Bb1 = c5451kx0.y0;
        } else {
            abstractC0112Bb1 = c5451kx0.y0.R;
            if (abstractC0112Bb1 == null) {
                return;
            }
        }
        TK1 tk1 = AbstractC8883yg1.t0;
        for (AbstractC0112Bb1 b1 = c5451kx0.b1(h); b1 != null && (b1.Q & 128) != 0; b1 = b1.S) {
            if ((b1.P & 128) != 0) {
                AbstractC9091zW abstractC9091zW = b1;
                ?? r7 = 0;
                while (abstractC9091zW != 0) {
                    if (abstractC9091zW instanceof ED0) {
                        ((ED0) abstractC9091zW).p((C5451kx0) xo.c);
                    } else if ((abstractC9091zW.P & 128) != 0 && (abstractC9091zW instanceof AbstractC9091zW)) {
                        AbstractC0112Bb1 abstractC0112Bb12 = abstractC9091zW.b0;
                        int i = 0;
                        abstractC9091zW = abstractC9091zW;
                        r7 = r7;
                        while (abstractC0112Bb12 != null) {
                            if ((abstractC0112Bb12.P & 128) != 0) {
                                i++;
                                r7 = r7;
                                if (i == 1) {
                                    abstractC9091zW = abstractC0112Bb12;
                                } else {
                                    if (r7 == 0) {
                                        r7 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                    }
                                    if (abstractC9091zW != 0) {
                                        r7.c(abstractC9091zW);
                                        abstractC9091zW = 0;
                                    }
                                    r7.c(abstractC0112Bb12);
                                }
                            }
                            abstractC0112Bb12 = abstractC0112Bb12.S;
                            abstractC9091zW = abstractC9091zW;
                            r7 = r7;
                        }
                        if (i == 1) {
                        }
                    }
                    abstractC9091zW = AbstractC4793iJ2.b(r7);
                }
            }
            if (b1 == abstractC0112Bb1) {
                return;
            }
        }
    }

    public final void L() {
        if (!this.N) {
            this.b0 = true;
            return;
        }
        UD0 s = s();
        if (s != null) {
            s.L();
        }
    }

    public final boolean M(JQ jq) {
        if (jq == null) {
            return false;
        }
        if (this.u0 == 3) {
            f();
        }
        return this.k0.r.K0(jq.a);
    }

    public final void O() {
        WW ww = this.R;
        int i = ((C2199Vd1) ww.O).P;
        while (true) {
            i--;
            C2199Vd1 c2199Vd1 = (C2199Vd1) ww.O;
            if (-1 >= i) {
                c2199Vd1.h();
                ((InterfaceC0439Ef0) ww.P).a();
                return;
            }
            J((UD0) c2199Vd1.N[i]);
        }
    }

    public final void P(int i, int i2) {
        if (i2 < 0) {
            EX2.d("count (" + i2 + ") must be greater than 0");
            throw null;
        }
        int i3 = (i2 + i) - 1;
        if (i > i3) {
            return;
        }
        while (true) {
            WW ww = this.R;
            J((UD0) ((C2199Vd1) ww.O).N[i3]);
            Object o = ((C2199Vd1) ww.O).o(i3);
            ((InterfaceC0439Ef0) ww.P).a();
            if (i3 == i) {
                return;
            } else {
                i3--;
            }
        }
    }

    public final void Q() {
        UD0 s;
        if (this.u0 == 3) {
            g();
        }
        C2765aE0 c2765aE0 = this.k0.r;
        c2765aE0.getClass();
        try {
            c2765aE0.S = true;
            if (!c2765aE0.W) {
                EX2.e("replace called on unplaced item");
                throw null;
            }
            boolean z = c2765aE0.f0;
            c2765aE0.I0(c2765aE0.Z, c2765aE0.c0, c2765aE0.a0, c2765aE0.b0);
            if (z && !c2765aE0.n0 && (s = c2765aE0.u0.a.s()) != null) {
                s.T(false);
            }
        } finally {
            c2765aE0.S = false;
        }
    }

    public final void R(boolean z) {
        InterfaceC1723Qo1 interfaceC1723Qo1;
        if (this.N || (interfaceC1723Qo1 = this.V) == null) {
            return;
        }
        ((C4105fa) interfaceC1723Qo1).x(this, true, z);
    }

    public final void T(boolean z) {
        InterfaceC1723Qo1 interfaceC1723Qo1;
        if (this.N || (interfaceC1723Qo1 = this.V) == null) {
            return;
        }
        ((C4105fa) interfaceC1723Qo1).x(this, false, z);
    }

    public final void W() {
        C2199Vd1 v = v();
        int i = v.P;
        if (i > 0) {
            Object[] objArr = v.N;
            int i2 = 0;
            do {
                UD0 ud0 = (UD0) objArr[i2];
                int i3 = ud0.v0;
                ud0.u0 = i3;
                if (i3 != 3) {
                    ud0.W();
                }
                i2++;
            } while (i2 < i);
        }
    }

    public final void X(PW pw) {
        if (TX2.b(this.e0, pw)) {
            return;
        }
        this.e0 = pw;
        A();
        UD0 s = s();
        if (s != null) {
            s.y();
        }
        z();
        for (AbstractC0112Bb1 abstractC0112Bb1 = (AbstractC0112Bb1) this.j0.f; abstractC0112Bb1 != null; abstractC0112Bb1 = abstractC0112Bb1.S) {
            if ((abstractC0112Bb1.P & 16) != 0) {
                ((RA1) abstractC0112Bb1).l();
            } else if (abstractC0112Bb1 instanceof C3433cu) {
                ((C3433cu) abstractC0112Bb1).Q0();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public final void Y(HD0 hd0) {
        if (this.f0 != hd0) {
            this.f0 = hd0;
            A();
            UD0 s = s();
            if (s != null) {
                s.y();
            }
            z();
            AbstractC0112Bb1 abstractC0112Bb1 = (AbstractC0112Bb1) this.j0.f;
            if ((abstractC0112Bb1.Q & 4) != 0) {
                while (abstractC0112Bb1 != null) {
                    if ((abstractC0112Bb1.P & 4) != 0) {
                        AbstractC9091zW abstractC9091zW = abstractC0112Bb1;
                        ?? r2 = 0;
                        while (abstractC9091zW != 0) {
                            if (abstractC9091zW instanceof Z00) {
                                Z00 z00 = (Z00) abstractC9091zW;
                                if (z00 instanceof C3433cu) {
                                    ((C3433cu) z00).Q0();
                                }
                            } else if ((abstractC9091zW.P & 4) != 0 && (abstractC9091zW instanceof AbstractC9091zW)) {
                                AbstractC0112Bb1 abstractC0112Bb12 = abstractC9091zW.b0;
                                int i = 0;
                                abstractC9091zW = abstractC9091zW;
                                r2 = r2;
                                while (abstractC0112Bb12 != null) {
                                    if ((abstractC0112Bb12.P & 4) != 0) {
                                        i++;
                                        r2 = r2;
                                        if (i == 1) {
                                            abstractC9091zW = abstractC0112Bb12;
                                        } else {
                                            if (r2 == 0) {
                                                r2 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                            }
                                            if (abstractC9091zW != 0) {
                                                r2.c(abstractC9091zW);
                                                abstractC9091zW = 0;
                                            }
                                            r2.c(abstractC0112Bb12);
                                        }
                                    }
                                    abstractC0112Bb12 = abstractC0112Bb12.S;
                                    abstractC9091zW = abstractC9091zW;
                                    r2 = r2;
                                }
                                if (i == 1) {
                                }
                            }
                            abstractC9091zW = AbstractC4793iJ2.b(r2);
                        }
                    }
                    if ((abstractC0112Bb1.Q & 4) == 0) {
                        return;
                    } else {
                        abstractC0112Bb1 = abstractC0112Bb1.S;
                    }
                }
            }
        }
    }

    public final void Z(UD0 ud0) {
        if (TX2.b(ud0, this.P)) {
            return;
        }
        this.P = ud0;
        if (ud0 != null) {
            C3016bE0 c3016bE0 = this.k0;
            if (c3016bE0.s == null) {
                c3016bE0.s = new ZD0(c3016bE0);
            }
            XO xo = this.j0;
            AbstractC8883yg1 abstractC8883yg1 = ((C5451kx0) xo.c).a0;
            for (AbstractC8883yg1 abstractC8883yg12 = (AbstractC8883yg1) xo.d; !TX2.b(abstractC8883yg12, abstractC8883yg1) && abstractC8883yg12 != null; abstractC8883yg12 = abstractC8883yg12.a0) {
                abstractC8883yg12.U0();
            }
        }
        A();
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b8, code lost:
    
        r4 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00be, code lost:
    
        if (r3 >= r1) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00c0, code lost:
    
        if (r8 == null) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00c2, code lost:
    
        if (r4 == null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00c6, code lost:
    
        if (r5.p0 == null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c8, code lost:
    
        r0 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00c9, code lost:
    
        r6.n(r3, r8, r9, r4, r0 ^ 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d5, code lost:
    
        defpackage.EX2.f("structuralUpdate requires a non-null tail");
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00da, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00db, code lost:
    
        defpackage.EX2.f("expected prior modifier list to be non-empty");
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00de, code lost:
    
        throw null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0156  */
    /* JADX WARN: Type inference failed for: r1v14, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r5v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v0, types: [XO] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(InterfaceC0216Cb1 interfaceC0216Cb1) {
        C7633tg1 c7633tg1;
        ?? r1;
        this.o0 = interfaceC0216Cb1;
        ?? r6 = this.j0;
        AbstractC0112Bb1 abstractC0112Bb1 = (AbstractC0112Bb1) r6.f;
        AbstractC0112Bb1 abstractC0112Bb12 = AbstractC7883ug1.a;
        if (abstractC0112Bb1 == abstractC0112Bb12) {
            EX2.e("padChain called on already padded chain");
            throw null;
        }
        abstractC0112Bb1.R = abstractC0112Bb12;
        abstractC0112Bb12.S = abstractC0112Bb1;
        C2199Vd1 c2199Vd1 = (C2199Vd1) r6.g;
        int i = c2199Vd1 != null ? c2199Vd1.P : 0;
        C2199Vd1 c2199Vd12 = (C2199Vd1) r6.h;
        if (c2199Vd12 == null) {
            c2199Vd12 = new C2199Vd1(new InterfaceC0008Ab1[16]);
        }
        C2199Vd1 c2199Vd13 = c2199Vd12;
        int i2 = c2199Vd13.P;
        if (i2 < 16) {
            i2 = 16;
        }
        C2199Vd1 c2199Vd14 = new C2199Vd1(new InterfaceC0216Cb1[i2]);
        c2199Vd14.c(interfaceC0216Cb1);
        C6367oc0 c6367oc0 = null;
        while (c2199Vd14.m()) {
            InterfaceC0216Cb1 interfaceC0216Cb12 = (InterfaceC0216Cb1) c2199Vd14.o(c2199Vd14.P - 1);
            if (interfaceC0216Cb12 instanceof CL) {
                CL cl = (CL) interfaceC0216Cb12;
                c2199Vd14.c(cl.c);
                c2199Vd14.c(cl.b);
            } else if (interfaceC0216Cb12 instanceof InterfaceC0008Ab1) {
                c2199Vd13.c(interfaceC0216Cb12);
            } else {
                if (c6367oc0 == null) {
                    c6367oc0 = new C6367oc0(1, c2199Vd13);
                }
                interfaceC0216Cb12.d(c6367oc0);
                c6367oc0 = c6367oc0;
            }
        }
        int i3 = c2199Vd13.P;
        C8630xf2 c8630xf2 = (C8630xf2) r6.e;
        UD0 ud0 = (UD0) r6.b;
        if (i3 == i) {
            AbstractC0112Bb1 abstractC0112Bb13 = abstractC0112Bb12.S;
            int i4 = 0;
            while (true) {
                if (abstractC0112Bb13 == null || i4 >= i) {
                    break;
                }
                if (c2199Vd1 == null) {
                    EX2.f("expected prior modifier list to be non-empty");
                    throw null;
                }
                InterfaceC0008Ab1 interfaceC0008Ab1 = (InterfaceC0008Ab1) c2199Vd1.N[i4];
                InterfaceC0008Ab1 interfaceC0008Ab12 = (InterfaceC0008Ab1) c2199Vd13.N[i4];
                char c = TX2.b(interfaceC0008Ab1, interfaceC0008Ab12) ? (char) 2 : AbstractC4072fR2.b(interfaceC0008Ab1, interfaceC0008Ab12) ? (char) 1 : (char) 0;
                if (c == 0) {
                    abstractC0112Bb13 = abstractC0112Bb13.R;
                    break;
                }
                if (c == 1) {
                    XO.p(interfaceC0008Ab1, interfaceC0008Ab12, abstractC0112Bb13);
                }
                abstractC0112Bb13 = abstractC0112Bb13.S;
                i4++;
            }
        } else {
            InterfaceC0216Cb1 interfaceC0216Cb13 = ud0.p0;
            if (interfaceC0216Cb13 != null && i == 0) {
                for (int i5 = 0; i5 < c2199Vd13.P; i5++) {
                    abstractC0112Bb12 = XO.b((InterfaceC0008Ab1) c2199Vd13.N[i5], abstractC0112Bb12);
                }
                for (AbstractC0112Bb1 abstractC0112Bb14 = c8630xf2.R; abstractC0112Bb14 != null && abstractC0112Bb14 != AbstractC7883ug1.a; abstractC0112Bb14 = abstractC0112Bb14.R) {
                    r0 |= abstractC0112Bb14.P;
                    abstractC0112Bb14.Q = r0;
                }
            } else {
                if (i3 == 0) {
                    if (c2199Vd1 == null) {
                        EX2.f("expected prior modifier list to be non-empty");
                        throw null;
                    }
                    AbstractC0112Bb1 abstractC0112Bb15 = abstractC0112Bb12.S;
                    for (int i6 = 0; abstractC0112Bb15 != null && i6 < c2199Vd1.P; i6++) {
                        abstractC0112Bb15 = XO.c(abstractC0112Bb15).S;
                    }
                    UD0 s = ud0.s();
                    C5451kx0 c5451kx0 = s != null ? (C5451kx0) s.j0.c : null;
                    C5451kx0 c5451kx02 = (C5451kx0) r6.c;
                    c5451kx02.b0 = c5451kx0;
                    r6.d = c5451kx02;
                    r6.g = c2199Vd13;
                    if (c2199Vd1 == null) {
                        c2199Vd1.h();
                    } else {
                        c2199Vd1 = null;
                    }
                    r6.h = c2199Vd1;
                    c7633tg1 = AbstractC7883ug1.a;
                    r1 = c7633tg1.S;
                    if (r1 != 0) {
                        c8630xf2 = r1;
                    }
                    c8630xf2.R = null;
                    c7633tg1.S = null;
                    c7633tg1.Q = -1;
                    c7633tg1.U = null;
                    if (c8630xf2 != c7633tg1) {
                        EX2.e("trimChain did not update the head");
                        throw null;
                    }
                    r6.f = c8630xf2;
                    if (r0 != 0) {
                        r6.o();
                    }
                    this.k0.h();
                    if (this.P == null && r6.f(512)) {
                        Z(this);
                        return;
                    }
                    return;
                }
                if (c2199Vd1 == null) {
                    c2199Vd1 = new C2199Vd1(new InterfaceC0008Ab1[16]);
                }
                r6.n(0, c2199Vd1, c2199Vd13, abstractC0112Bb12, (interfaceC0216Cb13 != null ? 1 : 0) ^ 1);
            }
            r0 = 1;
            r6.g = c2199Vd13;
            if (c2199Vd1 == null) {
            }
            r6.h = c2199Vd1;
            c7633tg1 = AbstractC7883ug1.a;
            r1 = c7633tg1.S;
            if (r1 != 0) {
            }
            c8630xf2.R = null;
            c7633tg1.S = null;
            c7633tg1.Q = -1;
            c7633tg1.U = null;
            if (c8630xf2 != c7633tg1) {
            }
        }
    }

    public final void a0(I61 i61) {
        if (TX2.b(this.c0, i61)) {
            return;
        }
        this.c0 = i61;
        C7700tx0 c7700tx0 = this.d0;
        if (c7700tx0 != null) {
            ((C3419cq1) c7700tx0.P).setValue(i61);
        }
        A();
    }

    public final void b(InterfaceC1723Qo1 interfaceC1723Qo1) {
        UD0 ud0;
        if (!(this.V == null)) {
            EX2.e("Cannot attach " + this + " as it already is attached.  Tree: " + h(0));
            throw null;
        }
        UD0 ud02 = this.U;
        if (ud02 != null && !TX2.b(ud02.V, interfaceC1723Qo1)) {
            StringBuilder sb = new StringBuilder("Attaching to a different owner(");
            sb.append(interfaceC1723Qo1);
            sb.append(") than the parent's owner(");
            UD0 s = s();
            sb.append(s != null ? s.V : null);
            sb.append("). This tree: ");
            sb.append(h(0));
            sb.append(" Parent tree: ");
            UD0 ud03 = this.U;
            sb.append(ud03 != null ? ud03.h(0) : null);
            EX2.e(sb.toString());
            throw null;
        }
        UD0 s2 = s();
        C3016bE0 c3016bE0 = this.k0;
        if (s2 == null) {
            c3016bE0.r.f0 = true;
            ZD0 zd0 = c3016bE0.s;
            if (zd0 != null) {
                zd0.d0 = true;
            }
        }
        XO xo = this.j0;
        ((AbstractC8883yg1) xo.d).b0 = s2 != null ? (C5451kx0) s2.j0.c : null;
        this.V = interfaceC1723Qo1;
        this.X = (s2 != null ? s2.X : -1) + 1;
        InterfaceC0216Cb1 interfaceC0216Cb1 = this.p0;
        if (interfaceC0216Cb1 != null) {
            a(interfaceC0216Cb1);
        }
        this.p0 = null;
        if (xo.f(8)) {
            B();
        }
        interfaceC1723Qo1.getClass();
        UD0 ud04 = this.U;
        if (ud04 == null || (ud0 = ud04.P) == null) {
            ud0 = this.P;
        }
        Z(ud0);
        if (this.P == null && xo.f(512)) {
            Z(this);
        }
        if (!this.t0) {
            for (AbstractC0112Bb1 abstractC0112Bb1 = (AbstractC0112Bb1) xo.f; abstractC0112Bb1 != null; abstractC0112Bb1 = abstractC0112Bb1.S) {
                abstractC0112Bb1.G0();
            }
        }
        C2199Vd1 c2199Vd1 = (C2199Vd1) this.R.O;
        int i = c2199Vd1.P;
        if (i > 0) {
            Object[] objArr = c2199Vd1.N;
            int i2 = 0;
            do {
                ((UD0) objArr[i2]).b(interfaceC1723Qo1);
                i2++;
            } while (i2 < i);
        }
        if (!this.t0) {
            xo.k();
        }
        A();
        if (s2 != null) {
            s2.A();
        }
        AbstractC8883yg1 abstractC8883yg1 = ((C5451kx0) xo.c).a0;
        for (AbstractC8883yg1 abstractC8883yg12 = (AbstractC8883yg1) xo.d; !TX2.b(abstractC8883yg12, abstractC8883yg1) && abstractC8883yg12 != null; abstractC8883yg12 = abstractC8883yg12.a0) {
            abstractC8883yg12.v1(abstractC8883yg12.e0, true);
            InterfaceC1619Po1 interfaceC1619Po1 = abstractC8883yg12.r0;
            if (interfaceC1619Po1 != null) {
                interfaceC1619Po1.invalidate();
            }
        }
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.q0;
        if (interfaceC0543Ff0 != null) {
            interfaceC0543Ff0.l(interfaceC1723Qo1);
        }
        c3016bE0.h();
        if (this.t0) {
            return;
        }
        AbstractC0112Bb1 abstractC0112Bb12 = (AbstractC0112Bb1) xo.f;
        if ((abstractC0112Bb12.Q & 7168) != 0) {
            while (abstractC0112Bb12 != null) {
                int i3 = abstractC0112Bb12.P;
                if (((i3 & 4096) != 0) | ((i3 & 1024) != 0) | ((i3 & 2048) != 0)) {
                    AbstractC9133zg1.a(abstractC0112Bb12);
                }
                abstractC0112Bb12 = abstractC0112Bb12.S;
            }
        }
    }

    public final void b0(InterfaceC0216Cb1 interfaceC0216Cb1) {
        if (!(!this.N || this.o0 == C9113zb1.b)) {
            EX2.d("Modifiers are not supported on virtual LayoutNodes");
            throw null;
        }
        if (!(!this.t0)) {
            EX2.d("modifier is updated when deactivated");
            throw null;
        }
        if (E()) {
            a(interfaceC0216Cb1);
        } else {
            this.p0 = interfaceC0216Cb1;
        }
    }

    @Override // defpackage.BO
    public final void c() {
        if (!E()) {
            EX2.d("onReuse is only expected on attached node");
            throw null;
        }
        AbstractC0530Fc abstractC0530Fc = this.W;
        if (abstractC0530Fc != null) {
            abstractC0530Fc.c();
        }
        C5271kE0 c5271kE0 = this.l0;
        if (c5271kE0 != null) {
            c5271kE0.f(false);
        }
        boolean z = this.t0;
        XO xo = this.j0;
        if (z) {
            this.t0 = false;
            B();
        } else {
            for (AbstractC0112Bb1 abstractC0112Bb1 = (C8630xf2) xo.e; abstractC0112Bb1 != null; abstractC0112Bb1 = abstractC0112Bb1.R) {
                if (abstractC0112Bb1.Z) {
                    abstractC0112Bb1.L0();
                }
            }
            AbstractC0112Bb1 abstractC0112Bb12 = (C8630xf2) xo.e;
            for (AbstractC0112Bb1 abstractC0112Bb13 = abstractC0112Bb12; abstractC0112Bb13 != null; abstractC0112Bb13 = abstractC0112Bb13.R) {
                if (abstractC0112Bb13.Z) {
                    abstractC0112Bb13.N0();
                }
            }
            while (abstractC0112Bb12 != null) {
                if (abstractC0112Bb12.Z) {
                    abstractC0112Bb12.H0();
                }
                abstractC0112Bb12 = abstractC0112Bb12.R;
            }
        }
        this.O = AbstractC6832qT1.a.addAndGet(1);
        for (AbstractC0112Bb1 abstractC0112Bb14 = (AbstractC0112Bb1) xo.f; abstractC0112Bb14 != null; abstractC0112Bb14 = abstractC0112Bb14.S) {
            abstractC0112Bb14.G0();
        }
        xo.k();
        V(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public final void c0(InterfaceC5194jv2 interfaceC5194jv2) {
        if (TX2.b(this.g0, interfaceC5194jv2)) {
            return;
        }
        this.g0 = interfaceC5194jv2;
        AbstractC0112Bb1 abstractC0112Bb1 = (AbstractC0112Bb1) this.j0.f;
        if ((abstractC0112Bb1.Q & 16) != 0) {
            while (abstractC0112Bb1 != null) {
                if ((abstractC0112Bb1.P & 16) != 0) {
                    AbstractC9091zW abstractC9091zW = abstractC0112Bb1;
                    ?? r3 = 0;
                    while (abstractC9091zW != 0) {
                        if (abstractC9091zW instanceof RA1) {
                            ((RA1) abstractC9091zW).i0();
                        } else if ((abstractC9091zW.P & 16) != 0 && (abstractC9091zW instanceof AbstractC9091zW)) {
                            AbstractC0112Bb1 abstractC0112Bb12 = abstractC9091zW.b0;
                            int i = 0;
                            abstractC9091zW = abstractC9091zW;
                            r3 = r3;
                            while (abstractC0112Bb12 != null) {
                                if ((abstractC0112Bb12.P & 16) != 0) {
                                    i++;
                                    r3 = r3;
                                    if (i == 1) {
                                        abstractC9091zW = abstractC0112Bb12;
                                    } else {
                                        if (r3 == 0) {
                                            r3 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                        }
                                        if (abstractC9091zW != 0) {
                                            r3.c(abstractC9091zW);
                                            abstractC9091zW = 0;
                                        }
                                        r3.c(abstractC0112Bb12);
                                    }
                                }
                                abstractC0112Bb12 = abstractC0112Bb12.S;
                                abstractC9091zW = abstractC9091zW;
                                r3 = r3;
                            }
                            if (i == 1) {
                            }
                        }
                        abstractC9091zW = AbstractC4793iJ2.b(r3);
                    }
                }
                if ((abstractC0112Bb1.Q & 16) == 0) {
                    return;
                } else {
                    abstractC0112Bb1 = abstractC0112Bb1.S;
                }
            }
        }
    }

    @Override // defpackage.BO
    public final void d() {
        AbstractC0530Fc abstractC0530Fc = this.W;
        if (abstractC0530Fc != null) {
            abstractC0530Fc.d();
        }
        C5271kE0 c5271kE0 = this.l0;
        if (c5271kE0 != null) {
            c5271kE0.d();
        }
        XO xo = this.j0;
        AbstractC8883yg1 abstractC8883yg1 = ((C5451kx0) xo.c).a0;
        for (AbstractC8883yg1 abstractC8883yg12 = (AbstractC8883yg1) xo.d; !TX2.b(abstractC8883yg12, abstractC8883yg1) && abstractC8883yg12 != null; abstractC8883yg12 = abstractC8883yg12.a0) {
            abstractC8883yg12.c0 = true;
            abstractC8883yg12.p0.a();
            if (abstractC8883yg12.r0 != null) {
                if (abstractC8883yg12.s0 != null) {
                    abstractC8883yg12.s0 = null;
                }
                abstractC8883yg12.v1(null, false);
                abstractC8883yg12.Y.T(false);
            }
        }
    }

    public final void d0() {
        if (this.Q <= 0 || !this.T) {
            return;
        }
        int i = 0;
        this.T = false;
        C2199Vd1 c2199Vd1 = this.S;
        if (c2199Vd1 == null) {
            c2199Vd1 = new C2199Vd1(new UD0[16]);
            this.S = c2199Vd1;
        }
        c2199Vd1.h();
        C2199Vd1 c2199Vd12 = (C2199Vd1) this.R.O;
        int i2 = c2199Vd12.P;
        if (i2 > 0) {
            Object[] objArr = c2199Vd12.N;
            do {
                UD0 ud0 = (UD0) objArr[i];
                if (ud0.N) {
                    c2199Vd1.d(c2199Vd1.P, ud0.v());
                } else {
                    c2199Vd1.c(ud0);
                }
                i++;
            } while (i < i2);
        }
        C3016bE0 c3016bE0 = this.k0;
        c3016bE0.r.j0 = true;
        ZD0 zd0 = c3016bE0.s;
        if (zd0 != null) {
            zd0.g0 = true;
        }
    }

    @Override // defpackage.BO
    public final void e() {
        AbstractC0530Fc abstractC0530Fc = this.W;
        if (abstractC0530Fc != null) {
            abstractC0530Fc.e();
        }
        C5271kE0 c5271kE0 = this.l0;
        if (c5271kE0 != null) {
            c5271kE0.f(true);
        }
        this.t0 = true;
        XO xo = this.j0;
        for (AbstractC0112Bb1 abstractC0112Bb1 = (C8630xf2) xo.e; abstractC0112Bb1 != null; abstractC0112Bb1 = abstractC0112Bb1.R) {
            if (abstractC0112Bb1.Z) {
                abstractC0112Bb1.L0();
            }
        }
        AbstractC0112Bb1 abstractC0112Bb12 = (C8630xf2) xo.e;
        for (AbstractC0112Bb1 abstractC0112Bb13 = abstractC0112Bb12; abstractC0112Bb13 != null; abstractC0112Bb13 = abstractC0112Bb13.R) {
            if (abstractC0112Bb13.Z) {
                abstractC0112Bb13.N0();
            }
        }
        while (abstractC0112Bb12 != null) {
            if (abstractC0112Bb12.Z) {
                abstractC0112Bb12.H0();
            }
            abstractC0112Bb12 = abstractC0112Bb12.R;
        }
        if (E()) {
            B();
        }
    }

    public final void f() {
        this.v0 = this.u0;
        this.u0 = 3;
        C2199Vd1 v = v();
        int i = v.P;
        if (i > 0) {
            Object[] objArr = v.N;
            int i2 = 0;
            do {
                UD0 ud0 = (UD0) objArr[i2];
                if (ud0.u0 != 3) {
                    ud0.f();
                }
                i2++;
            } while (i2 < i);
        }
    }

    public final void g() {
        this.v0 = this.u0;
        this.u0 = 3;
        C2199Vd1 v = v();
        int i = v.P;
        if (i > 0) {
            Object[] objArr = v.N;
            int i2 = 0;
            do {
                UD0 ud0 = (UD0) objArr[i2];
                if (ud0.u0 == 2) {
                    ud0.g();
                }
                i2++;
            } while (i2 < i);
        }
    }

    public final String h(int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        C2199Vd1 v = v();
        int i3 = v.P;
        if (i3 > 0) {
            Object[] objArr = v.N;
            int i4 = 0;
            do {
                sb.append(((UD0) objArr[i4]).h(i + 1));
                i4++;
            } while (i4 < i3);
        }
        String sb2 = sb.toString();
        return i == 0 ? sb2.substring(0, sb2.length() - 1) : sb2;
    }

    public final void i() {
        VD0 vd0;
        InterfaceC1723Qo1 interfaceC1723Qo1 = this.V;
        if (interfaceC1723Qo1 == null) {
            StringBuilder sb = new StringBuilder("Cannot detach node that is already detached!  Tree: ");
            UD0 s = s();
            sb.append(s != null ? s.h(0) : null);
            EX2.f(sb.toString());
            throw null;
        }
        UD0 s2 = s();
        C3016bE0 c3016bE0 = this.k0;
        if (s2 != null) {
            s2.y();
            s2.A();
            c3016bE0.r.X = 3;
            ZD0 zd0 = c3016bE0.s;
            if (zd0 != null) {
                zd0.V = 3;
            }
        }
        VD0 vd02 = c3016bE0.r.h0;
        vd02.b = true;
        vd02.c = false;
        vd02.e = false;
        vd02.d = false;
        vd02.f = false;
        vd02.g = false;
        vd02.h = null;
        ZD0 zd02 = c3016bE0.s;
        if (zd02 != null && (vd0 = zd02.e0) != null) {
            vd0.b = true;
            vd0.c = false;
            vd0.e = false;
            vd0.d = false;
            vd0.f = false;
            vd0.g = false;
            vd0.h = null;
        }
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.r0;
        if (interfaceC0543Ff0 != null) {
            interfaceC0543Ff0.l(interfaceC1723Qo1);
        }
        XO xo = this.j0;
        if (xo.f(8)) {
            B();
        }
        AbstractC0112Bb1 abstractC0112Bb1 = (C8630xf2) xo.e;
        for (AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1; abstractC0112Bb12 != null; abstractC0112Bb12 = abstractC0112Bb12.R) {
            if (abstractC0112Bb12.Z) {
                abstractC0112Bb12.N0();
            }
        }
        this.Y = true;
        C2199Vd1 c2199Vd1 = (C2199Vd1) this.R.O;
        int i = c2199Vd1.P;
        if (i > 0) {
            Object[] objArr = c2199Vd1.N;
            int i2 = 0;
            do {
                ((UD0) objArr[i2]).i();
                i2++;
            } while (i2 < i);
        }
        this.Y = false;
        while (abstractC0112Bb1 != null) {
            if (abstractC0112Bb1.Z) {
                abstractC0112Bb1.H0();
            }
            abstractC0112Bb1 = abstractC0112Bb1.R;
        }
        C4105fa c4105fa = (C4105fa) interfaceC1723Qo1;
        H61 h61 = c4105fa.x0;
        WW ww = h61.b;
        ((C4862ib) ww.O).v(this);
        ((C4862ib) ww.P).v(this);
        ((C2199Vd1) h61.e.O).n(this);
        c4105fa.p0 = true;
        this.V = null;
        Z(null);
        this.X = 0;
        C2765aE0 c2765aE0 = c3016bE0.r;
        c2765aE0.U = Reader.READ_DONE;
        c2765aE0.T = Reader.READ_DONE;
        c2765aE0.f0 = false;
        ZD0 zd03 = c3016bE0.s;
        if (zd03 != null) {
            zd03.U = Reader.READ_DONE;
            zd03.T = Reader.READ_DONE;
            zd03.d0 = false;
        }
    }

    public final void j(InterfaceC2489Xy interfaceC2489Xy, C1183Lj0 c1183Lj0) {
        ((AbstractC8883yg1) this.j0.d).R0(interfaceC2489Xy, c1183Lj0);
    }

    public final void k() {
        if (this.P != null) {
            S(this, false, 5);
        } else {
            U(this, false, 5);
        }
        C2765aE0 c2765aE0 = this.k0.r;
        JQ jq = c2765aE0.V ? new JQ(c2765aE0.Q) : null;
        if (jq != null) {
            InterfaceC1723Qo1 interfaceC1723Qo1 = this.V;
            if (interfaceC1723Qo1 != null) {
                ((C4105fa) interfaceC1723Qo1).q(this, jq.a);
                return;
            }
            return;
        }
        InterfaceC1723Qo1 interfaceC1723Qo12 = this.V;
        if (interfaceC1723Qo12 != null) {
            ((C4105fa) interfaceC1723Qo12).p(true);
        }
    }

    public final List l() {
        ZD0 zd0 = this.k0.s;
        C3016bE0 c3016bE0 = zd0.l0;
        c3016bE0.a.n();
        boolean z = zd0.g0;
        C2199Vd1 c2199Vd1 = zd0.f0;
        if (!z) {
            return c2199Vd1.g();
        }
        UD0 ud0 = c3016bE0.a;
        C2199Vd1 v = ud0.v();
        int i = v.P;
        if (i > 0) {
            Object[] objArr = v.N;
            int i2 = 0;
            do {
                UD0 ud02 = (UD0) objArr[i2];
                if (c2199Vd1.P <= i2) {
                    c2199Vd1.c(ud02.k0.s);
                } else {
                    ZD0 zd02 = ud02.k0.s;
                    Object[] objArr2 = c2199Vd1.N;
                    Object obj = objArr2[i2];
                    objArr2[i2] = zd02;
                }
                i2++;
            } while (i2 < i);
        }
        c2199Vd1.p(ud0.n().size(), c2199Vd1.P);
        zd0.g0 = false;
        return c2199Vd1.g();
    }

    public final List m() {
        return this.k0.r.t0();
    }

    public final List n() {
        return v().g();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object, UG1] */
    public final C6332oT1 o() {
        if (!E() || this.t0) {
            return null;
        }
        if (!this.j0.f(8) || this.Z != null) {
            return this.Z;
        }
        ?? obj = new Object();
        obj.N = new C6332oT1();
        C2914ap1 snapshotObserver = ((C4105fa) XD0.a(this)).getSnapshotObserver();
        snapshotObserver.a(this, snapshotObserver.d, new B80(9, this, obj));
        C6332oT1 c6332oT1 = (C6332oT1) obj.N;
        this.Z = c6332oT1;
        return c6332oT1;
    }

    public final List p() {
        return ((C2199Vd1) this.R.O).g();
    }

    public final int q() {
        int i;
        ZD0 zd0 = this.k0.s;
        if (zd0 == null || (i = zd0.V) == 0) {
            return 3;
        }
        return i;
    }

    public final C7700tx0 r() {
        C7700tx0 c7700tx0 = this.d0;
        if (c7700tx0 != null) {
            return c7700tx0;
        }
        C7700tx0 c7700tx02 = new C7700tx0(this, this.c0);
        this.d0 = c7700tx02;
        return c7700tx02;
    }

    public final UD0 s() {
        UD0 ud0 = this.U;
        while (ud0 != null && ud0.N) {
            ud0 = ud0.U;
        }
        return ud0;
    }

    public final int t() {
        return this.k0.r.U;
    }

    public final String toString() {
        return AbstractC4853iY2.c(this) + " children: " + n().size() + " measurePolicy: " + this.c0;
    }

    public final C2199Vd1 u() {
        boolean z = this.b0;
        C2199Vd1 c2199Vd1 = this.a0;
        if (z) {
            c2199Vd1.h();
            c2199Vd1.d(c2199Vd1.P, v());
            Arrays.sort(c2199Vd1.N, 0, c2199Vd1.P, y0);
            this.b0 = false;
        }
        return c2199Vd1;
    }

    public final C2199Vd1 v() {
        d0();
        return this.Q == 0 ? (C2199Vd1) this.R.O : this.S;
    }

    public final void w(long j, C8410wn0 c8410wn0, boolean z, boolean z2) {
        XO xo = this.j0;
        AbstractC8883yg1 abstractC8883yg1 = (AbstractC8883yg1) xo.d;
        TK1 tk1 = AbstractC8883yg1.t0;
        ((AbstractC8883yg1) xo.d).d1(AbstractC8883yg1.w0, abstractC8883yg1.W0(j, true), c8410wn0, z, z2);
    }

    public final void x(int i, UD0 ud0) {
        if (!(ud0.U == null)) {
            StringBuilder sb = new StringBuilder("Cannot insert ");
            sb.append(ud0);
            sb.append(" because it already has a parent. This tree: ");
            sb.append(h(0));
            sb.append(" Other tree: ");
            UD0 ud02 = ud0.U;
            sb.append(ud02 != null ? ud02.h(0) : null);
            EX2.e(sb.toString());
            throw null;
        }
        if (ud0.V != null) {
            EX2.e("Cannot insert " + ud0 + " because it already has an owner. This tree: " + h(0) + " Other tree: " + ud0.h(0));
            throw null;
        }
        ud0.U = this;
        WW ww = this.R;
        ((C2199Vd1) ww.O).a(i, ud0);
        ((InterfaceC0439Ef0) ww.P).a();
        L();
        if (ud0.N) {
            this.Q++;
        }
        D();
        InterfaceC1723Qo1 interfaceC1723Qo1 = this.V;
        if (interfaceC1723Qo1 != null) {
            ud0.b(interfaceC1723Qo1);
        }
        if (ud0.k0.n > 0) {
            C3016bE0 c3016bE0 = this.k0;
            c3016bE0.b(c3016bE0.n + 1);
        }
    }

    public final void y() {
        if (this.n0) {
            XO xo = this.j0;
            AbstractC8883yg1 abstractC8883yg1 = (C5451kx0) xo.c;
            AbstractC8883yg1 abstractC8883yg12 = ((AbstractC8883yg1) xo.d).b0;
            this.m0 = null;
            while (true) {
                if (TX2.b(abstractC8883yg1, abstractC8883yg12)) {
                    break;
                }
                if ((abstractC8883yg1 != null ? abstractC8883yg1.r0 : null) != null) {
                    this.m0 = abstractC8883yg1;
                    break;
                }
                abstractC8883yg1 = abstractC8883yg1 != null ? abstractC8883yg1.b0 : null;
            }
        }
        AbstractC8883yg1 abstractC8883yg13 = this.m0;
        if (abstractC8883yg13 != null && abstractC8883yg13.r0 == null) {
            EX2.f("layer was not set");
            throw null;
        }
        if (abstractC8883yg13 != null) {
            abstractC8883yg13.f1();
            return;
        }
        UD0 s = s();
        if (s != null) {
            s.y();
        }
    }

    public final void z() {
        XO xo = this.j0;
        AbstractC8883yg1 abstractC8883yg1 = (AbstractC8883yg1) xo.d;
        C5451kx0 c5451kx0 = (C5451kx0) xo.c;
        while (abstractC8883yg1 != c5451kx0) {
            QD0 qd0 = (QD0) abstractC8883yg1;
            InterfaceC1619Po1 interfaceC1619Po1 = qd0.r0;
            if (interfaceC1619Po1 != null) {
                interfaceC1619Po1.invalidate();
            }
            abstractC8883yg1 = qd0.a0;
        }
        InterfaceC1619Po1 interfaceC1619Po12 = ((C5451kx0) xo.c).r0;
        if (interfaceC1619Po12 != null) {
            interfaceC1619Po12.invalidate();
        }
    }

    public UD0(boolean z, int i) {
        this.N = z;
        this.O = i;
        this.R = new WW(12, new C2199Vd1(new UD0[16]), new C7450sx0(this, 1));
        this.a0 = new C2199Vd1(new UD0[16]);
        this.b0 = true;
        this.c0 = w0;
        this.e0 = XD0.a;
        this.f0 = HD0.N;
        this.g0 = x0;
        InterfaceC3059bP.g.getClass();
        this.h0 = C2808aP.b;
        this.u0 = 3;
        this.v0 = 3;
        this.j0 = new XO(this);
        this.k0 = new C3016bE0(this);
        this.n0 = true;
        this.o0 = C9113zb1.b;
    }
}
