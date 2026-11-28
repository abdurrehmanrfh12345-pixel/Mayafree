package defpackage;

/* loaded from: classes.dex */
public abstract class UP2 {
    public static final C1310Mp0 a = new C1310Mp0(16);
    public static C1854Rv0 b;
    public static C1854Rv0 c;

    public static final C1854Rv0 a() {
        C1854Rv0 c1854Rv0 = b;
        if (c1854Rv0 != null) {
            return c1854Rv0;
        }
        C1750Qv0 c1750Qv0 = new C1750Qv0("Filled.Favorite", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = AbstractC8936yt2.a;
        L62 l62 = new L62(ZK.b);
        C0622Fz h = AbstractC3830eU.h(12.0f, 21.35f, -1.45f, -1.32f);
        h.f(5.4f, 15.36f, 2.0f, 12.28f, 2.0f, 8.5f);
        h.f(2.0f, 5.42f, 4.42f, 3.0f, 7.5f, 3.0f);
        h.g(1.74f, 0.0f, 3.41f, 0.81f, 4.5f, 2.09f);
        h.f(13.09f, 3.81f, 14.76f, 3.0f, 16.5f, 3.0f);
        h.f(19.58f, 3.0f, 22.0f, 5.42f, 22.0f, 8.5f);
        h.g(0.0f, 3.78f, -3.4f, 6.86f, -8.55f, 11.54f);
        h.j(12.0f, 21.35f);
        h.e();
        C1750Qv0.a(c1750Qv0, h.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C1854Rv0 b2 = c1750Qv0.b();
        b = b2;
        return b2;
    }
}
