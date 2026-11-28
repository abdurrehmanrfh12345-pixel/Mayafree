package defpackage;

/* renamed from: Pj1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1599Pj1 implements InterfaceC2015Tj1 {
    public final InterfaceC8645xj1 a;

    public C1599Pj1(InterfaceC8645xj1 interfaceC8645xj1) {
        this.a = interfaceC8645xj1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1599Pj1) && TX2.b(this.a, ((C1599Pj1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Cannot(fault=" + this.a + ")";
    }
}
