package defpackage;

/* renamed from: Nk0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1394Nk0 {
    public final float a;
    public final float b;
    public final float c;
    public final long d;
    public final int e;

    public C1394Nk0(float f, float f2, float f3, long j, int i) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = j;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1394Nk0)) {
            return false;
        }
        C1394Nk0 c1394Nk0 = (C1394Nk0) obj;
        return LZ.a(this.a, c1394Nk0.a) && LZ.a(this.b, c1394Nk0.b) && LZ.a(this.c, c1394Nk0.c) && ZK.c(this.d, c1394Nk0.d) && this.e == c1394Nk0.e;
    }

    public final int hashCode() {
        int g = AbstractC3830eU.g(this.c, AbstractC3830eU.g(this.b, Float.hashCode(this.a) * 31, 31), 31);
        int i = ZK.i;
        return Integer.hashCode(this.e) + YK1.b(this.d, g, 31);
    }

    public final String toString() {
        String b = LZ.b(this.a);
        String b2 = LZ.b(this.b);
        String b3 = LZ.b(this.c);
        String i = ZK.i(this.d);
        StringBuilder o = AbstractC8195vw.o("GzBlipSpec(left=", b, ", top=", b2, ", size=");
        AbstractC3637di0.o(o, b3, ", color=", i, ", delayMs=");
        return AbstractC5894mj.m(o, this.e, ")");
    }
}
