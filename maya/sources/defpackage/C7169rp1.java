package defpackage;

/* renamed from: rp1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7169rp1 implements InterfaceC7669tp1 {
    public final C7956uy2 a;

    public C7169rp1(C7956uy2 c7956uy2) {
        this.a = c7956uy2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7169rp1) && TX2.b(this.a, ((C7169rp1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Own(shape=" + this.a + ")";
    }
}
