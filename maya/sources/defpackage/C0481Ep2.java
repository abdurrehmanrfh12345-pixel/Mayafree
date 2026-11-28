package defpackage;

/* renamed from: Ep2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0481Ep2 {
    public final boolean a;
    public final float b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;

    public /* synthetic */ C0481Ep2() {
        this(true, 0.92f, 400L, 300L, 3000L, false);
    }

    public static C0481Ep2 a(C0481Ep2 c0481Ep2, boolean z, float f, int i) {
        if ((i & 2) != 0) {
            f = c0481Ep2.b;
        }
        long j = c0481Ep2.c;
        long j2 = c0481Ep2.d;
        long j3 = c0481Ep2.e;
        boolean z2 = c0481Ep2.f;
        c0481Ep2.getClass();
        return new C0481Ep2(z, f, j, j2, j3, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0481Ep2)) {
            return false;
        }
        C0481Ep2 c0481Ep2 = (C0481Ep2) obj;
        return this.a == c0481Ep2.a && Float.compare(this.b, c0481Ep2.b) == 0 && this.c == c0481Ep2.c && this.d == c0481Ep2.d && this.e == c0481Ep2.e && this.f == c0481Ep2.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + YK1.b(this.e, YK1.b(this.d, YK1.b(this.c, AbstractC3830eU.g(this.b, Boolean.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Config(earlyEnd=");
        sb.append(this.a);
        sb.append(", sure=");
        sb.append(this.b);
        sb.append(", earlyMs=");
        sb.append(this.c);
        sb.append(", quietMs=");
        sb.append(this.d);
        sb.append(", holdMs=");
        sb.append(this.e);
        sb.append(", wholeTurn=");
        return YK1.c(sb, this.f, ")");
    }

    public C0481Ep2(boolean z, float f, long j, long j2, long j3, boolean z2) {
        this.a = z;
        this.b = f;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = z2;
    }
}
