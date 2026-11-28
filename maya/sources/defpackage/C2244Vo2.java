package defpackage;

/* renamed from: Vo2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2244Vo2 extends V42 {
    public final V42 e;
    public final boolean f;
    public final boolean g;
    public InterfaceC0543Ff0 h;
    public final long i;

    public C2244Vo2(V42 v42, InterfaceC0543Ff0 interfaceC0543Ff0, boolean z) {
        super(0, Z42.R);
        InterfaceC0543Ff0 f;
        this.e = v42;
        this.f = false;
        this.g = z;
        this.h = AbstractC2731a52.l(interfaceC0543Ff0, (v42 == null || (f = v42.f()) == null) ? ((C8144vj0) AbstractC2731a52.i.get()).e : f, false);
        this.i = AbstractC3571dR2.a();
    }

    @Override // defpackage.V42
    public final void c() {
        V42 v42;
        this.c = true;
        if (!this.g || (v42 = this.e) == null) {
            return;
        }
        v42.c();
    }

    @Override // defpackage.V42
    public final int d() {
        return u().d();
    }

    @Override // defpackage.V42
    public final Z42 e() {
        return u().e();
    }

    @Override // defpackage.V42
    public final InterfaceC0543Ff0 f() {
        return this.h;
    }

    @Override // defpackage.V42
    public final boolean g() {
        return u().g();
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
        u().m();
    }

    @Override // defpackage.V42
    public final void n(S92 s92) {
        u().n(s92);
    }

    @Override // defpackage.V42
    public final V42 t(InterfaceC0543Ff0 interfaceC0543Ff0) {
        InterfaceC0543Ff0 l = AbstractC2731a52.l(interfaceC0543Ff0, this.h, true);
        return !this.f ? AbstractC2731a52.h(u().t(null), l, true) : u().t(l);
    }

    public final V42 u() {
        V42 v42 = this.e;
        return v42 == null ? (V42) AbstractC2731a52.i.get() : v42;
    }
}
