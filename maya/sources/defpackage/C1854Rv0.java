package defpackage;

/* renamed from: Rv0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1854Rv0 {
    public static final C0555Fi0 k = new Object();
    public static int l;
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final C8686xt2 f;
    public final long g;
    public final int h;
    public final boolean i;
    public final int j;

    public C1854Rv0(String str, float f, float f2, float f3, float f4, C8686xt2 c8686xt2, long j, int i, boolean z) {
        int i2;
        synchronized (k) {
            i2 = l;
            l = i2 + 1;
        }
        this.a = str;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = c8686xt2;
        this.g = j;
        this.h = i;
        this.i = z;
        this.j = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1854Rv0)) {
            return false;
        }
        C1854Rv0 c1854Rv0 = (C1854Rv0) obj;
        return TX2.b(this.a, c1854Rv0.a) && LZ.a(this.b, c1854Rv0.b) && LZ.a(this.c, c1854Rv0.c) && this.d == c1854Rv0.d && this.e == c1854Rv0.e && TX2.b(this.f, c1854Rv0.f) && ZK.c(this.g, c1854Rv0.g) && AbstractC7348sX2.a(this.h, c1854Rv0.h) && this.i == c1854Rv0.i;
    }

    public final int hashCode() {
        int hashCode = (this.f.hashCode() + AbstractC3830eU.g(this.e, AbstractC3830eU.g(this.d, AbstractC3830eU.g(this.c, AbstractC3830eU.g(this.b, this.a.hashCode() * 31, 31), 31), 31), 31)) * 31;
        int i = ZK.i;
        return Boolean.hashCode(this.i) + IB0.d(this.h, YK1.b(this.g, hashCode, 31), 31);
    }
}
