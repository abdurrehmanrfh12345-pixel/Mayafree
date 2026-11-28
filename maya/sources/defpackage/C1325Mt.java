package defpackage;

/* renamed from: Mt, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1325Mt {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public C1325Mt(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final C1325Mt a(long j, long j2, long j3, long j4) {
        return new C1325Mt(j != 16 ? j : this.a, j2 != 16 ? j2 : this.b, j3 != 16 ? j3 : this.c, j4 != 16 ? j4 : this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1325Mt)) {
            return false;
        }
        C1325Mt c1325Mt = (C1325Mt) obj;
        return ZK.c(this.a, c1325Mt.a) && ZK.c(this.b, c1325Mt.b) && ZK.c(this.c, c1325Mt.c) && ZK.c(this.d, c1325Mt.d);
    }

    public final int hashCode() {
        int i = ZK.i;
        return Long.hashCode(this.d) + YK1.b(this.c, YK1.b(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }
}
