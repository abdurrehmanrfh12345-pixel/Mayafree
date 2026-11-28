package defpackage;

/* renamed from: Qj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1701Qj {
    public final long a;
    public final int b;
    public final int c;

    public C1701Qj(long j, int i, int i2) {
        this.a = j;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1701Qj)) {
            return false;
        }
        C1701Qj c1701Qj = (C1701Qj) obj;
        return this.a == c1701Qj.a && this.b == c1701Qj.b && this.c == c1701Qj.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + IB0.d(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Counters(lastReplyAt=");
        sb.append(this.a);
        sb.append(", repliesToThisChatToday=");
        sb.append(this.b);
        sb.append(", repliesTodayTotal=");
        return AbstractC5894mj.m(sb, this.c, ")");
    }
}
