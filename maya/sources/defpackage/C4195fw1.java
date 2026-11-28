package defpackage;

/* renamed from: fw1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4195fw1 {
    public final long a;
    public final double b;
    public final double c;
    public final long d;
    public final long e;
    public final boolean f;
    public final long g;
    public final long h;
    public final boolean i;
    public final int j;

    public C4195fw1(long j, double d, double d2, long j2, long j3, boolean z, long j4, long j5, boolean z2, int i) {
        this.a = j;
        this.b = d;
        this.c = d2;
        this.d = j2;
        this.e = j3;
        this.f = z;
        this.g = j4;
        this.h = j5;
        this.i = z2;
        this.j = i;
    }

    public static C4195fw1 a(C4195fw1 c4195fw1, double d, double d2, long j, long j2, int i) {
        long j3 = c4195fw1.a;
        double d3 = (i & 2) != 0 ? c4195fw1.b : d;
        double d4 = (i & 4) != 0 ? c4195fw1.c : d2;
        long j4 = (i & 8) != 0 ? c4195fw1.d : j;
        long j5 = (i & 16) != 0 ? c4195fw1.e : j2;
        boolean z = c4195fw1.f;
        long j6 = c4195fw1.g;
        long j7 = c4195fw1.h;
        boolean z2 = c4195fw1.i;
        int i2 = c4195fw1.j;
        c4195fw1.getClass();
        return new C4195fw1(j3, d3, d4, j4, j5, z, j6, j7, z2, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4195fw1)) {
            return false;
        }
        C4195fw1 c4195fw1 = (C4195fw1) obj;
        return this.a == c4195fw1.a && Double.compare(this.b, c4195fw1.b) == 0 && Double.compare(this.c, c4195fw1.c) == 0 && this.d == c4195fw1.d && this.e == c4195fw1.e && this.f == c4195fw1.f && this.g == c4195fw1.g && this.h == c4195fw1.h && this.i == c4195fw1.i && this.j == c4195fw1.j;
    }

    public final int hashCode() {
        return Integer.hashCode(this.j) + AbstractC2628Zg2.h(YK1.b(this.h, YK1.b(this.g, AbstractC2628Zg2.h(YK1.b(this.e, YK1.b(this.d, AbstractC2628Zg2.g(this.c, AbstractC2628Zg2.g(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31), 31, this.f), 31), 31), 31, this.i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlanStatus(untilMs=");
        sb.append(this.a);
        sb.append(", dailyPct=");
        sb.append(this.b);
        sb.append(", weeklyPct=");
        sb.append(this.c);
        sb.append(", dailyResetsAtMs=");
        sb.append(this.d);
        sb.append(", weeklyResetsAtMs=");
        sb.append(this.e);
        sb.append(", gift=");
        sb.append(this.f);
        sb.append(", sinceMs=");
        sb.append(this.g);
        sb.append(", paidUntilMs=");
        sb.append(this.h);
        sb.append(", ultraOn=");
        sb.append(this.i);
        sb.append(", ultraCharsLeft=");
        return AbstractC5894mj.m(sb, this.j, ")");
    }
}
