package defpackage;

/* renamed from: Pp1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1623Pp1 extends AbstractC0112Bb1 implements OD0, Z00 {
    public AbstractC1519Op1 a0;
    public boolean b0;
    public P8 c0;
    public KR d0;
    public float e0;
    public AbstractC3043bL f0;

    public static boolean R0(long j) {
        if (!C5716m02.a(j, 9205357640488583168L)) {
            float b = C5716m02.b(j);
            if (!Float.isInfinite(b) && !Float.isNaN(b)) {
                return true;
            }
        }
        return false;
    }

    public static boolean S0(long j) {
        if (!C5716m02.a(j, 9205357640488583168L)) {
            float d = C5716m02.d(j);
            if (!Float.isInfinite(d) && !Float.isNaN(d)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.AbstractC0112Bb1
    public final boolean F0() {
        return false;
    }

    public final boolean Q0() {
        return this.b0 && this.a0.d() != 9205357640488583168L;
    }

    public final long T0(long j) {
        boolean z = false;
        boolean z2 = JQ.e(j) && JQ.d(j);
        if (JQ.g(j) && JQ.f(j)) {
            z = true;
        }
        if ((!Q0() && z2) || z) {
            return JQ.b(j, JQ.i(j), 0, JQ.h(j), 0, 10);
        }
        long d = this.a0.d();
        long a = KZ2.a(I03.i(S0(d) ? Math.round(C5716m02.d(d)) : JQ.k(j), j), I03.h(R0(d) ? Math.round(C5716m02.b(d)) : JQ.j(j), j));
        if (Q0()) {
            long a2 = KZ2.a(!S0(this.a0.d()) ? C5716m02.d(a) : C5716m02.d(this.a0.d()), !R0(this.a0.d()) ? C5716m02.b(a) : C5716m02.b(this.a0.d()));
            a = (C5716m02.d(a) == 0.0f || C5716m02.b(a) == 0.0f) ? 0L : AbstractC5102jY2.e(a2, this.d0.g(a2, a));
        }
        return JQ.b(j, I03.i(Math.round(C5716m02.d(a)), j), 0, I03.h(Math.round(C5716m02.b(a)), j), 0, 10);
    }

    @Override // defpackage.OD0
    public final int b(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        if (!Q0()) {
            return f61.d0(i);
        }
        long T0 = T0(I03.b(0, i, 7));
        return Math.max(JQ.k(T0), f61.d0(i));
    }

    @Override // defpackage.OD0
    public final int c(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        if (!Q0()) {
            return f61.X(i);
        }
        long T0 = T0(I03.b(0, i, 7));
        return Math.max(JQ.k(T0), f61.X(i));
    }

    @Override // defpackage.Z00
    public final void e(WD0 wd0) {
        long j;
        float f;
        float f2;
        long d = this.a0.d();
        long a = KZ2.a(S0(d) ? C5716m02.d(d) : C5716m02.d(wd0.N.d()), R0(d) ? C5716m02.b(d) : C5716m02.b(wd0.N.d()));
        try {
            if (C5716m02.d(wd0.N.d()) != 0.0f) {
                C3954ez c3954ez = wd0.N;
                if (C5716m02.b(c3954ez.d()) != 0.0f) {
                    j = AbstractC5102jY2.e(a, this.d0.g(a, c3954ez.d()));
                    long j2 = j;
                    P8 p8 = this.c0;
                    long a2 = OX2.a(Math.round(C5716m02.d(j2)), Math.round(C5716m02.b(j2)));
                    C3954ez c3954ez2 = wd0.N;
                    long a3 = p8.a(a2, OX2.a(Math.round(C5716m02.d(c3954ez2.d())), Math.round(C5716m02.b(c3954ez2.d()))), wd0.getLayoutDirection());
                    f = (int) (a3 >> 32);
                    f2 = (int) (a3 & 4294967295L);
                    ((CP) wd0.N.O.O).F(f, f2);
                    this.a0.c(wd0, j2, this.e0, this.f0);
                    ((CP) wd0.N.O.O).F(-f, -f2);
                    wd0.b();
                    return;
                }
            }
            this.a0.c(wd0, j2, this.e0, this.f0);
            ((CP) wd0.N.O.O).F(-f, -f2);
            wd0.b();
            return;
        } catch (Throwable th) {
            ((CP) wd0.N.O.O).F(-f, -f2);
            throw th;
        }
        j = 0;
        long j22 = j;
        P8 p82 = this.c0;
        long a22 = OX2.a(Math.round(C5716m02.d(j22)), Math.round(C5716m02.b(j22)));
        C3954ez c3954ez22 = wd0.N;
        long a32 = p82.a(a22, OX2.a(Math.round(C5716m02.d(c3954ez22.d())), Math.round(C5716m02.b(c3954ez22.d()))), wd0.getLayoutDirection());
        f = (int) (a32 >> 32);
        f2 = (int) (a32 & 4294967295L);
        ((CP) wd0.N.O.O).F(f, f2);
    }

    @Override // defpackage.OD0
    public final int g(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        if (!Q0()) {
            return f61.i0(i);
        }
        long T0 = T0(I03.b(i, 0, 13));
        return Math.max(JQ.j(T0), f61.i0(i));
    }

    @Override // defpackage.OD0
    public final J61 h(K61 k61, F61 f61, long j) {
        AbstractC8693xv1 b = f61.b(T0(j));
        return k61.o(b.N, b.O, I30.N, new C2189Vb(b, 8));
    }

    @Override // defpackage.OD0
    public final int i(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        if (!Q0()) {
            return f61.e(i);
        }
        long T0 = T0(I03.b(i, 0, 13));
        return Math.max(JQ.j(T0), f61.e(i));
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.a0 + ", sizeToIntrinsics=" + this.b0 + ", alignment=" + this.c0 + ", alpha=" + this.e0 + ", colorFilter=" + this.f0 + ')';
    }
}
