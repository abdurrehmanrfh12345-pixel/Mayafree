package defpackage;

/* renamed from: z40, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8980z40 {
    public long c;
    public long d;
    public long f;
    public final C7730u40 a = new C7730u40();
    public int b = 1;
    public int e = 3;
    public volatile long g = 700;

    public final MO2 a(double d, long j) {
        long f = BU2.f(this.d - this.c, 0L);
        int i = this.e;
        long j2 = this.f;
        this.b = 1;
        this.c = 0L;
        this.d = 0L;
        this.e = 3;
        this.f = 0L;
        return f < this.a.c ? new C7980v40(f) : new C8730y40(f, j, this.g, (long) d, i, j2);
    }

    public final double b() {
        double d;
        int C = AbstractC8195vw.C(this.e);
        if (C == 0) {
            d = this.a.d;
        } else if (C == 1) {
            d = this.a.e;
        } else {
            if (C != 2) {
                throw new RuntimeException();
            }
            d = this.a.f;
        }
        return this.g * d;
    }

    public final synchronized void c(long j) {
        this.f = BU2.f(j, 0L);
    }
}
