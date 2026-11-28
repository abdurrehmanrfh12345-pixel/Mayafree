package defpackage;

/* renamed from: Wh2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2320Wh2 {
    public final boolean a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public final int e;

    public C2320Wh2(boolean z, long j, boolean z2, boolean z3, int i) {
        this.a = z;
        this.b = j;
        this.c = z2;
        this.d = z3;
        this.e = i;
    }

    public static C2320Wh2 a(C2320Wh2 c2320Wh2, int i, int i2) {
        boolean z = (i2 & 1) != 0 ? c2320Wh2.a : false;
        if ((i2 & 16) != 0) {
            i = c2320Wh2.e;
        }
        return new C2320Wh2(z, c2320Wh2.b, c2320Wh2.c, c2320Wh2.d, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2320Wh2)) {
            return false;
        }
        C2320Wh2 c2320Wh2 = (C2320Wh2) obj;
        return this.a == c2320Wh2.a && this.b == c2320Wh2.b && this.c == c2320Wh2.c && this.d == c2320Wh2.d && this.e == c2320Wh2.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + AbstractC2628Zg2.h(AbstractC2628Zg2.h(YK1.b(this.b, Boolean.hashCode(this.a) * 31, 31), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Asked(granted=");
        sb.append(this.a);
        sb.append(", tookMs=");
        sb.append(this.b);
        sb.append(", rationaleBefore=");
        sb.append(this.c);
        sb.append(", rationaleAfter=");
        sb.append(this.d);
        sb.append(", refusedBefore=");
        return AbstractC5894mj.m(sb, this.e, ")");
    }
}
