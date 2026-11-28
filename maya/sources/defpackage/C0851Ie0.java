package defpackage;

/* renamed from: Ie0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0851Ie0 {
    public final boolean a;
    public final boolean b;

    public C0851Ie0(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0851Ie0)) {
            return false;
        }
        C0851Ie0 c0851Ie0 = (C0851Ie0) obj;
        return this.a == c0851Ie0.a && this.b == c0851Ie0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Net(online=" + this.a + ", metered=" + this.b + ")";
    }
}
