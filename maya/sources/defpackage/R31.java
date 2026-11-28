package defpackage;

/* loaded from: classes.dex */
public final class R31 {
    public final long a;
    public final String b;
    public final boolean c;
    public final long d;

    public R31(long j, String str, boolean z, long j2) {
        this.a = j;
        this.b = str;
        this.c = z;
        this.d = j2;
    }

    public static R31 a(R31 r31, long j, String str, boolean z, int i) {
        if ((i & 1) != 0) {
            j = r31.a;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = r31.b;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            z = r31.c;
        }
        long j3 = r31.d;
        r31.getClass();
        return new R31(j2, str2, z, j3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof R31)) {
            return false;
        }
        R31 r31 = (R31) obj;
        return this.a == r31.a && TX2.b(this.b, r31.b) && this.c == r31.c && this.d == r31.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC2628Zg2.h(AbstractC2628Zg2.i(Long.hashCode(this.a) * 31, this.b, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MayaRule(id=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", enabled=");
        sb.append(this.c);
        sb.append(", createdAt=");
        return AbstractC5894mj.h(this.d, ")", sb);
    }
}
