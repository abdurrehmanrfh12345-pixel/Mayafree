package defpackage;

import java.util.LinkedHashMap;

/* renamed from: xM0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8552xM0 extends AbstractC8052vM0 implements F61 {
    public final AbstractC8883yg1 Y;
    public LinkedHashMap a0;
    public J61 c0;
    public long Z = 0;
    public final C8802yM0 b0 = new C8802yM0(this);
    public final LinkedHashMap d0 = new LinkedHashMap();

    public AbstractC8552xM0(AbstractC8883yg1 abstractC8883yg1) {
        this.Y = abstractC8883yg1;
    }

    public static final void N0(AbstractC8552xM0 abstractC8552xM0, J61 j61) {
        C0589Fq2 c0589Fq2;
        LinkedHashMap linkedHashMap;
        if (j61 != null) {
            abstractC8552xM0.getClass();
            abstractC8552xM0.q0(OX2.a(j61.b(), j61.a()));
            c0589Fq2 = C0589Fq2.a;
        } else {
            c0589Fq2 = null;
        }
        if (c0589Fq2 == null) {
            abstractC8552xM0.q0(0L);
        }
        if (!TX2.b(abstractC8552xM0.c0, j61) && j61 != null && ((((linkedHashMap = abstractC8552xM0.a0) != null && !linkedHashMap.isEmpty()) || (!j61.c().isEmpty())) && !TX2.b(j61.c(), abstractC8552xM0.a0))) {
            abstractC8552xM0.Y.Y.k0.s.e0.g();
            LinkedHashMap linkedHashMap2 = abstractC8552xM0.a0;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                abstractC8552xM0.a0 = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(j61.c());
        }
        abstractC8552xM0.c0 = j61;
    }

    @Override // defpackage.AbstractC8052vM0
    public final AbstractC8052vM0 E0() {
        AbstractC8883yg1 abstractC8883yg1 = this.Y.a0;
        if (abstractC8883yg1 != null) {
            return abstractC8883yg1.X0();
        }
        return null;
    }

    @Override // defpackage.AbstractC8052vM0
    public final GD0 F0() {
        return this.b0;
    }

    @Override // defpackage.AbstractC8052vM0
    public final boolean G0() {
        return this.c0 != null;
    }

    @Override // defpackage.AbstractC8052vM0
    public final UD0 H0() {
        return this.Y.Y;
    }

    @Override // defpackage.AbstractC8052vM0
    public final J61 I0() {
        J61 j61 = this.c0;
        if (j61 != null) {
            return j61;
        }
        throw new IllegalStateException("LookaheadDelegate has not been measured yet when measureResult is requested.".toString());
    }

    @Override // defpackage.AbstractC8052vM0
    public final AbstractC8052vM0 J0() {
        AbstractC8883yg1 abstractC8883yg1 = this.Y.b0;
        if (abstractC8883yg1 != null) {
            return abstractC8883yg1.X0();
        }
        return null;
    }

    @Override // defpackage.AbstractC8052vM0
    public final long K0() {
        return this.Z;
    }

    @Override // defpackage.AbstractC8052vM0
    public final void M0() {
        p0(this.Z, 0.0f, null);
    }

    public void O0() {
        I0().d();
    }

    public final void P0(long j) {
        if (!C8454wy0.a(this.Z, j)) {
            this.Z = j;
            AbstractC8883yg1 abstractC8883yg1 = this.Y;
            ZD0 zd0 = abstractC8883yg1.Y.k0.s;
            if (zd0 != null) {
                zd0.E0();
            }
            AbstractC8052vM0.L0(abstractC8883yg1);
        }
        if (this.U) {
            return;
        }
        x0(new C9193zv1(I0(), this));
    }

    public final long Q0(AbstractC8552xM0 abstractC8552xM0, boolean z) {
        long j = 0;
        for (AbstractC8552xM0 abstractC8552xM02 = this; !abstractC8552xM02.equals(abstractC8552xM0); abstractC8552xM02 = abstractC8552xM02.Y.b0.X0()) {
            if (!abstractC8552xM02.S || !z) {
                j = C8454wy0.c(j, abstractC8552xM02.Z);
            }
        }
        return j;
    }

    @Override // defpackage.PW
    public final float a() {
        return this.Y.a();
    }

    @Override // defpackage.InterfaceC5459kz0
    public final HD0 getLayoutDirection() {
        return this.Y.Y.f0;
    }

    @Override // defpackage.AbstractC8693xv1, defpackage.F61
    public final Object i() {
        return this.Y.i();
    }

    @Override // defpackage.PW
    public final float n() {
        return this.Y.n();
    }

    @Override // defpackage.AbstractC8693xv1
    public final void p0(long j, float f, InterfaceC0543Ff0 interfaceC0543Ff0) {
        P0(j);
        if (this.T) {
            return;
        }
        O0();
    }

    @Override // defpackage.AbstractC8052vM0, defpackage.InterfaceC5459kz0
    public final boolean u() {
        return true;
    }
}
