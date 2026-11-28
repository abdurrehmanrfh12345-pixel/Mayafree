package defpackage;

/* renamed from: eH, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3778eH {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final String g;
    public final String h;

    public C3778eH(int i, int i2, int i3, int i4, int i5, int i6, String str, String str2) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = str;
        this.h = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3778eH)) {
            return false;
        }
        C3778eH c3778eH = (C3778eH) obj;
        return this.a == c3778eH.a && this.b == c3778eH.b && this.c == c3778eH.c && this.d == c3778eH.d && this.e == c3778eH.e && this.f == c3778eH.f && TX2.b(this.g, c3778eH.g) && TX2.b(this.h, c3778eH.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + AbstractC2628Zg2.i(IB0.d(this.f, IB0.d(this.e, IB0.d(this.d, IB0.d(this.c, IB0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), this.g, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Described(pieceType=");
        sb.append(this.a);
        sb.append(", from=");
        sb.append(this.b);
        sb.append(", to=");
        sb.append(this.c);
        sb.append(", captured=");
        sb.append(this.d);
        sb.append(", promo=");
        sb.append(this.e);
        sb.append(", castle=");
        sb.append(this.f);
        sb.append(", san=");
        sb.append(this.g);
        sb.append(", uci=");
        return AbstractC6454oy.g(sb, this.h, ")");
    }
}
