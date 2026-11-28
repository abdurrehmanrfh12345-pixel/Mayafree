package defpackage;

/* loaded from: classes.dex */
public final class XN0 {
    public final C5807mN0 a;
    public final int b;
    public final String c;
    public final boolean d;

    public XN0(C5807mN0 c5807mN0, int i, String str, boolean z) {
        this.a = c5807mN0;
        this.b = i;
        this.c = str;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XN0)) {
            return false;
        }
        XN0 xn0 = (XN0) obj;
        return TX2.b(this.a, xn0.a) && this.b == xn0.b && TX2.b(this.c, xn0.c) && this.d == xn0.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC2628Zg2.i(IB0.d(this.b, this.a.hashCode() * 31, 31), this.c, 31);
    }

    public final String toString() {
        return "LudoRoomPlayed(played=" + this.a + ", seq=" + this.b + ", seat=" + this.c + ", byMaya=" + this.d + ")";
    }
}
