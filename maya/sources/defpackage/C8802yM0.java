package defpackage;

/* renamed from: yM0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8802yM0 implements GD0 {
    public final AbstractC8552xM0 N;

    public C8802yM0(AbstractC8552xM0 abstractC8552xM0) {
        this.N = abstractC8552xM0;
    }

    @Override // defpackage.GD0
    public final boolean I() {
        return this.N.Y.Z0().Z;
    }

    @Override // defpackage.GD0
    public final void K(float[] fArr) {
        this.N.Y.K(fArr);
    }

    @Override // defpackage.GD0
    public final void M(GD0 gd0, float[] fArr) {
        this.N.Y.M(gd0, fArr);
    }

    @Override // defpackage.GD0
    public final WF1 N(GD0 gd0, boolean z) {
        return this.N.Y.N(gd0, z);
    }

    @Override // defpackage.GD0
    public final long V() {
        AbstractC8552xM0 abstractC8552xM0 = this.N;
        return OX2.a(abstractC8552xM0.N, abstractC8552xM0.O);
    }

    @Override // defpackage.GD0
    public final long W(long j) {
        return this.N.Y.W(C7891ui1.i(j, a()));
    }

    public final long a() {
        AbstractC8552xM0 abstractC8552xM0 = this.N;
        AbstractC8552xM0 d = AbstractC2961b03.d(abstractC8552xM0);
        return C7891ui1.h(b(d.b0, 0L), abstractC8552xM0.Y.h1(d.Y, 0L));
    }

    public final long b(GD0 gd0, long j) {
        boolean z = gd0 instanceof C8802yM0;
        AbstractC8552xM0 abstractC8552xM0 = this.N;
        if (!z) {
            AbstractC8552xM0 d = AbstractC2961b03.d(abstractC8552xM0);
            long b = b(d.b0, j);
            AbstractC8883yg1 abstractC8883yg1 = d.Y;
            abstractC8883yg1.getClass();
            return C7891ui1.i(b, abstractC8883yg1.h1(gd0, 0L));
        }
        AbstractC8552xM0 abstractC8552xM02 = ((C8802yM0) gd0).N;
        abstractC8552xM02.Y.i1();
        AbstractC8552xM0 X0 = abstractC8552xM0.Y.V0(abstractC8552xM02.Y).X0();
        if (X0 != null) {
            long b2 = C8454wy0.b(C8454wy0.c(abstractC8552xM02.Q0(X0, false), MX2.c(j)), abstractC8552xM0.Q0(X0, false));
            return HO2.a((int) (b2 >> 32), (int) (b2 & 4294967295L));
        }
        AbstractC8552xM0 d2 = AbstractC2961b03.d(abstractC8552xM02);
        long c = C8454wy0.c(C8454wy0.c(abstractC8552xM02.Q0(d2, false), d2.Z), MX2.c(j));
        AbstractC8552xM0 d3 = AbstractC2961b03.d(abstractC8552xM0);
        long b3 = C8454wy0.b(c, C8454wy0.c(abstractC8552xM0.Q0(d3, false), d3.Z));
        return d3.Y.b0.h1(d2.Y.b0, HO2.a((int) (b3 >> 32), (int) (b3 & 4294967295L)));
    }

    @Override // defpackage.GD0
    public final long f(long j) {
        return C7891ui1.i(this.N.Y.f(j), a());
    }

    @Override // defpackage.GD0
    public final long g(long j) {
        return this.N.Y.g(C7891ui1.i(j, a()));
    }

    @Override // defpackage.GD0
    public final GD0 k() {
        AbstractC8552xM0 X0;
        if (!I()) {
            EX2.e("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        AbstractC8883yg1 abstractC8883yg1 = ((AbstractC8883yg1) this.N.Y.Y.j0.d).b0;
        if (abstractC8883yg1 == null || (X0 = abstractC8883yg1.X0()) == null) {
            return null;
        }
        return X0.b0;
    }

    @Override // defpackage.GD0
    public final long t(GD0 gd0, long j) {
        return b(gd0, j);
    }

    @Override // defpackage.GD0
    public final long v(long j) {
        return C7891ui1.i(this.N.Y.v(j), a());
    }
}
