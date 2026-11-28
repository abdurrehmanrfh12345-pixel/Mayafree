package defpackage;

/* renamed from: c20, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3218c20 implements InterfaceC6687pt2 {
    public final InterfaceC1367Nd1 a;

    public C3218c20(C3419cq1 c3419cq1) {
        this.a = c3419cq1;
    }

    @Override // defpackage.InterfaceC6687pt2
    public final Object a(InterfaceC3431ct1 interfaceC3431ct1) {
        return this.a.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3218c20) && TX2.b(this.a, ((C3218c20) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DynamicValueHolder(state=" + this.a + ')';
    }
}
