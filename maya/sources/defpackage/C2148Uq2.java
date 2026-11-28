package defpackage;

/* renamed from: Uq2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2148Uq2 {
    public final long a;
    public final long b;
    public final long c;
    public final int d;

    public C2148Uq2(int i, long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2148Uq2)) {
            return false;
        }
        C2148Uq2 c2148Uq2 = (C2148Uq2) obj;
        return this.a == c2148Uq2.a && this.b == c2148Uq2.b && this.c == c2148Uq2.c && this.d == c2148Uq2.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + YK1.b(this.c, YK1.b(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Clock(ageMs=");
        sb.append(this.a);
        sb.append(", seenWallMs=");
        sb.append(this.b);
        sb.append(", seenElapsedMs=");
        sb.append(this.c);
        sb.append(", bootCount=");
        return AbstractC5894mj.m(sb, this.d, ")");
    }
}
