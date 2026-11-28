package defpackage;

/* renamed from: Uo2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2140Uo2 extends C1263Md1 {
    public final C1263Md1 o;
    public final boolean p;
    public final boolean q;
    public InterfaceC0543Ff0 r;
    public InterfaceC0543Ff0 s;
    public final long t;

    public C2140Uo2(C1263Md1 c1263Md1, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02, boolean z, boolean z2) {
        super(0, Z42.R, AbstractC2731a52.l(interfaceC0543Ff0, (c1263Md1 == null || (r1 = c1263Md1.f()) == null) ? ((C8144vj0) AbstractC2731a52.i.get()).e : r1, z), AbstractC2731a52.b(interfaceC0543Ff02, (c1263Md1 == null || (r1 = c1263Md1.i()) == null) ? ((C8144vj0) AbstractC2731a52.i.get()).f : r1));
        InterfaceC0543Ff0 i;
        InterfaceC0543Ff0 f;
        this.o = c1263Md1;
        this.p = z;
        this.q = z2;
        this.r = this.e;
        this.s = this.f;
        this.t = AbstractC3571dR2.a();
    }

    @Override // defpackage.C1263Md1
    public final void A(C1056Kd1 c1056Kd1) {
        AbstractC6067nP2.d();
        throw null;
    }

    @Override // defpackage.C1263Md1
    public final C1263Md1 B(InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02) {
        InterfaceC0543Ff0 l = AbstractC2731a52.l(interfaceC0543Ff0, this.r, true);
        InterfaceC0543Ff0 b = AbstractC2731a52.b(interfaceC0543Ff02, this.s);
        return !this.p ? new C2140Uo2(C().B(null, b), l, b, false, true) : C().B(l, b);
    }

    public final C1263Md1 C() {
        C1263Md1 c1263Md1 = this.o;
        return c1263Md1 == null ? (C1263Md1) AbstractC2731a52.i.get() : c1263Md1;
    }

    @Override // defpackage.C1263Md1, defpackage.V42
    public final void c() {
        C1263Md1 c1263Md1;
        this.c = true;
        if (!this.q || (c1263Md1 = this.o) == null) {
            return;
        }
        c1263Md1.c();
    }

    @Override // defpackage.V42
    public final int d() {
        return C().d();
    }

    @Override // defpackage.V42
    public final Z42 e() {
        return C().e();
    }

    @Override // defpackage.C1263Md1, defpackage.V42
    public final InterfaceC0543Ff0 f() {
        return this.r;
    }

    @Override // defpackage.C1263Md1, defpackage.V42
    public final boolean g() {
        return C().g();
    }

    @Override // defpackage.C1263Md1, defpackage.V42
    public final int h() {
        return C().h();
    }

    @Override // defpackage.C1263Md1, defpackage.V42
    public final InterfaceC0543Ff0 i() {
        return this.s;
    }

    @Override // defpackage.C1263Md1, defpackage.V42
    public final void k() {
        AbstractC6067nP2.d();
        throw null;
    }

    @Override // defpackage.C1263Md1, defpackage.V42
    public final void l() {
        AbstractC6067nP2.d();
        throw null;
    }

    @Override // defpackage.C1263Md1, defpackage.V42
    public final void m() {
        C().m();
    }

    @Override // defpackage.C1263Md1, defpackage.V42
    public final void n(S92 s92) {
        C().n(s92);
    }

    @Override // defpackage.V42
    public final void q(int i) {
        AbstractC6067nP2.d();
        throw null;
    }

    @Override // defpackage.V42
    public final void r(Z42 z42) {
        AbstractC6067nP2.d();
        throw null;
    }

    @Override // defpackage.C1263Md1, defpackage.V42
    public final void s(int i) {
        C().s(i);
    }

    @Override // defpackage.C1263Md1, defpackage.V42
    public final V42 t(InterfaceC0543Ff0 interfaceC0543Ff0) {
        InterfaceC0543Ff0 l = AbstractC2731a52.l(interfaceC0543Ff0, this.r, true);
        return !this.p ? AbstractC2731a52.h(C().t(null), l, true) : C().t(l);
    }

    @Override // defpackage.C1263Md1
    public final AbstractC5216k03 v() {
        return C().v();
    }

    @Override // defpackage.C1263Md1
    public final C1056Kd1 w() {
        return C().w();
    }

    @Override // defpackage.C1263Md1
    /* renamed from: x */
    public final InterfaceC0543Ff0 f() {
        return this.r;
    }
}
