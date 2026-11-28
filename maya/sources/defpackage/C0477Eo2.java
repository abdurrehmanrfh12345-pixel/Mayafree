package defpackage;

/* renamed from: Eo2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0477Eo2 {
    public final C9119zd a;
    public final InterfaceC8641xi1 b;

    public C0477Eo2(C9119zd c9119zd, InterfaceC8641xi1 interfaceC8641xi1) {
        this.a = c9119zd;
        this.b = interfaceC8641xi1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0477Eo2)) {
            return false;
        }
        C0477Eo2 c0477Eo2 = (C0477Eo2) obj;
        return TX2.b(this.a, c0477Eo2.a) && TX2.b(this.b, c0477Eo2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TransformedText(text=" + ((Object) this.a) + ", offsetMapping=" + this.b + ')';
    }
}
