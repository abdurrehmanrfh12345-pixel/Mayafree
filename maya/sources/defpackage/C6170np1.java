package defpackage;

/* renamed from: np1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6170np1 {
    public final long a;
    public final int b;

    public C6170np1(int i, long j) {
        this.a = j;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6170np1)) {
            return false;
        }
        C6170np1 c6170np1 = (C6170np1) obj;
        return this.a == c6170np1.a && this.b == c6170np1.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rest(restMs=");
        sb.append(this.a);
        sb.append(", rests=");
        return AbstractC5894mj.m(sb, this.b, ")");
    }
}
