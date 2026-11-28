package defpackage;

/* renamed from: qC0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6763qC0 {
    public final Object a;
    public InterfaceC5223k20 b;
    public int c;

    public C6763qC0(Float f, InterfaceC5223k20 interfaceC5223k20) {
        this.a = f;
        this.b = interfaceC5223k20;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C6763qC0)) {
            return false;
        }
        C6763qC0 c6763qC0 = (C6763qC0) obj;
        return TX2.b(c6763qC0.a, this.a) && TX2.b(c6763qC0.b, this.b) && c6763qC0.c == this.c;
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.b.hashCode() + IB0.d(this.c, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }
}
