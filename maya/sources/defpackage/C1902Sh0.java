package defpackage;

/* renamed from: Sh0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1902Sh0 {
    public final int a;
    public final float b;
    public final float c;
    public final float d;

    public C1902Sh0(float f, int i) {
        this.a = i;
        float f2 = 0.055f * f;
        this.b = f2;
        float f3 = f - (2 * f2);
        this.c = f3;
        this.d = f3 / 3031040.0f;
    }

    public final long a(long j, long j2) {
        C1727Qp1 c1727Qp1 = this.a == 1 ? new C1727Qp1(Long.valueOf(3031040 - j), Long.valueOf(3031040 - j2)) : new C1727Qp1(Long.valueOf(j), Long.valueOf(j2));
        long longValue = ((Number) c1727Qp1.N).longValue();
        long longValue2 = ((Number) c1727Qp1.O).longValue();
        float f = this.d;
        float f2 = this.b;
        return HO2.a((((float) longValue) * f) + f2, (((float) (3031040 - longValue2)) * f) + f2);
    }

    public final long b(double d, double d2) {
        float f = this.d;
        float f2 = this.b;
        return HO2.a(((float) (d * f)) + f2, f2 + ((float) ((3031040 - d2) * f)));
    }

    public final C1727Qp1 c(long j) {
        float e = C7891ui1.e(j);
        float f = this.b;
        float f2 = this.d;
        return new C1727Qp1(Double.valueOf((e - f) / f2), Double.valueOf(((float) 3031040) - ((C7891ui1.f(j) - f) / f2)));
    }
}
