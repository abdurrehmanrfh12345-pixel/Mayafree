package defpackage;

/* renamed from: oA1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6256oA1 implements InterfaceC6756qA1 {
    public final InterfaceC8645xj1 a;

    public C6256oA1(InterfaceC8645xj1 interfaceC8645xj1) {
        this.a = interfaceC8645xj1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6256oA1) && TX2.b(this.a, ((C6256oA1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Failed(fault=" + this.a + ")";
    }
}
