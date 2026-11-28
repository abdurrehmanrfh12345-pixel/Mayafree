package defpackage;

/* renamed from: gP, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4312gP implements InterfaceC6687pt2 {
    public final InterfaceC0543Ff0 a = C2908ao.V;

    @Override // defpackage.InterfaceC6687pt2
    public final Object a(InterfaceC3431ct1 interfaceC3431ct1) {
        return this.a.l(interfaceC3431ct1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4312gP) && TX2.b(this.a, ((C4312gP) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ComputedValueHolder(compute=" + this.a + ')';
    }
}
