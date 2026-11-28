package defpackage;

/* loaded from: classes.dex */
public final class YN0 extends AbstractC5216k03 {
    public final String a;
    public final int b;
    public final String c;
    public final String d;
    public final C0740Hc1 e;
    public final String f;
    public final C5807mN0 g;
    public final boolean h;
    public final C8060vO0 i;

    public YN0(String str, int i, String str2, String str3, C0740Hc1 c0740Hc1, String str4, C5807mN0 c5807mN0, boolean z, C8060vO0 c8060vO0) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
        this.e = c0740Hc1;
        this.f = str4;
        this.g = c5807mN0;
        this.h = z;
        this.i = c8060vO0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YN0)) {
            return false;
        }
        YN0 yn0 = (YN0) obj;
        return TX2.b(this.a, yn0.a) && this.b == yn0.b && TX2.b(this.c, yn0.c) && TX2.b(this.d, yn0.d) && TX2.b(this.e, yn0.e) && TX2.b(this.f, yn0.f) && TX2.b(this.g, yn0.g) && this.h == yn0.h && TX2.b(this.i, yn0.i);
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(AbstractC2628Zg2.i(IB0.d(this.b, this.a.hashCode() * 31, 31), this.c, 31), this.d, 31);
        C0740Hc1 c0740Hc1 = this.e;
        return this.i.hashCode() + AbstractC2628Zg2.h((this.g.hashCode() + AbstractC2628Zg2.i((i + (c0740Hc1 == null ? 0 : c0740Hc1.hashCode())) * 31, this.f, 31)) * 31, 31, this.h);
    }

    public final String toString() {
        return "Ready(roomId=" + this.a + ", seq=" + this.b + ", moveJson=" + this.c + ", hash=" + this.d + ", end=" + this.e + ", turn=" + this.f + ", played=" + this.g + ", byMaya=" + this.h + ", after=" + this.i + ")";
    }
}
