package defpackage;

/* renamed from: iC, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4762iC {
    public final P8 a;
    public final InterfaceC0543Ff0 b;
    public final InterfaceC6113nb0 c;
    public final boolean d;

    public C4762iC(P8 p8, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC6113nb0 interfaceC6113nb0, boolean z) {
        this.a = p8;
        this.b = interfaceC0543Ff0;
        this.c = interfaceC6113nb0;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4762iC)) {
            return false;
        }
        C4762iC c4762iC = (C4762iC) obj;
        return TX2.b(this.a, c4762iC.a) && TX2.b(this.b, c4762iC.b) && TX2.b(this.c, c4762iC.c) && this.d == c4762iC.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ChangeSize(alignment=" + this.a + ", size=" + this.b + ", animationSpec=" + this.c + ", clip=" + this.d + ')';
    }
}
