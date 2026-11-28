package defpackage;

/* renamed from: an2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2907an2 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public C2907an2(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C2907an2)) {
            return false;
        }
        C2907an2 c2907an2 = (C2907an2) obj;
        return ZK.c(this.a, c2907an2.a) && ZK.c(this.b, c2907an2.b) && ZK.c(this.c, c2907an2.c) && ZK.c(this.d, c2907an2.d) && ZK.c(this.e, c2907an2.e);
    }

    public final int hashCode() {
        int i = ZK.i;
        return Long.hashCode(this.e) + YK1.b(this.d, YK1.b(this.c, YK1.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31);
    }
}
