package defpackage;

/* renamed from: ca1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3355ca1 {
    public final int a;
    public final long b;
    public final long c;

    public C3355ca1(int i, long j, long j2) {
        this.a = i;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3355ca1)) {
            return false;
        }
        C3355ca1 c3355ca1 = (C3355ca1) obj;
        return this.a == c3355ca1.a && this.b == c3355ca1.b && this.c == c3355ca1.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + YK1.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchLimits(maxDepth=");
        sb.append(this.a);
        sb.append(", timeMs=");
        sb.append(this.b);
        sb.append(", nodes=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }
}
