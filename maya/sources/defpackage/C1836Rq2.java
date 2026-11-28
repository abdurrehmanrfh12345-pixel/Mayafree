package defpackage;

/* renamed from: Rq2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1836Rq2 {
    public final long a;
    public final long b;
    public final long c;

    public C1836Rq2(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1836Rq2)) {
            return false;
        }
        C1836Rq2 c1836Rq2 = (C1836Rq2) obj;
        return this.a == c1836Rq2.a && this.b == c1836Rq2.b && this.c == c1836Rq2.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + YK1.b(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ask(taskId=");
        sb.append(this.a);
        sb.append(", turnMark=");
        sb.append(this.b);
        sb.append(", at=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }
}
