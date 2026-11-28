package defpackage;

/* renamed from: yH0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8782yH0 {
    public final boolean a;
    public final boolean b;

    public C8782yH0(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8782yH0)) {
            return false;
        }
        C8782yH0 c8782yH0 = (C8782yH0) obj;
        return this.a == c8782yH0.a && this.b == c8782yH0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Allowed(rating=" + this.a + ", mode=" + this.b + ")";
    }
}
