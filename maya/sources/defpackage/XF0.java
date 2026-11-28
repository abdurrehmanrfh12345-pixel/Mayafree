package defpackage;

/* loaded from: classes.dex */
public final class XF0 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;

    public XF0(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
        this.h = i8;
        this.i = i9;
        this.j = i10;
        this.k = i11;
        this.l = i12;
        this.m = i13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XF0)) {
            return false;
        }
        XF0 xf0 = (XF0) obj;
        return this.a == xf0.a && this.b == xf0.b && this.c == xf0.c && this.d == xf0.d && this.e == xf0.e && this.f == xf0.f && this.g == xf0.g && this.h == xf0.h && this.i == xf0.i && this.j == xf0.j && this.k == xf0.k && this.l == xf0.l && this.m == xf0.m;
    }

    public final int hashCode() {
        return Integer.hashCode(this.m) + IB0.d(this.l, IB0.d(this.k, IB0.d(this.j, IB0.d(this.i, IB0.d(this.h, IB0.d(this.g, IB0.d(this.f, IB0.d(this.e, IB0.d(this.d, IB0.d(this.c, IB0.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rules(highAt=");
        sb.append(this.a);
        sb.append(", mediumAt=");
        sb.append(this.b);
        sb.append(", urgencyHigh=");
        sb.append(this.c);
        sb.append(", urgencyMedium=");
        sb.append(this.d);
        sb.append(", hasBudget=");
        sb.append(this.e);
        sb.append(", hasPhone=");
        sb.append(this.f);
        sb.append(", serviceMatches=");
        sb.append(this.g);
        sb.append(", referral=");
        sb.append(this.h);
        sb.append(", directMessage=");
        sb.append(this.i);
        sb.append(", otherSource=");
        sb.append(this.j);
        sb.append(", fresh=");
        sb.append(this.k);
        sb.append(", qualified=");
        sb.append(this.l);
        sb.append(", proposal=");
        return AbstractC5894mj.m(sb, this.m, ")");
    }
}
