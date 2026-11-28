package defpackage;

/* renamed from: eK0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3791eK0 {
    public final long a;
    public final boolean b;

    public C3791eK0(long j, boolean z) {
        this.a = j;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3791eK0)) {
            return false;
        }
        C3791eK0 c3791eK0 = (C3791eK0) obj;
        return this.a == c3791eK0.a && this.b == c3791eK0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Request(atMs=" + this.a + ", forced=" + this.b + ")";
    }
}
