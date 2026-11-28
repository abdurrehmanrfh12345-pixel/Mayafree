package defpackage;

/* renamed from: Xj0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2430Xj0 {
    public final long a;

    public final boolean equals(Object obj) {
        if (obj instanceof C2430Xj0) {
            return this.a == ((C2430Xj0) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return "GridItemSpan(packedValue=" + this.a + ')';
    }
}
