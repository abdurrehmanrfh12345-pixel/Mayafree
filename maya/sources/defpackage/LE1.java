package defpackage;

/* loaded from: classes.dex */
public final class LE1 extends V42 {
    public final InterfaceC0543Ff0 e;
    public int f;

    public LE1(int i, Z42 z42, InterfaceC0543Ff0 interfaceC0543Ff0) {
        super(i, z42);
        this.e = interfaceC0543Ff0;
        this.f = 1;
    }

    @Override // defpackage.V42
    public final void c() {
        if (this.c) {
            return;
        }
        l();
        this.c = true;
        synchronized (AbstractC2731a52.b) {
            int i = this.d;
            if (i >= 0) {
                AbstractC2731a52.u(i);
                this.d = -1;
            }
        }
    }

    @Override // defpackage.V42
    public final InterfaceC0543Ff0 f() {
        return this.e;
    }

    @Override // defpackage.V42
    public final boolean g() {
        return true;
    }

    @Override // defpackage.V42
    public final InterfaceC0543Ff0 i() {
        return null;
    }

    @Override // defpackage.V42
    public final void k() {
        this.f++;
    }

    @Override // defpackage.V42
    public final void l() {
        int i = this.f - 1;
        this.f = i;
        if (i == 0) {
            a();
        }
    }

    @Override // defpackage.V42
    public final void m() {
    }

    @Override // defpackage.V42
    public final void n(S92 s92) {
        C0556Fi1 c0556Fi1 = AbstractC2731a52.a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot".toString());
    }

    @Override // defpackage.V42
    public final V42 t(InterfaceC0543Ff0 interfaceC0543Ff0) {
        AbstractC2731a52.d(this);
        return new C1168Lf1(this.b, this.a, AbstractC2731a52.l(interfaceC0543Ff0, this.e, true), this);
    }
}
