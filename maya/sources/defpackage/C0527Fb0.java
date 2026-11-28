package defpackage;

/* renamed from: Fb0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0527Fb0 implements InterfaceC0215Cb0 {
    public final int a;
    public final int b;
    public final InterfaceC5223k20 c;
    public final long d;
    public final long e;

    public C0527Fb0(int i, int i2, InterfaceC5223k20 interfaceC5223k20) {
        this.a = i;
        this.b = i2;
        this.c = interfaceC5223k20;
        this.d = i * 1000000;
        this.e = i2 * 1000000;
    }

    @Override // defpackage.InterfaceC0215Cb0
    public final long b(float f, float f2, float f3) {
        return (this.b + this.a) * 1000000;
    }

    @Override // defpackage.InterfaceC0215Cb0
    public final float c(float f, float f2, float f3, long j) {
        float m = this.a == 0 ? 1.0f : ((float) BU2.m(j - this.e, 0L, this.d)) / ((float) this.d);
        if (m < 0.0f) {
            m = 0.0f;
        }
        float c = this.c.c(m <= 1.0f ? m : 1.0f);
        C0897Ip2 c0897Ip2 = AbstractC7936ut2.a;
        return (f2 * c) + ((1 - c) * f);
    }

    @Override // defpackage.InterfaceC0215Cb0
    public final float d(float f, float f2, float f3, long j) {
        long m = BU2.m(j - this.e, 0L, this.d);
        if (m < 0) {
            return 0.0f;
        }
        if (m == 0) {
            return f3;
        }
        return (c(f, f2, f3, m) - c(f, f2, f3, m - 1000000)) * 1000.0f;
    }
}
