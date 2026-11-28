package defpackage;

/* renamed from: dQ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3567dQ2 {
    public static final C3605da0 a;
    public static final C3605da0[] b;
    public static C1854Rv0 c;

    static {
        C3605da0 c3605da0 = new C3605da0(7L, "moduleinstall");
        a = c3605da0;
        b = new C3605da0[]{c3605da0};
    }

    public static final boolean a(int i, int i2) {
        return i == i2;
    }

    public static final int b(float f, int i, int i2) {
        float k = BU2.k(f, 0.0f, 1.0f);
        int i3 = (i >> 16) & 255;
        int i4 = (i >> 8) & 255;
        return ((int) ((((i2 & 255) - r6) * k) + (i & 255))) | (-16777216) | (((int) (((((i2 >> 16) & 255) - i3) * k) + i3)) << 16) | (((int) (((((i2 >> 8) & 255) - i4) * k) + i4)) << 8);
    }
}
