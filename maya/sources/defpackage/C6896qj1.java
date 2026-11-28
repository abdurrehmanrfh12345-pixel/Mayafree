package defpackage;

/* renamed from: qj1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6896qj1 implements InterfaceC8645xj1 {
    public final EnumC5169jp1 a;

    public C6896qj1(EnumC5169jp1 enumC5169jp1) {
        this.a = enumC5169jp1;
    }

    @Override // defpackage.InterfaceC8645xj1
    public final C1548Ow2 a() {
        return PO2.g(this);
    }

    @Override // defpackage.InterfaceC8645xj1
    public final String b() {
        return PO2.f(this);
    }

    @Override // defpackage.InterfaceC8645xj1
    public final String c() {
        return PO2.e(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6896qj1) && this.a == ((C6896qj1) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "KeyUnavailable(state=" + this.a + ")";
    }
}
