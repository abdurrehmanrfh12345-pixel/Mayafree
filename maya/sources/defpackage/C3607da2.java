package defpackage;

/* renamed from: da2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3607da2 implements InterfaceC6687pt2 {
    public final Object a;

    public C3607da2(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.InterfaceC6687pt2
    public final Object a(InterfaceC3431ct1 interfaceC3431ct1) {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3607da2) && TX2.b(this.a, ((C3607da2) obj).a);
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "StaticValueHolder(value=" + this.a + ')';
    }
}
