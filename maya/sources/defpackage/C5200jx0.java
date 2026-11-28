package defpackage;

/* renamed from: jx0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5200jx0 extends AbstractC8552xM0 {
    @Override // defpackage.AbstractC8552xM0
    public final void O0() {
        this.Y.Y.k0.s.G0();
    }

    @Override // defpackage.F61
    public final int X(int i) {
        C7700tx0 r = this.Y.Y.r();
        I61 E = r.E();
        UD0 ud0 = (UD0) r.O;
        return E.i((AbstractC8883yg1) ud0.j0.d, ud0.l(), i);
    }

    @Override // defpackage.F61
    public final AbstractC8693xv1 b(long j) {
        s0(j);
        AbstractC8883yg1 abstractC8883yg1 = this.Y;
        C2199Vd1 v = abstractC8883yg1.Y.v();
        int i = v.P;
        if (i > 0) {
            Object[] objArr = v.N;
            int i2 = 0;
            do {
                ((UD0) objArr[i2]).k0.s.V = 3;
                i2++;
            } while (i2 < i);
        }
        UD0 ud0 = abstractC8883yg1.Y;
        AbstractC8552xM0.N0(this, ud0.c0.f(this, ud0.l(), j));
        return this;
    }

    @Override // defpackage.F61
    public final int d0(int i) {
        C7700tx0 r = this.Y.Y.r();
        I61 E = r.E();
        UD0 ud0 = (UD0) r.O;
        return E.b((AbstractC8883yg1) ud0.j0.d, ud0.l(), i);
    }

    @Override // defpackage.F61
    public final int e(int i) {
        C7700tx0 r = this.Y.Y.r();
        I61 E = r.E();
        UD0 ud0 = (UD0) r.O;
        return E.a((AbstractC8883yg1) ud0.j0.d, ud0.l(), i);
    }

    @Override // defpackage.F61
    public final int i0(int i) {
        C7700tx0 r = this.Y.Y.r();
        I61 E = r.E();
        UD0 ud0 = (UD0) r.O;
        return E.g((AbstractC8883yg1) ud0.j0.d, ud0.l(), i);
    }

    @Override // defpackage.AbstractC8052vM0
    public final int t0(C0683Go0 c0683Go0) {
        ZD0 zd0 = this.Y.Y.k0.s;
        boolean z = zd0.W;
        VD0 vd0 = zd0.e0;
        if (!z) {
            C3016bE0 c3016bE0 = zd0.l0;
            if (c3016bE0.c == 2) {
                vd0.f = true;
                if (vd0.b) {
                    c3016bE0.h = true;
                    c3016bE0.i = true;
                }
            } else {
                vd0.g = true;
            }
        }
        AbstractC8552xM0 abstractC8552xM0 = zd0.l().z0;
        if (abstractC8552xM0 != null) {
            abstractC8552xM0.U = true;
        }
        zd0.p();
        AbstractC8552xM0 abstractC8552xM02 = zd0.l().z0;
        if (abstractC8552xM02 != null) {
            abstractC8552xM02.U = false;
        }
        Integer num = (Integer) vd0.i.get(c0683Go0);
        int intValue = num != null ? num.intValue() : Integer.MIN_VALUE;
        this.d0.put(c0683Go0, Integer.valueOf(intValue));
        return intValue;
    }
}
