package defpackage;

/* renamed from: Mm2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1300Mm2 {
    public final int a;
    public final int b;
    public final String c;
    public final int d;
    public final String e;
    public final boolean f;
    public final String g;
    public final boolean h;

    public C1300Mm2(int i, int i2, String str, int i3, String str2, boolean z, String str3, boolean z2) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = i3;
        this.e = str2;
        this.f = z;
        this.g = str3;
        this.h = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1300Mm2)) {
            return false;
        }
        C1300Mm2 c1300Mm2 = (C1300Mm2) obj;
        return this.a == c1300Mm2.a && this.b == c1300Mm2.b && TX2.b(this.c, c1300Mm2.c) && this.d == c1300Mm2.d && TX2.b(this.e, c1300Mm2.e) && this.f == c1300Mm2.f && TX2.b(this.g, c1300Mm2.g) && this.h == c1300Mm2.h;
    }

    public final int hashCode() {
        int h = AbstractC2628Zg2.h(AbstractC2628Zg2.i(AbstractC3637di0.i(this.d, AbstractC2628Zg2.i(IB0.d(this.b, Integer.hashCode(this.a) * 31, 31), this.c, 31), 31), this.e, 31), 31, this.f);
        String str = this.g;
        return Boolean.hashCode(this.h) + ((h + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Site(start=");
        sb.append(this.a);
        sb.append(", end=");
        sb.append(this.b);
        sb.append(", name=");
        sb.append(this.c);
        sb.append(", kind=");
        int i = this.d;
        sb.append(i != 1 ? i != 2 ? "null" : "RESPONSE" : "CALL");
        sb.append(", shape=");
        sb.append(this.e);
        sb.append(", closed=");
        sb.append(this.f);
        sb.append(", body=");
        sb.append(this.g);
        sb.append(", callSyntax=");
        return YK1.c(sb, this.h, ")");
    }
}
