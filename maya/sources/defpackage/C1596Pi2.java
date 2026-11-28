package defpackage;

/* renamed from: Pi2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1596Pi2 extends AbstractC2220Vi2 {
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;

    public C1596Pi2(int i, String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = z;
    }

    public final boolean a() {
        return this.c == 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1596Pi2)) {
            return false;
        }
        C1596Pi2 c1596Pi2 = (C1596Pi2) obj;
        return TX2.b(this.a, c1596Pi2.a) && TX2.b(this.b, c1596Pi2.b) && this.c == c1596Pi2.c && this.d == c1596Pi2.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + IB0.d(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ran(stdout=");
        sb.append(this.a);
        sb.append(", stderr=");
        sb.append(this.b);
        sb.append(", exitCode=");
        sb.append(this.c);
        sb.append(", truncated=");
        return YK1.c(sb, this.d, ")");
    }
}
