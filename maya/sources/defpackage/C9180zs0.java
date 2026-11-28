package defpackage;

/* renamed from: zs0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9180zs0 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public C9180zs0(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C9180zs0)) {
            return false;
        }
        C9180zs0 c9180zs0 = (C9180zs0) obj;
        return ZK.c(this.a, c9180zs0.a) && ZK.c(this.b, c9180zs0.b) && ZK.c(this.c, c9180zs0.c) && ZK.c(this.d, c9180zs0.d);
    }

    public final int hashCode() {
        int i = ZK.i;
        return Long.hashCode(this.d) + YK1.b(this.c, YK1.b(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }
}
