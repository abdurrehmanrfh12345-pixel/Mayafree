package defpackage;

/* loaded from: classes.dex */
public final class LE extends AZ2 {
    public final String b;
    public final int c;
    public final String d;
    public final String e;
    public final C0740Hc1 f;
    public final C5256kA1 g;
    public final boolean h;
    public final C6633pg0 i;

    public LE(String str, int i, String str2, String str3, C0740Hc1 c0740Hc1, C5256kA1 c5256kA1, boolean z, C6633pg0 c6633pg0) {
        this.b = str;
        this.c = i;
        this.d = str2;
        this.e = str3;
        this.f = c0740Hc1;
        this.g = c5256kA1;
        this.h = z;
        this.i = c6633pg0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LE)) {
            return false;
        }
        LE le = (LE) obj;
        return TX2.b(this.b, le.b) && this.c == le.c && TX2.b(this.d, le.d) && TX2.b(this.e, le.e) && TX2.b(this.f, le.f) && TX2.b(this.g, le.g) && this.h == le.h && TX2.b(this.i, le.i);
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(AbstractC2628Zg2.i(IB0.d(this.c, this.b.hashCode() * 31, 31), this.d, 31), this.e, 31);
        C0740Hc1 c0740Hc1 = this.f;
        return this.i.hashCode() + AbstractC2628Zg2.h((this.g.hashCode() + ((i + (c0740Hc1 == null ? 0 : c0740Hc1.hashCode())) * 31)) * 31, 31, this.h);
    }

    public final String toString() {
        return "Ready(roomId=" + this.b + ", seq=" + this.c + ", moveJson=" + this.d + ", hash=" + this.e + ", end=" + this.f + ", played=" + this.g + ", byMaya=" + this.h + ", after=" + this.i + ")";
    }
}
