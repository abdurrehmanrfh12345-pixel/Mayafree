package defpackage;

/* renamed from: Qf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1685Qf {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final int e;

    public C1685Qf(int i, long j, String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1685Qf)) {
            return false;
        }
        C1685Qf c1685Qf = (C1685Qf) obj;
        return TX2.b(this.a, c1685Qf.a) && TX2.b(this.b, c1685Qf.b) && TX2.b(this.c, c1685Qf.c) && this.d == c1685Qf.d && this.e == c1685Qf.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + YK1.b(this.d, AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Taught(phrase=");
        sb.append(this.a);
        sb.append(", pkg=");
        sb.append(this.b);
        sb.append(", label=");
        sb.append(this.c);
        sb.append(", learnedAt=");
        sb.append(this.d);
        sb.append(", uses=");
        return AbstractC5894mj.m(sb, this.e, ")");
    }
}
