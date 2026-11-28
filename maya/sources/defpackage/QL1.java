package defpackage;

/* loaded from: classes.dex */
public final class QL1 {
    public final C5256kA1 a;
    public final int b;
    public final String c;
    public final boolean d;

    public QL1(C5256kA1 c5256kA1, int i, String str, boolean z) {
        this.a = c5256kA1;
        this.b = i;
        this.c = str;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QL1)) {
            return false;
        }
        QL1 ql1 = (QL1) obj;
        return TX2.b(this.a, ql1.a) && this.b == ql1.b && TX2.b(this.c, ql1.c) && this.d == ql1.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC2628Zg2.i(IB0.d(this.b, this.a.hashCode() * 31, 31), this.c, 31);
    }

    public final String toString() {
        return "RoomPlayed(played=" + this.a + ", seq=" + this.b + ", seat=" + this.c + ", byMaya=" + this.d + ")";
    }
}
