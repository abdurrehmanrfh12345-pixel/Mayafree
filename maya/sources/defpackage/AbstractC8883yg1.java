package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.LinkedHashMap;

/* renamed from: yg1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8883yg1 extends AbstractC8052vM0 implements F61, GD0, InterfaceC2659Zo1 {
    public static final TK1 t0;
    public static final DD0 u0;
    public static final float[] v0;
    public static final C2566Yr0 w0;
    public static final C3180bt0 x0;
    public final UD0 Y;
    public boolean Z;
    public AbstractC8883yg1 a0;
    public AbstractC8883yg1 b0;
    public boolean c0;
    public boolean d0;
    public InterfaceC0543Ff0 e0;
    public PW f0;
    public HD0 g0;
    public J61 i0;
    public LinkedHashMap j0;
    public float l0;
    public C0536Fd1 m0;
    public DD0 n0;
    public boolean q0;
    public InterfaceC1619Po1 r0;
    public C1183Lj0 s0;
    public float h0 = 0.8f;
    public long k0 = 0;
    public final K o0 = new K(this, 24);
    public final C7450sx0 p0 = new C7450sx0(this, 19);

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, TK1] */
    /* JADX WARN: Type inference failed for: r0v3, types: [Yr0, java.lang.Object] */
    static {
        ?? obj = new Object();
        obj.O = 1.0f;
        obj.P = 1.0f;
        obj.Q = 1.0f;
        long j = AbstractC1494Oj0.a;
        obj.U = j;
        obj.V = j;
        obj.Z = 8.0f;
        obj.a0 = C0269Co2.b;
        obj.b0 = PO2.a;
        obj.d0 = 0;
        obj.e0 = 9205357640488583168L;
        obj.f0 = AbstractC6793qJ2.a();
        obj.g0 = HD0.N;
        t0 = obj;
        u0 = new DD0();
        v0 = C4329gT0.a();
        w0 = new Object();
        x0 = new C3180bt0(6);
    }

    public AbstractC8883yg1(UD0 ud0) {
        this.Y = ud0;
        this.f0 = ud0.e0;
        this.g0 = ud0.f0;
    }

    public static AbstractC8883yg1 r1(GD0 gd0) {
        AbstractC8883yg1 abstractC8883yg1;
        C8802yM0 c8802yM0 = gd0 instanceof C8802yM0 ? (C8802yM0) gd0 : null;
        return (c8802yM0 == null || (abstractC8883yg1 = c8802yM0.N.Y) == null) ? (AbstractC8883yg1) gd0 : abstractC8883yg1;
    }

    @Override // defpackage.InterfaceC2659Zo1
    public final boolean C() {
        return (this.r0 == null || this.c0 || !this.Y.E()) ? false : true;
    }

    @Override // defpackage.AbstractC8052vM0
    public final AbstractC8052vM0 E0() {
        return this.a0;
    }

    @Override // defpackage.AbstractC8052vM0
    public final GD0 F0() {
        return this;
    }

    @Override // defpackage.AbstractC8052vM0
    public final boolean G0() {
        return this.i0 != null;
    }

    @Override // defpackage.AbstractC8052vM0
    public final UD0 H0() {
        return this.Y;
    }

    @Override // defpackage.GD0
    public final boolean I() {
        return Z0().Z;
    }

    @Override // defpackage.AbstractC8052vM0
    public final J61 I0() {
        J61 j61 = this.i0;
        if (j61 != null) {
            return j61;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier".toString());
    }

    @Override // defpackage.AbstractC8052vM0
    public final AbstractC8052vM0 J0() {
        return this.b0;
    }

    @Override // defpackage.GD0
    public final void K(float[] fArr) {
        InterfaceC1723Qo1 a = XD0.a(this.Y);
        u1(r1(IY2.d(this)), fArr);
        C4105fa c4105fa = (C4105fa) a;
        c4105fa.z();
        C4329gT0.g(fArr, c4105fa.C0);
        float e = C7891ui1.e(c4105fa.G0);
        float f = C7891ui1.f(c4105fa.G0);
        float[] fArr2 = c4105fa.B0;
        C4329gT0.d(fArr2);
        C4329gT0.i(fArr2, e, f);
        AbstractC9107za.g(fArr, fArr2);
    }

    @Override // defpackage.AbstractC8052vM0
    public final long K0() {
        return this.k0;
    }

    @Override // defpackage.GD0
    public final void M(GD0 gd0, float[] fArr) {
        AbstractC8883yg1 r1 = r1(gd0);
        r1.i1();
        AbstractC8883yg1 V0 = V0(r1);
        C4329gT0.d(fArr);
        r1.u1(V0, fArr);
        t1(V0, fArr);
    }

    @Override // defpackage.AbstractC8052vM0
    public final void M0() {
        C1183Lj0 c1183Lj0 = this.s0;
        if (c1183Lj0 != null) {
            m1(this.k0, this.l0, c1183Lj0);
        } else {
            p0(this.k0, this.l0, this.e0);
        }
    }

    @Override // defpackage.GD0
    public final WF1 N(GD0 gd0, boolean z) {
        if (!Z0().Z) {
            EX2.e("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        if (!gd0.I()) {
            EX2.e("LayoutCoordinates " + gd0 + " is not attached!");
            throw null;
        }
        AbstractC8883yg1 r1 = r1(gd0);
        r1.i1();
        AbstractC8883yg1 V0 = V0(r1);
        C0536Fd1 c0536Fd1 = this.m0;
        if (c0536Fd1 == null) {
            c0536Fd1 = new C0536Fd1();
            c0536Fd1.b = 0.0f;
            c0536Fd1.c = 0.0f;
            c0536Fd1.d = 0.0f;
            c0536Fd1.e = 0.0f;
            this.m0 = c0536Fd1;
        }
        c0536Fd1.b = 0.0f;
        c0536Fd1.c = 0.0f;
        c0536Fd1.d = (int) (gd0.V() >> 32);
        c0536Fd1.e = (int) (gd0.V() & 4294967295L);
        while (r1 != V0) {
            r1.o1(c0536Fd1, z, false);
            if (c0536Fd1.f()) {
                return WF1.e;
            }
            r1 = r1.b0;
        }
        N0(V0, c0536Fd1, z);
        return new WF1(c0536Fd1.b, c0536Fd1.c, c0536Fd1.d, c0536Fd1.e);
    }

    public final void N0(AbstractC8883yg1 abstractC8883yg1, C0536Fd1 c0536Fd1, boolean z) {
        if (abstractC8883yg1 == this) {
            return;
        }
        AbstractC8883yg1 abstractC8883yg12 = this.b0;
        if (abstractC8883yg12 != null) {
            abstractC8883yg12.N0(abstractC8883yg1, c0536Fd1, z);
        }
        long j = this.k0;
        float f = (int) (j >> 32);
        c0536Fd1.b -= f;
        c0536Fd1.d -= f;
        float f2 = (int) (j & 4294967295L);
        c0536Fd1.c -= f2;
        c0536Fd1.e -= f2;
        InterfaceC1619Po1 interfaceC1619Po1 = this.r0;
        if (interfaceC1619Po1 != null) {
            interfaceC1619Po1.e(c0536Fd1, true);
            if (this.d0 && z) {
                long j2 = this.P;
                c0536Fd1.e(0.0f, 0.0f, (int) (j2 >> 32), (int) (j2 & 4294967295L));
            }
        }
    }

    public final long O0(AbstractC8883yg1 abstractC8883yg1, long j) {
        if (abstractC8883yg1 == this) {
            return j;
        }
        AbstractC8883yg1 abstractC8883yg12 = this.b0;
        return (abstractC8883yg12 == null || TX2.b(abstractC8883yg1, abstractC8883yg12)) ? W0(j, true) : W0(abstractC8883yg12.O0(abstractC8883yg1, j), true);
    }

    public final long P0(long j) {
        return KZ2.a(Math.max(0.0f, (C5716m02.d(j) - m0()) / 2.0f), Math.max(0.0f, (C5716m02.b(j) - l0()) / 2.0f));
    }

    public final float Q0(long j, long j2) {
        if (m0() >= C5716m02.d(j2) && l0() >= C5716m02.b(j2)) {
            return Float.POSITIVE_INFINITY;
        }
        long P0 = P0(j2);
        float d = C5716m02.d(P0);
        float b = C5716m02.b(P0);
        float e = C7891ui1.e(j);
        float max = Math.max(0.0f, e < 0.0f ? -e : e - m0());
        float f = C7891ui1.f(j);
        long a = HO2.a(max, Math.max(0.0f, f < 0.0f ? -f : f - l0()));
        if ((d <= 0.0f && b <= 0.0f) || C7891ui1.e(a) > d || C7891ui1.f(a) > b) {
            return Float.POSITIVE_INFINITY;
        }
        float intBitsToFloat = Float.intBitsToFloat((int) (a >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (a & 4294967295L));
        return (intBitsToFloat2 * intBitsToFloat2) + (intBitsToFloat * intBitsToFloat);
    }

    public final void R0(InterfaceC2489Xy interfaceC2489Xy, C1183Lj0 c1183Lj0) {
        InterfaceC1619Po1 interfaceC1619Po1 = this.r0;
        if (interfaceC1619Po1 != null) {
            interfaceC1619Po1.g(interfaceC2489Xy, c1183Lj0);
            return;
        }
        long j = this.k0;
        float f = (int) (j >> 32);
        float f2 = (int) (j & 4294967295L);
        interfaceC2489Xy.f(f, f2);
        T0(interfaceC2489Xy, c1183Lj0);
        interfaceC2489Xy.f(-f, -f2);
    }

    public final void S0(InterfaceC2489Xy interfaceC2489Xy, C8861yb c8861yb) {
        long j = this.P;
        interfaceC2489Xy.getClass();
        interfaceC2489Xy.s(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, c8861yb);
    }

    public final void T0(InterfaceC2489Xy interfaceC2489Xy, C1183Lj0 c1183Lj0) {
        AbstractC0112Bb1 a1 = a1(4);
        if (a1 == null) {
            l1(interfaceC2489Xy, c1183Lj0);
            return;
        }
        UD0 ud0 = this.Y;
        ud0.getClass();
        WD0 sharedDrawScope = ((C4105fa) XD0.a(ud0)).getSharedDrawScope();
        long c = OX2.c(this.P);
        sharedDrawScope.getClass();
        C2199Vd1 c2199Vd1 = null;
        while (a1 != null) {
            if (a1 instanceof Z00) {
                sharedDrawScope.c(interfaceC2489Xy, c, this, (Z00) a1, c1183Lj0);
            } else if ((a1.P & 4) != 0 && (a1 instanceof AbstractC9091zW)) {
                int i = 0;
                for (AbstractC0112Bb1 abstractC0112Bb1 = ((AbstractC9091zW) a1).b0; abstractC0112Bb1 != null; abstractC0112Bb1 = abstractC0112Bb1.S) {
                    if ((abstractC0112Bb1.P & 4) != 0) {
                        i++;
                        if (i == 1) {
                            a1 = abstractC0112Bb1;
                        } else {
                            if (c2199Vd1 == null) {
                                c2199Vd1 = new C2199Vd1(new AbstractC0112Bb1[16]);
                            }
                            if (a1 != null) {
                                c2199Vd1.c(a1);
                                a1 = null;
                            }
                            c2199Vd1.c(abstractC0112Bb1);
                        }
                    }
                }
                if (i == 1) {
                }
            }
            a1 = AbstractC4793iJ2.b(c2199Vd1);
        }
    }

    public abstract void U0();

    @Override // defpackage.GD0
    public final long V() {
        return this.P;
    }

    public final AbstractC8883yg1 V0(AbstractC8883yg1 abstractC8883yg1) {
        UD0 ud0 = abstractC8883yg1.Y;
        UD0 ud02 = this.Y;
        if (ud0 == ud02) {
            AbstractC0112Bb1 Z0 = abstractC8883yg1.Z0();
            AbstractC0112Bb1 abstractC0112Bb1 = Z0().N;
            if (!abstractC0112Bb1.Z) {
                EX2.e("visitLocalAncestors called on an unattached node");
                throw null;
            }
            for (AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1.R; abstractC0112Bb12 != null; abstractC0112Bb12 = abstractC0112Bb12.R) {
                if ((abstractC0112Bb12.P & 2) != 0 && abstractC0112Bb12 == Z0) {
                    return abstractC8883yg1;
                }
            }
            return this;
        }
        while (ud0.X > ud02.X) {
            ud0 = ud0.s();
        }
        UD0 ud03 = ud02;
        while (ud03.X > ud0.X) {
            ud03 = ud03.s();
        }
        while (ud0 != ud03) {
            ud0 = ud0.s();
            ud03 = ud03.s();
            if (ud0 == null || ud03 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        return ud03 == ud02 ? this : ud0 == abstractC8883yg1.Y ? abstractC8883yg1 : (C5451kx0) ud0.j0.c;
    }

    @Override // defpackage.GD0
    public final long W(long j) {
        if (!Z0().Z) {
            EX2.e("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        i1();
        for (AbstractC8883yg1 abstractC8883yg1 = this; abstractC8883yg1 != null; abstractC8883yg1 = abstractC8883yg1.b0) {
            j = abstractC8883yg1.s1(j, true);
        }
        return j;
    }

    public final long W0(long j, boolean z) {
        if (z || !this.S) {
            long j2 = this.k0;
            j = HO2.a(C7891ui1.e(j) - ((int) (j2 >> 32)), C7891ui1.f(j) - ((int) (j2 & 4294967295L)));
        }
        InterfaceC1619Po1 interfaceC1619Po1 = this.r0;
        return interfaceC1619Po1 != null ? interfaceC1619Po1.b(j, true) : j;
    }

    public abstract AbstractC8552xM0 X0();

    public final long Y0() {
        return this.f0.f0(this.Y.g0.g());
    }

    public abstract AbstractC0112Bb1 Z0();

    @Override // defpackage.PW
    public final float a() {
        return this.Y.e0.a();
    }

    public final AbstractC0112Bb1 a1(int i) {
        boolean h = AbstractC9133zg1.h(i);
        AbstractC0112Bb1 Z0 = Z0();
        if (!h && (Z0 = Z0.R) == null) {
            return null;
        }
        for (AbstractC0112Bb1 b1 = b1(h); b1 != null && (b1.Q & i) != 0; b1 = b1.S) {
            if ((b1.P & i) != 0) {
                return b1;
            }
            if (b1 == Z0) {
                return null;
            }
        }
        return null;
    }

    public final AbstractC0112Bb1 b1(boolean z) {
        AbstractC0112Bb1 Z0;
        XO xo = this.Y.j0;
        if (((AbstractC8883yg1) xo.d) == this) {
            return (AbstractC0112Bb1) xo.f;
        }
        if (z) {
            AbstractC8883yg1 abstractC8883yg1 = this.b0;
            if (abstractC8883yg1 != null && (Z0 = abstractC8883yg1.Z0()) != null) {
                return Z0.S;
            }
        } else {
            AbstractC8883yg1 abstractC8883yg12 = this.b0;
            if (abstractC8883yg12 != null) {
                return abstractC8883yg12.Z0();
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final void c1(AbstractC0112Bb1 abstractC0112Bb1, InterfaceC8133vg1 interfaceC8133vg1, long j, C8410wn0 c8410wn0, boolean z, boolean z2) {
        if (abstractC0112Bb1 == null) {
            e1(interfaceC8133vg1, j, c8410wn0, z, z2);
            return;
        }
        c8410wn0.e(abstractC0112Bb1, -1.0f, z2, new C8383wg1(this, abstractC0112Bb1, interfaceC8133vg1, j, c8410wn0, z, z2));
        AbstractC8883yg1 abstractC8883yg1 = abstractC0112Bb1.U;
        if (abstractC8883yg1 != null) {
            AbstractC0112Bb1 b1 = abstractC8883yg1.b1(AbstractC9133zg1.h(16));
            if (b1 != null && b1.Z) {
                AbstractC0112Bb1 abstractC0112Bb12 = b1.N;
                if (!abstractC0112Bb12.Z) {
                    EX2.e("visitLocalDescendants called on an unattached node");
                    throw null;
                }
                if ((abstractC0112Bb12.Q & 16) != 0) {
                    while (abstractC0112Bb12 != null) {
                        if ((abstractC0112Bb12.P & 16) != 0) {
                            AbstractC9091zW abstractC9091zW = abstractC0112Bb12;
                            ?? r5 = 0;
                            while (abstractC9091zW != 0) {
                                if (abstractC9091zW instanceof RA1) {
                                    if (((RA1) abstractC9091zW).Z()) {
                                        return;
                                    }
                                } else if ((abstractC9091zW.P & 16) != 0 && (abstractC9091zW instanceof AbstractC9091zW)) {
                                    AbstractC0112Bb1 abstractC0112Bb13 = abstractC9091zW.b0;
                                    int i = 0;
                                    abstractC9091zW = abstractC9091zW;
                                    r5 = r5;
                                    while (abstractC0112Bb13 != null) {
                                        if ((abstractC0112Bb13.P & 16) != 0) {
                                            i++;
                                            r5 = r5;
                                            if (i == 1) {
                                                abstractC9091zW = abstractC0112Bb13;
                                            } else {
                                                if (r5 == 0) {
                                                    r5 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                                }
                                                if (abstractC9091zW != 0) {
                                                    r5.c(abstractC9091zW);
                                                    abstractC9091zW = 0;
                                                }
                                                r5.c(abstractC0112Bb13);
                                            }
                                        }
                                        abstractC0112Bb13 = abstractC0112Bb13.S;
                                        abstractC9091zW = abstractC9091zW;
                                        r5 = r5;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                abstractC9091zW = AbstractC4793iJ2.b(r5);
                            }
                        }
                        abstractC0112Bb12 = abstractC0112Bb12.S;
                    }
                }
            }
            c8410wn0.R = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00f5, code lost:
    
        if (defpackage.KJ2.a(r21.d(), defpackage.ZT2.c(r15, r23)) > 0) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d1(InterfaceC8133vg1 interfaceC8133vg1, long j, C8410wn0 c8410wn0, boolean z, boolean z2) {
        InterfaceC1619Po1 interfaceC1619Po1;
        AbstractC0112Bb1 a1 = a1(interfaceC8133vg1.f());
        if (!HO2.e(j) || ((interfaceC1619Po1 = this.r0) != null && this.d0 && !interfaceC1619Po1.l(j))) {
            if (z) {
                float Q0 = Q0(j, Y0());
                if (Float.isInfinite(Q0) || Float.isNaN(Q0)) {
                    return;
                }
                if (c8410wn0.P != TK.l(c8410wn0)) {
                    if (KJ2.a(c8410wn0.d(), ZT2.c(Q0, false)) <= 0) {
                        return;
                    }
                }
                boolean z3 = false;
                if (a1 == null) {
                    e1(interfaceC8133vg1, j, c8410wn0, z, false);
                    return;
                } else {
                    c8410wn0.e(a1, Q0, false, new C8633xg1(this, a1, interfaceC8133vg1, j, c8410wn0, z, z3, Q0, 0));
                    return;
                }
            }
            return;
        }
        if (a1 == null) {
            e1(interfaceC8133vg1, j, c8410wn0, z, z2);
            return;
        }
        float e = C7891ui1.e(j);
        float f = C7891ui1.f(j);
        if (e >= 0.0f && f >= 0.0f && e < m0() && f < l0()) {
            c1(a1, interfaceC8133vg1, j, c8410wn0, z, z2);
            return;
        }
        float Q02 = !z ? Float.POSITIVE_INFINITY : Q0(j, Y0());
        if (!Float.isInfinite(Q02) && !Float.isNaN(Q02)) {
            if (c8410wn0.P != TK.l(c8410wn0)) {
            }
            c8410wn0.e(a1, Q02, z2, new C8633xg1(this, a1, interfaceC8133vg1, j, c8410wn0, z, z2, Q02, 0));
            return;
        }
        q1(a1, interfaceC8133vg1, j, c8410wn0, z, z2, Q02);
    }

    public void e1(InterfaceC8133vg1 interfaceC8133vg1, long j, C8410wn0 c8410wn0, boolean z, boolean z2) {
        AbstractC8883yg1 abstractC8883yg1 = this.a0;
        if (abstractC8883yg1 != null) {
            abstractC8883yg1.d1(interfaceC8133vg1, abstractC8883yg1.W0(j, true), c8410wn0, z, z2);
        }
    }

    @Override // defpackage.GD0
    public final long f(long j) {
        if (!Z0().Z) {
            EX2.e("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        GD0 d = IY2.d(this);
        C4105fa c4105fa = (C4105fa) XD0.a(this.Y);
        c4105fa.z();
        return h1(d, C7891ui1.h(C4329gT0.b(j, c4105fa.D0), d.W(0L)));
    }

    public final void f1() {
        InterfaceC1619Po1 interfaceC1619Po1 = this.r0;
        if (interfaceC1619Po1 != null) {
            interfaceC1619Po1.invalidate();
            return;
        }
        AbstractC8883yg1 abstractC8883yg1 = this.b0;
        if (abstractC8883yg1 != null) {
            abstractC8883yg1.f1();
        }
    }

    @Override // defpackage.GD0
    public final long g(long j) {
        long W = W(j);
        C4105fa c4105fa = (C4105fa) XD0.a(this.Y);
        c4105fa.z();
        return C4329gT0.b(W, c4105fa.C0);
    }

    public final boolean g1() {
        if (this.r0 != null && this.h0 <= 0.0f) {
            return true;
        }
        AbstractC8883yg1 abstractC8883yg1 = this.b0;
        if (abstractC8883yg1 != null) {
            return abstractC8883yg1.g1();
        }
        return false;
    }

    @Override // defpackage.InterfaceC5459kz0
    public final HD0 getLayoutDirection() {
        return this.Y.f0;
    }

    public final long h1(GD0 gd0, long j) {
        if (gd0 instanceof C8802yM0) {
            ((C8802yM0) gd0).N.Y.i1();
            return ((C8802yM0) gd0).b(this, j ^ (-9223372034707292160L)) ^ (-9223372034707292160L);
        }
        AbstractC8883yg1 r1 = r1(gd0);
        r1.i1();
        AbstractC8883yg1 V0 = V0(r1);
        while (r1 != V0) {
            j = r1.s1(j, true);
            r1 = r1.b0;
        }
        return O0(V0, j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // defpackage.AbstractC8693xv1, defpackage.F61
    public final Object i() {
        UD0 ud0 = this.Y;
        if (!ud0.j0.f(64)) {
            return null;
        }
        Z0();
        Object obj = null;
        for (AbstractC0112Bb1 abstractC0112Bb1 = (C8630xf2) ud0.j0.e; abstractC0112Bb1 != null; abstractC0112Bb1 = abstractC0112Bb1.R) {
            if ((abstractC0112Bb1.P & 64) != 0) {
                AbstractC9091zW abstractC9091zW = abstractC0112Bb1;
                ?? r6 = 0;
                while (abstractC9091zW != 0) {
                    if (abstractC9091zW instanceof InterfaceC3920eq1) {
                        obj = ((InterfaceC3920eq1) abstractC9091zW).I(ud0.e0, obj);
                    } else if ((abstractC9091zW.P & 64) != 0 && (abstractC9091zW instanceof AbstractC9091zW)) {
                        AbstractC0112Bb1 abstractC0112Bb12 = abstractC9091zW.b0;
                        int i = 0;
                        abstractC9091zW = abstractC9091zW;
                        r6 = r6;
                        while (abstractC0112Bb12 != null) {
                            if ((abstractC0112Bb12.P & 64) != 0) {
                                i++;
                                r6 = r6;
                                if (i == 1) {
                                    abstractC9091zW = abstractC0112Bb12;
                                } else {
                                    if (r6 == 0) {
                                        r6 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                    }
                                    if (abstractC9091zW != 0) {
                                        r6.c(abstractC9091zW);
                                        abstractC9091zW = 0;
                                    }
                                    r6.c(abstractC0112Bb12);
                                }
                            }
                            abstractC0112Bb12 = abstractC0112Bb12.S;
                            abstractC9091zW = abstractC9091zW;
                            r6 = r6;
                        }
                        if (i == 1) {
                        }
                    }
                    abstractC9091zW = AbstractC4793iJ2.b(r6);
                }
            }
        }
        return obj;
    }

    public final void i1() {
        C3016bE0 c3016bE0 = this.Y.k0;
        int i = c3016bE0.a.k0.c;
        if (i == 3 || i == 4) {
            if (c3016bE0.r.k0) {
                c3016bE0.e(true);
            } else {
                c3016bE0.d(true);
            }
        }
        if (i == 4) {
            ZD0 zd0 = c3016bE0.s;
            if (zd0 == null || !zd0.h0) {
                c3016bE0.f(true);
            } else {
                c3016bE0.g(true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r7v7, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void j1() {
        AbstractC0112Bb1 abstractC0112Bb1;
        AbstractC0112Bb1 b1 = b1(AbstractC9133zg1.h(128));
        if (b1 == null || (b1.N.Q & 128) == 0) {
            return;
        }
        V42 c = AbstractC4965j03.c();
        InterfaceC0543Ff0 f = c != null ? c.f() : null;
        V42 d = AbstractC4965j03.d(c);
        try {
            boolean h = AbstractC9133zg1.h(128);
            if (h) {
                abstractC0112Bb1 = Z0();
            } else {
                abstractC0112Bb1 = Z0().R;
                if (abstractC0112Bb1 == null) {
                }
            }
            for (AbstractC0112Bb1 b12 = b1(h); b12 != null; b12 = b12.S) {
                if ((b12.Q & 128) == 0) {
                    break;
                }
                if ((b12.P & 128) != 0) {
                    ?? r8 = 0;
                    AbstractC9091zW abstractC9091zW = b12;
                    while (abstractC9091zW != 0) {
                        if (abstractC9091zW instanceof ED0) {
                            ((ED0) abstractC9091zW).t(this.P);
                        } else if ((abstractC9091zW.P & 128) != 0 && (abstractC9091zW instanceof AbstractC9091zW)) {
                            AbstractC0112Bb1 abstractC0112Bb12 = abstractC9091zW.b0;
                            int i = 0;
                            abstractC9091zW = abstractC9091zW;
                            r8 = r8;
                            while (abstractC0112Bb12 != null) {
                                if ((abstractC0112Bb12.P & 128) != 0) {
                                    i++;
                                    r8 = r8;
                                    if (i == 1) {
                                        abstractC9091zW = abstractC0112Bb12;
                                    } else {
                                        if (r8 == 0) {
                                            r8 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                        }
                                        if (abstractC9091zW != 0) {
                                            r8.c(abstractC9091zW);
                                            abstractC9091zW = 0;
                                        }
                                        r8.c(abstractC0112Bb12);
                                    }
                                }
                                abstractC0112Bb12 = abstractC0112Bb12.S;
                                abstractC9091zW = abstractC9091zW;
                                r8 = r8;
                            }
                            if (i == 1) {
                            }
                        }
                        abstractC9091zW = AbstractC4793iJ2.b(r8);
                    }
                }
                if (b12 == abstractC0112Bb1) {
                    break;
                }
            }
        } finally {
            AbstractC4965j03.f(c, d, f);
        }
    }

    @Override // defpackage.GD0
    public final GD0 k() {
        if (Z0().Z) {
            i1();
            return ((AbstractC8883yg1) this.Y.j0.d).b0;
        }
        EX2.e("LayoutCoordinate operations are only valid when isAttached is true");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final void k1() {
        boolean h = AbstractC9133zg1.h(128);
        AbstractC0112Bb1 Z0 = Z0();
        if (!h && (Z0 = Z0.R) == null) {
            return;
        }
        for (AbstractC0112Bb1 b1 = b1(h); b1 != null && (b1.Q & 128) != 0; b1 = b1.S) {
            if ((b1.P & 128) != 0) {
                AbstractC9091zW abstractC9091zW = b1;
                ?? r5 = 0;
                while (abstractC9091zW != 0) {
                    if (abstractC9091zW instanceof ED0) {
                        ((ED0) abstractC9091zW).p(this);
                    } else if ((abstractC9091zW.P & 128) != 0 && (abstractC9091zW instanceof AbstractC9091zW)) {
                        AbstractC0112Bb1 abstractC0112Bb1 = abstractC9091zW.b0;
                        int i = 0;
                        abstractC9091zW = abstractC9091zW;
                        r5 = r5;
                        while (abstractC0112Bb1 != null) {
                            if ((abstractC0112Bb1.P & 128) != 0) {
                                i++;
                                r5 = r5;
                                if (i == 1) {
                                    abstractC9091zW = abstractC0112Bb1;
                                } else {
                                    if (r5 == 0) {
                                        r5 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                    }
                                    if (abstractC9091zW != 0) {
                                        r5.c(abstractC9091zW);
                                        abstractC9091zW = 0;
                                    }
                                    r5.c(abstractC0112Bb1);
                                }
                            }
                            abstractC0112Bb1 = abstractC0112Bb1.S;
                            abstractC9091zW = abstractC9091zW;
                            r5 = r5;
                        }
                        if (i == 1) {
                        }
                    }
                    abstractC9091zW = AbstractC4793iJ2.b(r5);
                }
            }
            if (b1 == Z0) {
                return;
            }
        }
    }

    public abstract void l1(InterfaceC2489Xy interfaceC2489Xy, C1183Lj0 c1183Lj0);

    public abstract void m1(long j, float f, C1183Lj0 c1183Lj0);

    @Override // defpackage.PW
    public final float n() {
        return this.Y.e0.n();
    }

    public final void n1(long j, float f, InterfaceC0543Ff0 interfaceC0543Ff0, C1183Lj0 c1183Lj0) {
        UD0 ud0 = this.Y;
        if (c1183Lj0 == null) {
            if (this.s0 != null) {
                this.s0 = null;
                v1(null, false);
            }
            v1(interfaceC0543Ff0, false);
        } else {
            if (interfaceC0543Ff0 != null) {
                EX2.d("both ways to create layers shouldn't be used together");
                throw null;
            }
            if (this.s0 != c1183Lj0) {
                this.s0 = null;
                v1(null, false);
                this.s0 = c1183Lj0;
            }
            if (this.r0 == null) {
                C4105fa c4105fa = (C4105fa) XD0.a(ud0);
                K k = this.o0;
                C7450sx0 c7450sx0 = this.p0;
                InterfaceC1619Po1 g = c4105fa.g(k, c7450sx0, c1183Lj0);
                g.c(this.P);
                g.j(j);
                this.r0 = g;
                ud0.n0 = true;
                c7450sx0.a();
            }
        }
        if (!C8454wy0.a(this.k0, j)) {
            this.k0 = j;
            ud0.k0.r.F0();
            InterfaceC1619Po1 interfaceC1619Po1 = this.r0;
            if (interfaceC1619Po1 != null) {
                interfaceC1619Po1.j(j);
            } else {
                AbstractC8883yg1 abstractC8883yg1 = this.b0;
                if (abstractC8883yg1 != null) {
                    abstractC8883yg1.f1();
                }
            }
            AbstractC8052vM0.L0(this);
            InterfaceC1723Qo1 interfaceC1723Qo1 = ud0.V;
            if (interfaceC1723Qo1 != null) {
                ((C4105fa) interfaceC1723Qo1).u(ud0);
            }
        }
        this.l0 = f;
        if (this.U) {
            return;
        }
        x0(new C9193zv1(I0(), this));
    }

    public final void o1(C0536Fd1 c0536Fd1, boolean z, boolean z2) {
        InterfaceC1619Po1 interfaceC1619Po1 = this.r0;
        if (interfaceC1619Po1 != null) {
            if (this.d0) {
                if (z2) {
                    long Y0 = Y0();
                    float d = C5716m02.d(Y0) / 2.0f;
                    float b = C5716m02.b(Y0) / 2.0f;
                    long j = this.P;
                    c0536Fd1.e(-d, -b, ((int) (j >> 32)) + d, ((int) (j & 4294967295L)) + b);
                } else if (z) {
                    long j2 = this.P;
                    c0536Fd1.e(0.0f, 0.0f, (int) (j2 >> 32), (int) (j2 & 4294967295L));
                }
                if (c0536Fd1.f()) {
                    return;
                }
            }
            interfaceC1619Po1.e(c0536Fd1, false);
        }
        long j3 = this.k0;
        float f = (int) (j3 >> 32);
        c0536Fd1.b += f;
        c0536Fd1.d += f;
        float f2 = (int) (j3 & 4294967295L);
        c0536Fd1.c += f2;
        c0536Fd1.e += f2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void p1(J61 j61) {
        AbstractC8883yg1 abstractC8883yg1;
        J61 j612 = this.i0;
        if (j61 != j612) {
            this.i0 = j61;
            UD0 ud0 = this.Y;
            if (j612 == null || j61.b() != j612.b() || j61.a() != j612.a()) {
                int b = j61.b();
                int a = j61.a();
                InterfaceC1619Po1 interfaceC1619Po1 = this.r0;
                if (interfaceC1619Po1 != null) {
                    interfaceC1619Po1.c(OX2.a(b, a));
                } else if (ud0.F() && (abstractC8883yg1 = this.b0) != null) {
                    abstractC8883yg1.f1();
                }
                q0(OX2.a(b, a));
                if (this.e0 != null) {
                    w1(false);
                }
                boolean h = AbstractC9133zg1.h(4);
                AbstractC0112Bb1 Z0 = Z0();
                if (h || (Z0 = Z0.R) != null) {
                    for (AbstractC0112Bb1 b1 = b1(h); b1 != null && (b1.Q & 4) != 0; b1 = b1.S) {
                        if ((b1.P & 4) != 0) {
                            AbstractC9091zW abstractC9091zW = b1;
                            ?? r8 = 0;
                            while (abstractC9091zW != 0) {
                                if (abstractC9091zW instanceof Z00) {
                                    ((Z00) abstractC9091zW).t0();
                                } else if ((abstractC9091zW.P & 4) != 0 && (abstractC9091zW instanceof AbstractC9091zW)) {
                                    AbstractC0112Bb1 abstractC0112Bb1 = abstractC9091zW.b0;
                                    int i = 0;
                                    abstractC9091zW = abstractC9091zW;
                                    r8 = r8;
                                    while (abstractC0112Bb1 != null) {
                                        if ((abstractC0112Bb1.P & 4) != 0) {
                                            i++;
                                            r8 = r8;
                                            if (i == 1) {
                                                abstractC9091zW = abstractC0112Bb1;
                                            } else {
                                                if (r8 == 0) {
                                                    r8 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                                }
                                                if (abstractC9091zW != 0) {
                                                    r8.c(abstractC9091zW);
                                                    abstractC9091zW = 0;
                                                }
                                                r8.c(abstractC0112Bb1);
                                            }
                                        }
                                        abstractC0112Bb1 = abstractC0112Bb1.S;
                                        abstractC9091zW = abstractC9091zW;
                                        r8 = r8;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                abstractC9091zW = AbstractC4793iJ2.b(r8);
                            }
                        }
                        if (b1 == Z0) {
                            break;
                        }
                    }
                }
                InterfaceC1723Qo1 interfaceC1723Qo1 = ud0.V;
                if (interfaceC1723Qo1 != null) {
                    ((C4105fa) interfaceC1723Qo1).u(ud0);
                }
            }
            LinkedHashMap linkedHashMap = this.j0;
            if (((linkedHashMap == null || linkedHashMap.isEmpty()) && !(!j61.c().isEmpty())) || TX2.b(j61.c(), this.j0)) {
                return;
            }
            ud0.k0.r.h0.g();
            LinkedHashMap linkedHashMap2 = this.j0;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                this.j0 = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(j61.c());
        }
    }

    public final void q1(AbstractC0112Bb1 abstractC0112Bb1, InterfaceC8133vg1 interfaceC8133vg1, long j, C8410wn0 c8410wn0, boolean z, boolean z2, float f) {
        if (abstractC0112Bb1 == null) {
            e1(interfaceC8133vg1, j, c8410wn0, z, z2);
            return;
        }
        if (!interfaceC8133vg1.e(abstractC0112Bb1)) {
            q1(SN2.b(abstractC0112Bb1, interfaceC8133vg1.f()), interfaceC8133vg1, j, c8410wn0, z, z2, f);
            return;
        }
        C8633xg1 c8633xg1 = new C8633xg1(this, abstractC0112Bb1, interfaceC8133vg1, j, c8410wn0, z, z2, f, 1);
        if (c8410wn0.P == TK.l(c8410wn0)) {
            c8410wn0.e(abstractC0112Bb1, f, z2, c8633xg1);
            if (c8410wn0.P + 1 == TK.l(c8410wn0)) {
                c8410wn0.f();
                return;
            }
            return;
        }
        long d = c8410wn0.d();
        int i = c8410wn0.P;
        c8410wn0.P = TK.l(c8410wn0);
        c8410wn0.e(abstractC0112Bb1, f, z2, c8633xg1);
        if (c8410wn0.P + 1 < TK.l(c8410wn0) && KJ2.a(d, c8410wn0.d()) > 0) {
            int i2 = c8410wn0.P + 1;
            int i3 = i + 1;
            Object[] objArr = c8410wn0.N;
            AbstractC6140ni.i(objArr, objArr, i3, i2, c8410wn0.Q);
            long[] jArr = c8410wn0.O;
            System.arraycopy(jArr, i2, jArr, i3, c8410wn0.Q - i2);
            c8410wn0.P = ((c8410wn0.Q + i) - c8410wn0.P) - 1;
        }
        c8410wn0.f();
        c8410wn0.P = i;
    }

    public final long s1(long j, boolean z) {
        InterfaceC1619Po1 interfaceC1619Po1 = this.r0;
        if (interfaceC1619Po1 != null) {
            j = interfaceC1619Po1.b(j, false);
        }
        if (!z && this.S) {
            return j;
        }
        long j2 = this.k0;
        return HO2.a(C7891ui1.e(j) + ((int) (j2 >> 32)), C7891ui1.f(j) + ((int) (j2 & 4294967295L)));
    }

    @Override // defpackage.GD0
    public final long t(GD0 gd0, long j) {
        return h1(gd0, j);
    }

    public final void t1(AbstractC8883yg1 abstractC8883yg1, float[] fArr) {
        if (TX2.b(abstractC8883yg1, this)) {
            return;
        }
        this.b0.t1(abstractC8883yg1, fArr);
        if (!C8454wy0.a(this.k0, 0L)) {
            float[] fArr2 = v0;
            C4329gT0.d(fArr2);
            long j = this.k0;
            C4329gT0.i(fArr2, -((int) (j >> 32)), -((int) (j & 4294967295L)));
            C4329gT0.g(fArr, fArr2);
        }
        InterfaceC1619Po1 interfaceC1619Po1 = this.r0;
        if (interfaceC1619Po1 != null) {
            interfaceC1619Po1.h(fArr);
        }
    }

    public final void u1(AbstractC8883yg1 abstractC8883yg1, float[] fArr) {
        for (AbstractC8883yg1 abstractC8883yg12 = this; !abstractC8883yg12.equals(abstractC8883yg1); abstractC8883yg12 = abstractC8883yg12.b0) {
            InterfaceC1619Po1 interfaceC1619Po1 = abstractC8883yg12.r0;
            if (interfaceC1619Po1 != null) {
                interfaceC1619Po1.d(fArr);
            }
            if (!C8454wy0.a(abstractC8883yg12.k0, 0L)) {
                float[] fArr2 = v0;
                C4329gT0.d(fArr2);
                C4329gT0.i(fArr2, (int) (r1 >> 32), (int) (r1 & 4294967295L));
                C4329gT0.g(fArr, fArr2);
            }
        }
    }

    @Override // defpackage.GD0
    public final long v(long j) {
        if (Z0().Z) {
            return h1(IY2.d(this), ((C4105fa) XD0.a(this.Y)).C(j));
        }
        EX2.e("LayoutCoordinate operations are only valid when isAttached is true");
        throw null;
    }

    public final void v1(InterfaceC0543Ff0 interfaceC0543Ff0, boolean z) {
        InterfaceC1723Qo1 interfaceC1723Qo1;
        if (!(interfaceC0543Ff0 == null || this.s0 == null)) {
            EX2.d("layerBlock can't be provided when explicitLayer is provided");
            throw null;
        }
        UD0 ud0 = this.Y;
        boolean z2 = (!z && this.e0 == interfaceC0543Ff0 && TX2.b(this.f0, ud0.e0) && this.g0 == ud0.f0) ? false : true;
        this.f0 = ud0.e0;
        this.g0 = ud0.f0;
        boolean E = ud0.E();
        C7450sx0 c7450sx0 = this.p0;
        if (!E || interfaceC0543Ff0 == null) {
            this.e0 = null;
            InterfaceC1619Po1 interfaceC1619Po1 = this.r0;
            if (interfaceC1619Po1 != null) {
                interfaceC1619Po1.i();
                ud0.n0 = true;
                c7450sx0.a();
                if (Z0().Z && (interfaceC1723Qo1 = ud0.V) != null) {
                    ((C4105fa) interfaceC1723Qo1).u(ud0);
                }
            }
            this.r0 = null;
            this.q0 = false;
            return;
        }
        this.e0 = interfaceC0543Ff0;
        if (this.r0 != null) {
            if (z2) {
                w1(true);
                return;
            }
            return;
        }
        InterfaceC1619Po1 g = ((C4105fa) XD0.a(ud0)).g(this.o0, c7450sx0, null);
        g.c(this.P);
        g.j(this.k0);
        this.r0 = g;
        w1(true);
        ud0.n0 = true;
        c7450sx0.a();
    }

    public final void w1(boolean z) {
        InterfaceC1723Qo1 interfaceC1723Qo1;
        if (this.s0 != null) {
            return;
        }
        InterfaceC1619Po1 interfaceC1619Po1 = this.r0;
        if (interfaceC1619Po1 == null) {
            if (this.e0 == null) {
                return;
            }
            EX2.e("null layer with a non-null layerBlock");
            throw null;
        }
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.e0;
        if (interfaceC0543Ff0 == null) {
            EX2.f("updateLayerParameters requires a non-null layerBlock");
            throw null;
        }
        TK1 tk1 = t0;
        tk1.h(1.0f);
        tk1.i(1.0f);
        tk1.b(1.0f);
        tk1.q(0.0f);
        tk1.t(0.0f);
        tk1.k(0.0f);
        long j = AbstractC1494Oj0.a;
        tk1.c(j);
        tk1.m(j);
        if (tk1.W != 0.0f) {
            tk1.N |= MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
            tk1.W = 0.0f;
        }
        if (tk1.X != 0.0f) {
            tk1.N |= 512;
            tk1.X = 0.0f;
        }
        tk1.g(0.0f);
        if (tk1.Z != 8.0f) {
            tk1.N |= 2048;
            tk1.Z = 8.0f;
        }
        tk1.p(C0269Co2.b);
        tk1.l(PO2.a);
        tk1.e(false);
        if (!TX2.b(null, null)) {
            tk1.N |= 131072;
        }
        tk1.f(0);
        tk1.e0 = 9205357640488583168L;
        tk1.h0 = null;
        tk1.N = 0;
        UD0 ud0 = this.Y;
        tk1.f0 = ud0.e0;
        tk1.g0 = ud0.f0;
        tk1.e0 = OX2.c(this.P);
        ((C4105fa) XD0.a(ud0)).getSnapshotObserver().a(this, C0644Ge1.d0, new C4475h3(14, interfaceC0543Ff0));
        DD0 dd0 = this.n0;
        if (dd0 == null) {
            dd0 = new DD0();
            this.n0 = dd0;
        }
        dd0.a = tk1.O;
        dd0.b = tk1.P;
        dd0.c = tk1.R;
        dd0.d = tk1.S;
        dd0.e = tk1.W;
        dd0.f = tk1.X;
        dd0.g = tk1.Y;
        dd0.h = tk1.Z;
        dd0.i = tk1.a0;
        interfaceC1619Po1.a(tk1);
        this.d0 = tk1.c0;
        this.h0 = tk1.Q;
        if (!z || (interfaceC1723Qo1 = ud0.V) == null) {
            return;
        }
        ((C4105fa) interfaceC1723Qo1).u(ud0);
    }
}
