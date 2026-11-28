package defpackage;

/* loaded from: classes.dex */
public final class TT {
    public final TT a;
    public final int b;
    public final String c;
    public final long d;
    public final long e;
    public final double f;
    public final int g;
    public final int h;
    public final double i;
    public final int j;
    public final int k;

    public /* synthetic */ TT(TT tt, int i, String str, long j, long j2, double d, int i2, int i3) {
        this(tt, i, str, j, j2, d, (i3 & 64) != 0 ? 0 : i2, 0, 0.0d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TT) {
            TT tt = (TT) obj;
            if (tt.k == this.k && tt.j == this.j) {
                TT tt2 = this;
                while (tt2 != null && tt != null) {
                    if (tt2 == tt) {
                        return true;
                    }
                    if (tt2.b != tt.b) {
                        return false;
                    }
                    tt2 = tt2.a;
                    tt = tt.a;
                }
                return tt2 == null && tt == null;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.k;
    }

    public TT(TT tt, int i, String str, long j, long j2, double d, int i2, int i3, double d2) {
        this.a = tt;
        this.b = i;
        this.c = str;
        this.d = j;
        this.e = j2;
        this.f = d;
        this.g = i2;
        this.h = i3;
        this.i = d2;
        this.j = (tt != null ? tt.j : 0) + 1;
        this.k = ((tt != null ? tt.k : 17) * 31) + i;
    }
}
