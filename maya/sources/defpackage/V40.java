package defpackage;

/* loaded from: classes.dex */
public final class V40 extends AbstractC0112Bb1 implements OD0 {
    public C1620Po2 a0;
    public C1101Ko2 b0;
    public C1101Ko2 c0;
    public C1101Ko2 d0;
    public W40 e0;
    public C6489p60 f0;
    public InterfaceC0439Ef0 g0;
    public P40 h0;
    public long i0 = AbstractC5620ld.a;
    public P8 j0;
    public final U40 k0;
    public final U40 l0;

    public V40(C1620Po2 c1620Po2, C1101Ko2 c1101Ko2, C1101Ko2 c1101Ko22, C1101Ko2 c1101Ko23, W40 w40, C6489p60 c6489p60, InterfaceC0439Ef0 interfaceC0439Ef0, P40 p40) {
        this.a0 = c1620Po2;
        this.b0 = c1101Ko2;
        this.c0 = c1101Ko22;
        this.d0 = c1101Ko23;
        this.e0 = w40;
        this.f0 = c6489p60;
        this.g0 = interfaceC0439Ef0;
        this.h0 = p40;
        I03.b(0, 0, 15);
        this.k0 = new U40(this, 0);
        this.l0 = new U40(this, 1);
    }

    @Override // defpackage.AbstractC0112Bb1
    public final void I0() {
        this.i0 = AbstractC5620ld.a;
    }

    public final P8 Q0() {
        P8 p8;
        if (this.a0.f().b(O40.N, O40.O)) {
            C4762iC c4762iC = this.e0.a.c;
            if (c4762iC == null || (p8 = c4762iC.a) == null) {
                C4762iC c4762iC2 = this.f0.a.c;
                if (c4762iC2 != null) {
                    return c4762iC2.a;
                }
                return null;
            }
        } else {
            C4762iC c4762iC3 = this.f0.a.c;
            if (c4762iC3 == null || (p8 = c4762iC3.a) == null) {
                C4762iC c4762iC4 = this.e0.a.c;
                if (c4762iC4 != null) {
                    return c4762iC4.a;
                }
                return null;
            }
        }
        return p8;
    }

    @Override // defpackage.OD0
    public final int b(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return f61.d0(i);
    }

    @Override // defpackage.OD0
    public final int c(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return f61.X(i);
    }

    @Override // defpackage.OD0
    public final int g(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return f61.i0(i);
    }

    @Override // defpackage.OD0
    public final J61 h(K61 k61, F61 f61, long j) {
        C0269Co2 c0269Co2;
        if (this.a0.c() == this.a0.d.getValue()) {
            this.j0 = null;
        } else if (this.j0 == null) {
            P8 Q0 = Q0();
            if (Q0 == null) {
                Q0 = C7363sb1.O;
            }
            this.j0 = Q0;
        }
        boolean u = k61.u();
        I30 i30 = I30.N;
        if (u) {
            AbstractC8693xv1 b = f61.b(j);
            long a = OX2.a(b.N, b.O);
            this.i0 = a;
            return k61.o((int) (a >> 32), (int) (4294967295L & a), i30, new C2189Vb(b, 3));
        }
        if (!((Boolean) this.g0.a()).booleanValue()) {
            AbstractC8693xv1 b2 = f61.b(j);
            return k61.o(b2.N, b2.O, i30, new C2189Vb(b2, 4));
        }
        P40 p40 = this.h0;
        C1101Ko2 c1101Ko2 = p40.a;
        W40 w40 = p40.d;
        C6489p60 c6489p60 = p40.e;
        C0997Jo2 a2 = c1101Ko2 != null ? c1101Ko2.a(new Q40(w40, c6489p60, 0), new Q40(w40, c6489p60, 1)) : null;
        C1101Ko2 c1101Ko22 = p40.b;
        C0997Jo2 a3 = c1101Ko22 != null ? c1101Ko22.a(new Q40(w40, c6489p60, 2), new Q40(w40, c6489p60, 3)) : null;
        if (p40.c.c() == O40.N) {
            EN1 en1 = w40.a.d;
            if (en1 != null) {
                c0269Co2 = new C0269Co2(en1.b);
            } else {
                EN1 en12 = c6489p60.a.d;
                if (en12 != null) {
                    c0269Co2 = new C0269Co2(en12.b);
                }
                c0269Co2 = null;
            }
        } else {
            EN1 en13 = c6489p60.a.d;
            if (en13 != null) {
                c0269Co2 = new C0269Co2(en13.b);
            } else {
                EN1 en14 = w40.a.d;
                if (en14 != null) {
                    c0269Co2 = new C0269Co2(en14.b);
                }
                c0269Co2 = null;
            }
        }
        C1101Ko2 c1101Ko23 = p40.f;
        A1 a1 = new A1(a2, a3, c1101Ko23 != null ? c1101Ko23.a(C4718i10.V, new A1(c0269Co2, w40, c6489p60, 21)) : null, 20);
        AbstractC8693xv1 b3 = f61.b(j);
        long a4 = OX2.a(b3.N, b3.O);
        long j2 = C0411Dy0.a(this.i0, AbstractC5620ld.a) ^ true ? this.i0 : a4;
        C1101Ko2 c1101Ko24 = this.b0;
        C0997Jo2 a5 = c1101Ko24 != null ? c1101Ko24.a(this.k0, new T40(this, j2, 0)) : null;
        if (a5 != null) {
            a4 = ((C0411Dy0) a5.getValue()).a;
        }
        long f = I03.f(j, a4);
        C1101Ko2 c1101Ko25 = this.c0;
        long j3 = c1101Ko25 != null ? ((C8454wy0) c1101Ko25.a(C4718i10.a0, new T40(this, j2, 1)).getValue()).a : 0L;
        C1101Ko2 c1101Ko26 = this.d0;
        long j4 = c1101Ko26 != null ? ((C8454wy0) c1101Ko26.a(this.l0, new T40(this, j2, 2)).getValue()).a : 0L;
        P8 p8 = this.j0;
        return k61.o((int) (f >> 32), (int) (4294967295L & f), i30, new C0378Dq(b3, C8454wy0.c(p8 != null ? p8.a(j2, f, HD0.N) : 0L, j4), j3, a1, 1));
    }

    @Override // defpackage.OD0
    public final int i(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return f61.e(i);
    }
}
