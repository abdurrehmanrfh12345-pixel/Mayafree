package defpackage;

/* renamed from: zU2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC9086zU2 {
    public static C1854Rv0 a;

    public static final MF2 a(int i) {
        return new MF2(i, i >> 31);
    }

    public static final MF2 b(long j) {
        return new MF2((int) j, (int) (j >> 32));
    }

    public static float c(int i, int i2, float[] fArr) {
        int i3 = i * 3;
        int i4 = i2 * 3;
        float f = fArr[i3] - fArr[i4];
        float f2 = fArr[i3 + 1] - fArr[i4 + 1];
        float f3 = fArr[i3 + 2] - fArr[i4 + 2];
        return (f3 * f3) + (f2 * f2) + (f * f);
    }

    public static final SE2 d(C5777mF2 c5777mF2) {
        return new SE2(c5777mF2.a, c5777mF2.t);
    }

    public static final C1854Rv0 e() {
        C1854Rv0 c1854Rv0 = a;
        if (c1854Rv0 != null) {
            return c1854Rv0;
        }
        C1750Qv0 c1750Qv0 = new C1750Qv0("Rounded.AutoAwesome", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = AbstractC8936yt2.a;
        L62 l62 = new L62(ZK.b);
        C0622Fz h = AbstractC3830eU.h(19.46f, 8.0f, 0.79f, -1.75f);
        h.j(22.0f, 5.46f);
        h.g(0.39f, -0.18f, 0.39f, -0.73f, 0.0f, -0.91f);
        h.k(-1.75f, -0.79f);
        h.j(19.46f, 2.0f);
        h.g(-0.18f, -0.39f, -0.73f, -0.39f, -0.91f, 0.0f);
        h.k(-0.79f, 1.75f);
        h.j(16.0f, 4.54f);
        h.g(-0.39f, 0.18f, -0.39f, 0.73f, 0.0f, 0.91f);
        h.k(1.75f, 0.79f);
        h.j(18.54f, 8.0f);
        h.f(18.72f, 8.39f, 19.28f, 8.39f, 19.46f, 8.0f);
        IB0.j(h, 11.5f, 9.5f, 9.91f, 6.0f);
        h.f(9.56f, 5.22f, 8.44f, 5.22f, 8.09f, 6.0f);
        h.j(6.5f, 9.5f);
        h.j(3.0f, 11.09f);
        h.g(-0.78f, 0.36f, -0.78f, 1.47f, 0.0f, 1.82f);
        h.k(3.5f, 1.59f);
        h.j(8.09f, 18.0f);
        h.g(0.36f, 0.78f, 1.47f, 0.78f, 1.82f, 0.0f);
        h.k(1.59f, -3.5f);
        h.k(3.5f, -1.59f);
        h.g(0.78f, -0.36f, 0.78f, -1.47f, 0.0f, -1.82f);
        h.j(11.5f, 9.5f);
        h.e();
        h.l(18.54f, 16.0f);
        h.k(-0.79f, 1.75f);
        h.j(16.0f, 18.54f);
        h.g(-0.39f, 0.18f, -0.39f, 0.73f, 0.0f, 0.91f);
        h.k(1.75f, 0.79f);
        h.j(18.54f, 22.0f);
        h.g(0.18f, 0.39f, 0.73f, 0.39f, 0.91f, 0.0f);
        h.k(0.79f, -1.75f);
        h.j(22.0f, 19.46f);
        h.g(0.39f, -0.18f, 0.39f, -0.73f, 0.0f, -0.91f);
        h.k(-1.75f, -0.79f);
        h.j(19.46f, 16.0f);
        h.f(19.28f, 15.61f, 18.72f, 15.61f, 18.54f, 16.0f);
        h.e();
        C1750Qv0.a(c1750Qv0, h.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C1854Rv0 b = c1750Qv0.b();
        a = b;
        return b;
    }
}
