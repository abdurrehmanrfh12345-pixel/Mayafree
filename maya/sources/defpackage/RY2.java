package defpackage;

/* loaded from: classes.dex */
public abstract class RY2 {
    public static C1854Rv0 a;

    public static final C1854Rv0 a() {
        C1854Rv0 c1854Rv0 = a;
        if (c1854Rv0 != null) {
            return c1854Rv0;
        }
        C1750Qv0 c1750Qv0 = new C1750Qv0("Rounded.Security", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = AbstractC8936yt2.a;
        L62 l62 = new L62(ZK.b);
        C0622Fz h = AbstractC3830eU.h(11.19f, 1.36f, -7.0f, 3.11f);
        h.f(3.47f, 4.79f, 3.0f, 5.51f, 3.0f, 6.3f);
        h.q(11.0f);
        h.g(0.0f, 5.55f, 3.84f, 10.74f, 9.0f, 12.0f);
        h.g(5.16f, -1.26f, 9.0f, -6.45f, 9.0f, -12.0f);
        h.q(6.3f);
        h.g(0.0f, -0.79f, -0.47f, -1.51f, -1.19f, -1.83f);
        h.k(-7.0f, -3.11f);
        h.g(-0.51f, -0.23f, -1.11f, -0.23f, -1.62f, 0.0f);
        h.e();
        h.l(12.0f, 11.99f);
        h.i(7.0f);
        h.g(-0.53f, 4.12f, -3.28f, 7.79f, -7.0f, 8.94f);
        h.q(12.0f);
        h.h(5.0f);
        h.q(6.3f);
        h.k(7.0f, -3.11f);
        h.r(8.8f);
        h.e();
        C1750Qv0.a(c1750Qv0, h.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C1854Rv0 b = c1750Qv0.b();
        a = b;
        return b;
    }

    public static final boolean b(UD0 ud0) {
        if (ud0.P != null) {
            UD0 s = ud0.s();
            if ((s != null ? s.P : null) == null || ud0.k0.b) {
                return true;
            }
        }
        return false;
    }

    public static long c(int i) {
        int i2 = i % 36000;
        if (i2 < 0) {
            i2 += 36000;
        }
        int i3 = i2 / 9000;
        int i4 = i2 % 9000;
        if (i3 % 2 != 0) {
            i4 = 9000 - i4;
        }
        long j = (i4 * 3373259426L) / 18000;
        long j2 = (j * j) >> 30;
        long j3 = j;
        for (int i5 = 1; i5 < 8; i5++) {
            long j4 = i5 * 2;
            j3 = (-((j3 * j2) >> 30)) / ((1 + j4) * j4);
            j += j3;
        }
        long j5 = (j + 32768) >> 16;
        return i3 >= 2 ? -j5 : j5;
    }
}
