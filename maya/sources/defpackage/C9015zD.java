package defpackage;

/* renamed from: zD, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9015zD {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final String f;
    public final long g;

    public C9015zD(int i, int i2, int i3, int i4, int i5, String str, long j) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = str;
        this.g = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9015zD)) {
            return false;
        }
        C9015zD c9015zD = (C9015zD) obj;
        return this.a == c9015zD.a && this.b == c9015zD.b && this.c == c9015zD.c && this.d == c9015zD.d && this.e == c9015zD.e && TX2.b(this.f, c9015zD.f) && this.g == c9015zD.g;
    }

    public final int hashCode() {
        return Long.hashCode(this.g) + AbstractC2628Zg2.i(IB0.d(this.e, IB0.d(this.d, IB0.d(this.c, IB0.d(this.b, AbstractC8195vw.C(this.a) * 31, 31), 31), 31), 31), this.f, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GameEnd(status=");
        sb.append(AbstractC3830eU.q(this.a));
        sb.append(", winner=");
        sb.append(this.b);
        sb.append(", userColour=");
        sb.append(this.c);
        sb.append(", ratingBefore=");
        sb.append(this.d);
        sb.append(", ratingAfter=");
        sb.append(this.e);
        sb.append(", result=");
        sb.append(this.f);
        sb.append(", gameId=");
        return AbstractC5894mj.h(this.g, ")", sb);
    }
}
