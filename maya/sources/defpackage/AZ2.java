package defpackage;

/* loaded from: classes.dex */
public abstract class AZ2 {
    public static C1854Rv0 a;

    public static final C1854Rv0 a() {
        C1854Rv0 c1854Rv0 = a;
        if (c1854Rv0 != null) {
            return c1854Rv0;
        }
        C1750Qv0 c1750Qv0 = new C1750Qv0("Rounded.Shield", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = AbstractC8936yt2.a;
        L62 l62 = new L62(ZK.b);
        C0622Fz h = AbstractC3830eU.h(11.3f, 2.26f, -6.0f, 2.25f);
        h.f(4.52f, 4.81f, 4.0f, 5.55f, 4.0f, 6.39f);
        h.r(4.7f);
        h.g(0.0f, 4.83f, 3.13f, 9.37f, 7.43f, 10.75f);
        h.g(0.37f, 0.12f, 0.77f, 0.12f, 1.14f, 0.0f);
        h.g(4.3f, -1.38f, 7.43f, -5.91f, 7.43f, -10.75f);
        h.r(-4.7f);
        h.g(0.0f, -0.83f, -0.52f, -1.58f, -1.3f, -1.87f);
        h.k(-6.0f, -2.25f);
        h.f(12.25f, 2.09f, 11.75f, 2.09f, 11.3f, 2.26f);
        h.e();
        C1750Qv0.a(c1750Qv0, h.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C1854Rv0 b = c1750Qv0.b();
        a = b;
        return b;
    }

    public static final void b(Object[] objArr, int i, int i2) {
        while (i < i2) {
            objArr[i] = null;
            i++;
        }
    }
}
