package defpackage;

/* loaded from: classes.dex */
public final class IX1 {
    public final HX1 a;
    public final boolean b;
    public final long c;
    public final long d;

    public IX1(HX1 hx1, boolean z, long j, long j2) {
        this.a = hx1;
        this.b = z;
        this.c = j;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IX1)) {
            return false;
        }
        IX1 ix1 = (IX1) obj;
        return this.a == ix1.a && this.b == ix1.b && this.c == ix1.c && this.d == ix1.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + YK1.b(this.c, AbstractC2628Zg2.h(this.a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Staged(setting=");
        sb.append(this.a);
        sb.append(", on=");
        sb.append(this.b);
        sb.append(", turn=");
        sb.append(this.c);
        sb.append(", at=");
        return AbstractC5894mj.h(this.d, ")", sb);
    }
}
