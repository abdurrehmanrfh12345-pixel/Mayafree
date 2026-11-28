package defpackage;

/* loaded from: classes.dex */
public final class CL implements InterfaceC0216Cb1 {
    public final InterfaceC0216Cb1 b;
    public final InterfaceC0216Cb1 c;

    public CL(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0216Cb1 interfaceC0216Cb12) {
        this.b = interfaceC0216Cb1;
        this.c = interfaceC0216Cb12;
    }

    @Override // defpackage.InterfaceC0216Cb1
    public final Object a(Object obj, InterfaceC0959Jf0 interfaceC0959Jf0) {
        return this.c.a(this.b.a(obj, interfaceC0959Jf0), interfaceC0959Jf0);
    }

    @Override // defpackage.InterfaceC0216Cb1
    public final boolean d(InterfaceC0543Ff0 interfaceC0543Ff0) {
        return this.b.d(interfaceC0543Ff0) && this.c.d(interfaceC0543Ff0);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof CL) {
            CL cl = (CL) obj;
            if (TX2.b(this.b, cl.b) && TX2.b(this.c, cl.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.c.hashCode() * 31) + this.b.hashCode();
    }

    public final String toString() {
        return AT0.j(new StringBuilder("["), (String) a("", C0842Ic.a0), ']');
    }
}
