package defpackage;

/* loaded from: classes.dex */
public final class HT {
    public final boolean a;
    public final long b;
    public final long c;

    public HT(long j, long j2, boolean z) {
        this.a = z;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HT)) {
            return false;
        }
        HT ht = (HT) obj;
        return this.a == ht.a && this.b == ht.b && this.c == ht.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + YK1.b(this.b, Boolean.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Verdict(looping=");
        sb.append(this.a);
        sb.append(", spanMs=");
        sb.append(this.b);
        sb.append(", ageMs=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }
}
