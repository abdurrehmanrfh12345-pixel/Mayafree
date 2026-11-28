package defpackage;

/* renamed from: yp1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8919yp1 implements InterfaceC0320Db1, InterfaceC0632Gb1 {
    public final C3419cq1 b = AbstractC6217o03.g(new C6863qb0(), C7562tO2.d0);
    public final InterfaceC8669xp1 c;

    public C8919yp1(InterfaceC8669xp1 interfaceC8669xp1) {
        this.c = interfaceC8669xp1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8919yp1) {
            return TX2.b(((C8919yp1) obj).c, this.c);
        }
        return false;
    }

    @Override // defpackage.InterfaceC0320Db1
    public final void f(InterfaceC0736Hb1 interfaceC0736Hb1) {
        this.b.setValue(new V2(new C0064Ap1(this.c), (OD2) interfaceC0736Hb1.f(AbstractC6523pE2.a)));
    }

    @Override // defpackage.InterfaceC0632Gb1
    public final QD1 getKey() {
        return AbstractC6523pE2.a;
    }

    @Override // defpackage.InterfaceC0632Gb1
    public final Object getValue() {
        return (OD2) this.b.getValue();
    }

    public final int hashCode() {
        return this.c.hashCode();
    }
}
