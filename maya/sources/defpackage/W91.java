package defpackage;

/* loaded from: classes.dex */
public final class W91 {
    public static W91 h;
    public final HD0 a;
    public final C6655pl2 b;
    public final PW c;
    public final InterfaceC0119Bd0 d;
    public final C6655pl2 e;
    public float f = Float.NaN;
    public float g = Float.NaN;

    public W91(HD0 hd0, C6655pl2 c6655pl2, QW qw, InterfaceC0119Bd0 interfaceC0119Bd0) {
        this.a = hd0;
        this.b = c6655pl2;
        this.c = qw;
        this.d = interfaceC0119Bd0;
        this.e = SO2.i(c6655pl2, hd0);
    }

    public final long a(int i, long j) {
        int j2;
        float f = this.g;
        float f2 = this.f;
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            float b = RQ2.a(X91.a, this.e, I03.b(0, 0, 15), this.c, this.d, null, 1, 96).b();
            float b2 = RQ2.a(X91.b, this.e, I03.b(0, 0, 15), this.c, this.d, null, 2, 96).b() - b;
            this.g = b;
            this.f = b2;
            f2 = b2;
            f = b;
        }
        if (i != 1) {
            int round = Math.round((f2 * (i - 1)) + f);
            j2 = round >= 0 ? round : 0;
            int h2 = JQ.h(j);
            if (j2 > h2) {
                j2 = h2;
            }
        } else {
            j2 = JQ.j(j);
        }
        return I03.a(JQ.k(j), JQ.i(j), j2, JQ.h(j));
    }
}
