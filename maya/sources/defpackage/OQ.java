package defpackage;

/* loaded from: classes.dex */
public final class OQ implements InterfaceC0320Db1 {
    public final InterfaceC0543Ff0 b;
    public OD2 c;

    public OQ(InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.b = interfaceC0543Ff0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OQ) && ((OQ) obj).b == this.b;
    }

    @Override // defpackage.InterfaceC0320Db1
    public final void f(InterfaceC0736Hb1 interfaceC0736Hb1) {
        OD2 od2 = (OD2) interfaceC0736Hb1.f(AbstractC6523pE2.a);
        if (TX2.b(od2, this.c)) {
            return;
        }
        this.c = od2;
        this.b.l(od2);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }
}
