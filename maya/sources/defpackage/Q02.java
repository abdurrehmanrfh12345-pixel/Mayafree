package defpackage;

/* loaded from: classes.dex */
public final class Q02 {
    public final InterfaceC0543Ff0 a;
    public final InterfaceC6113nb0 b;

    public Q02(InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC6113nb0 interfaceC6113nb0) {
        this.a = interfaceC0543Ff0;
        this.b = interfaceC6113nb0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q02)) {
            return false;
        }
        Q02 q02 = (Q02) obj;
        return TX2.b(this.a, q02.a) && TX2.b(this.b, q02.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Slide(slideOffset=" + this.a + ", animationSpec=" + this.b + ')';
    }
}
