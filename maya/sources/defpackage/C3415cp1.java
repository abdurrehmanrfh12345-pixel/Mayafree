package defpackage;

/* renamed from: cp1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3415cp1 implements InterfaceC3916ep1 {
    public final InterfaceC8645xj1 a;

    public C3415cp1(InterfaceC8645xj1 interfaceC8645xj1) {
        this.a = interfaceC8645xj1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3415cp1) && TX2.b(this.a, ((C3415cp1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Cannot(fault=" + this.a + ")";
    }
}
