package defpackage;

/* renamed from: Ct2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0289Ct2 extends AbstractC1519Op1 {
    public final C3419cq1 e;
    public final C3419cq1 f;
    public final C7436st2 g;
    public final C2663Zp1 h;
    public float i;
    public AbstractC3043bL j;
    public int k;

    public C0289Ct2(C3144bk0 c3144bk0) {
        C5716m02 c5716m02 = new C5716m02(0L);
        C7562tO2 c7562tO2 = C7562tO2.d0;
        this.e = AbstractC6217o03.g(c5716m02, c7562tO2);
        this.f = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
        C7436st2 c7436st2 = new C7436st2(c3144bk0);
        c7436st2.f = new C0185Bt2(this, 0);
        this.g = c7436st2;
        this.h = AbstractC5717m03.i(0);
        this.i = 1.0f;
        this.k = -1;
    }

    @Override // defpackage.AbstractC1519Op1
    public final void a(float f) {
        this.i = f;
    }

    @Override // defpackage.AbstractC1519Op1
    public final void b(AbstractC3043bL abstractC3043bL) {
        this.j = abstractC3043bL;
    }

    @Override // defpackage.AbstractC1519Op1
    public final long d() {
        return ((C5716m02) this.e.getValue()).a;
    }

    @Override // defpackage.AbstractC1519Op1
    public final void e(InterfaceC2712a10 interfaceC2712a10) {
        AbstractC3043bL abstractC3043bL = this.j;
        C7436st2 c7436st2 = this.g;
        if (abstractC3043bL == null) {
            abstractC3043bL = (AbstractC3043bL) c7436st2.g.getValue();
        }
        if (((Boolean) this.f.getValue()).booleanValue() && interfaceC2712a10.getLayoutDirection() == HD0.O) {
            long Y = interfaceC2712a10.Y();
            C4526hF2 F = interfaceC2712a10.F();
            long C = F.C();
            F.t().o();
            try {
                ((CP) F.O).C(-1.0f, 1.0f, Y);
                c7436st2.e(interfaceC2712a10, this.i, abstractC3043bL);
            } finally {
                AbstractC5894mj.r(F, C);
            }
        } else {
            c7436st2.e(interfaceC2712a10, this.i, abstractC3043bL);
        }
        this.k = this.h.h();
    }
}
