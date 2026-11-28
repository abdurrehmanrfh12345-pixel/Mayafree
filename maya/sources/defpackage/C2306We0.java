package defpackage;

/* renamed from: We0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2306We0 {
    public final String a;
    public final boolean b;
    public final int c;
    public final double d;
    public final boolean e;

    public C2306We0(String str, boolean z, int i, double d, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = i;
        this.d = d;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2306We0)) {
            return false;
        }
        C2306We0 c2306We0 = (C2306We0) obj;
        return TX2.b(this.a, c2306We0.a) && this.b == c2306We0.b && this.c == c2306We0.c && Double.compare(this.d, c2306We0.d) == 0 && this.e == c2306We0.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + AbstractC2628Zg2.g(this.d, IB0.d(this.c, AbstractC2628Zg2.h(this.a.hashCode() * 31, 31, this.b), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Candidate(id=");
        sb.append(this.a);
        sb.append(", vision=");
        sb.append(this.b);
        sb.append(", context=");
        sb.append(this.c);
        sb.append(", score=");
        sb.append(this.d);
        sb.append(", router=");
        return YK1.c(sb, this.e, ")");
    }
}
