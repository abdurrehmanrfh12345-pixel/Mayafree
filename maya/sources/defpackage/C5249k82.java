package defpackage;

/* renamed from: k82, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5249k82 {
    public final Integer a;
    public final String b;
    public final String c;
    public final String d;
    public final String e = "PageSpeed Insights (mobile, lab)";

    public C5249k82(Integer num, String str, String str2, String str3) {
        this.a = num;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5249k82)) {
            return false;
        }
        C5249k82 c5249k82 = (C5249k82) obj;
        return TX2.b(this.a, c5249k82.a) && TX2.b(this.b, c5249k82.b) && TX2.b(this.c, c5249k82.c) && TX2.b(this.d, c5249k82.d) && TX2.b(this.e, c5249k82.e);
    }

    public final int hashCode() {
        Integer num = this.a;
        return this.e.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i((num == null ? 0 : num.hashCode()) * 31, this.b, 31), this.c, 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpeedFacts(performanceScore=");
        sb.append(this.a);
        sb.append(", lcp=");
        sb.append(this.b);
        sb.append(", cls=");
        sb.append(this.c);
        sb.append(", tbt=");
        sb.append(this.d);
        sb.append(", source=");
        return AbstractC6454oy.g(sb, this.e, ")");
    }
}
