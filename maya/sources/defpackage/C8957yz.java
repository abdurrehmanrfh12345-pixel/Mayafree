package defpackage;

/* renamed from: yz, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8957yz {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public C8957yz(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C8957yz)) {
            return false;
        }
        C8957yz c8957yz = (C8957yz) obj;
        return ZK.c(this.a, c8957yz.a) && ZK.c(this.b, c8957yz.b) && ZK.c(this.c, c8957yz.c) && ZK.c(this.d, c8957yz.d);
    }

    public final int hashCode() {
        int i = ZK.i;
        return Long.hashCode(this.d) + YK1.b(this.c, YK1.b(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }
}
