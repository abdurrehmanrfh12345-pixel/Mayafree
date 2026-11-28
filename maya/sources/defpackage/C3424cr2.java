package defpackage;

/* renamed from: cr2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3424cr2 extends AbstractC3925er2 {
    public final C2356Wq2 a;
    public final int b;
    public final long c;

    public C3424cr2(C2356Wq2 c2356Wq2, int i, long j) {
        this.a = c2356Wq2;
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3424cr2)) {
            return false;
        }
        C3424cr2 c3424cr2 = (C3424cr2) obj;
        return TX2.b(this.a, c3424cr2.a) && this.b == c3424cr2.b && this.c == c3424cr2.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC3637di0.i(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Unlocked(grant=");
        sb.append(this.a);
        sb.append(", source=");
        int i = this.b;
        sb.append(i != 1 ? i != 2 ? "null" : "GRACE" : "SERVER");
        sb.append(", graceAgeMs=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }
}
