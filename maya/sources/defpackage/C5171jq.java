package defpackage;

/* renamed from: jq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5171jq {
    public final int a;
    public final int b;
    public final long c;

    public C5171jq(long j, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5171jq)) {
            return false;
        }
        C5171jq c5171jq = (C5171jq) obj;
        return this.a == c5171jq.a && this.b == c5171jq.b && ZK.c(this.c, c5171jq.c);
    }

    public final int hashCode() {
        int d = IB0.d(this.b, Integer.hashCode(this.a) * 31, 31);
        int i = ZK.i;
        return Long.hashCode(this.c) + d;
    }

    public final String toString() {
        return "BoardArrow(from=" + this.a + ", to=" + this.b + ", color=" + ZK.i(this.c) + ")";
    }
}
