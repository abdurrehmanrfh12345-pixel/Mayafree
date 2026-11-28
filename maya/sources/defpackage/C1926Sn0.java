package defpackage;

/* renamed from: Sn0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1926Sn0 implements InterfaceC2030Tn0 {
    public final String a;

    public C1926Sn0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1926Sn0) && TX2.b(this.a, ((C1926Sn0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Ok(state="), this.a, ")");
    }
}
