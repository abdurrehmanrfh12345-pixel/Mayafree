package defpackage;

/* renamed from: dz, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3703dz {
    public PW a;
    public HD0 b;
    public InterfaceC2489Xy c;
    public long d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3703dz)) {
            return false;
        }
        C3703dz c3703dz = (C3703dz) obj;
        return TX2.b(this.a, c3703dz.a) && this.b == c3703dz.b && TX2.b(this.c, c3703dz.c) && C5716m02.a(this.d, c3703dz.d);
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "DrawParams(density=" + this.a + ", layoutDirection=" + this.b + ", canvas=" + this.c + ", size=" + ((Object) C5716m02.f(this.d)) + ')';
    }
}
