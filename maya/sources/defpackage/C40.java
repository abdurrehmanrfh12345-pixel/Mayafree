package defpackage;

/* loaded from: classes.dex */
public final class C40 implements D40 {
    public final InterfaceC8645xj1 a;

    public C40(InterfaceC8645xj1 interfaceC8645xj1) {
        this.a = interfaceC8645xj1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C40) && TX2.b(this.a, ((C40) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Fault(fault=" + this.a + ")";
    }
}
