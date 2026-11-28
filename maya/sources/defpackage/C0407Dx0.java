package defpackage;

/* renamed from: Dx0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0407Dx0 implements MD0, InterfaceC0320Db1, InterfaceC0632Gb1 {
    public final OD2 b;
    public final C3419cq1 c;
    public final C3419cq1 d;

    public C0407Dx0(OD2 od2) {
        this.b = od2;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        this.c = AbstractC6217o03.g(od2, c7562tO2);
        this.d = AbstractC6217o03.g(od2, c7562tO2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0407Dx0) {
            return TX2.b(((C0407Dx0) obj).b, this.b);
        }
        return false;
    }

    @Override // defpackage.InterfaceC0320Db1
    public final void f(InterfaceC0736Hb1 interfaceC0736Hb1) {
        OD2 od2 = (OD2) interfaceC0736Hb1.f(AbstractC6523pE2.a);
        OD2 od22 = this.b;
        this.c.setValue(new P50(od22, od2));
        this.d.setValue(new C0485Eq2(od2, od22));
    }

    @Override // defpackage.InterfaceC0632Gb1
    public final QD1 getKey() {
        return AbstractC6523pE2.a;
    }

    @Override // defpackage.InterfaceC0632Gb1
    public final Object getValue() {
        return (OD2) this.d.getValue();
    }

    @Override // defpackage.MD0
    public final J61 h(K61 k61, F61 f61, long j) {
        C3419cq1 c3419cq1 = this.c;
        int d = ((OD2) c3419cq1.getValue()).d(k61, k61.getLayoutDirection());
        int b = ((OD2) c3419cq1.getValue()).b(k61);
        int c = ((OD2) c3419cq1.getValue()).c(k61, k61.getLayoutDirection()) + d;
        int a = ((OD2) c3419cq1.getValue()).a(k61) + b;
        AbstractC8693xv1 b2 = f61.b(I03.m(j, -c, -a));
        return k61.o(I03.i(b2.N + c, j), I03.h(b2.O + a, j), I30.N, new C0303Cx0(b2, d, b, 0));
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
