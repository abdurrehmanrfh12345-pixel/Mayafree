package defpackage;

/* renamed from: cu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3433cu extends AbstractC0112Bb1 implements InterfaceC4390gi1, InterfaceC6184nt, Z00 {
    public final C3934eu a0;
    public boolean b0;
    public InterfaceC0543Ff0 c0;

    public C3433cu(C3934eu c3934eu, InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.a0 = c3934eu;
        this.c0 = interfaceC0543Ff0;
        c3934eu.N = this;
    }

    @Override // defpackage.AbstractC0112Bb1
    public final void J0() {
    }

    @Override // defpackage.InterfaceC4390gi1
    public final void M() {
        Q0();
    }

    public final void Q0() {
        this.b0 = false;
        this.a0.O = null;
        AbstractC4044fK2.d(this);
    }

    @Override // defpackage.InterfaceC6184nt
    public final PW a() {
        return AbstractC4793iJ2.g(this).e0;
    }

    @Override // defpackage.InterfaceC6184nt
    public final long d() {
        return OX2.c(AbstractC4793iJ2.e(this, 128).P);
    }

    @Override // defpackage.Z00
    public final void e(WD0 wd0) {
        boolean z = this.b0;
        C3934eu c3934eu = this.a0;
        if (!z) {
            c3934eu.O = null;
            BO2.a(this, new D1(14, this, c3934eu));
            if (c3934eu.O == null) {
                EX2.f("DrawResult not defined, did you forget to call onDraw?");
                throw null;
            }
            this.b0 = true;
        }
        ((InterfaceC0543Ff0) c3934eu.O.O).l(wd0);
    }

    @Override // defpackage.InterfaceC6184nt
    public final HD0 getLayoutDirection() {
        return AbstractC4793iJ2.g(this).f0;
    }

    @Override // defpackage.Z00
    public final void t0() {
        Q0();
    }
}
