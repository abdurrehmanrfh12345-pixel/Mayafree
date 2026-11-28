package defpackage;

/* renamed from: Fj1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0560Fj1 implements InterfaceC0872Ij1 {
    public final InterfaceC8645xj1 a;

    public C0560Fj1(InterfaceC8645xj1 interfaceC8645xj1) {
        this.a = interfaceC8645xj1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0560Fj1) && TX2.b(this.a, ((C0560Fj1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Could(not=" + this.a + ")";
    }
}
