package defpackage;

/* renamed from: Sx2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1968Sx2 {
    public final long a;
    public final long b;
    public final boolean c;

    public C1968Sx2(long j, long j2, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1968Sx2)) {
            return false;
        }
        C1968Sx2 c1968Sx2 = (C1968Sx2) obj;
        return this.a == c1968Sx2.a && this.b == c1968Sx2.b && this.c == c1968Sx2.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + YK1.b(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Sent(turn=");
        sb.append(this.a);
        sb.append(", at=");
        sb.append(this.b);
        sb.append(", went=");
        return YK1.c(sb, this.c, ")");
    }
}
