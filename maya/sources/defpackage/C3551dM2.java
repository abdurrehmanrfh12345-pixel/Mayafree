package defpackage;

/* renamed from: dM2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3551dM2 {
    public final Object a;
    public final int b;

    public C3551dM2(Object obj, int i) {
        this.a = obj;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3551dM2)) {
            return false;
        }
        C3551dM2 c3551dM2 = (C3551dM2) obj;
        return this.a == c3551dM2.a && this.b == c3551dM2.b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.a) * 65535) + this.b;
    }
}
