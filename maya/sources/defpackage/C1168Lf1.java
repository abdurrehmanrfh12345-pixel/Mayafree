package defpackage;

/* renamed from: Lf1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1168Lf1 extends V42 {
    public final InterfaceC0543Ff0 e;
    public final V42 f;

    public C1168Lf1(int i, Z42 z42, InterfaceC0543Ff0 interfaceC0543Ff0, V42 v42) {
        super(i, z42);
        this.e = interfaceC0543Ff0;
        this.f = v42;
        v42.k();
    }

    @Override // defpackage.V42
    public final void c() {
        if (this.c) {
            return;
        }
        int i = this.b;
        V42 v42 = this.f;
        if (i != v42.d()) {
            a();
        }
        v42.l();
        this.c = true;
        synchronized (AbstractC2731a52.b) {
            int i2 = this.d;
            if (i2 >= 0) {
                AbstractC2731a52.u(i2);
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
        AbstractC6067nP2.d();
        throw null;
    }

    @Override // defpackage.V42
    public final void l() {
        AbstractC6067nP2.d();
        throw null;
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
        return new C1168Lf1(this.b, this.a, AbstractC2731a52.l(interfaceC0543Ff0, this.e, true), this.f);
    }
}
