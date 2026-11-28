package defpackage;

/* renamed from: lP2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5567lP2 {
    public static final Object a = new Object();
    public static C1854Rv0 b;

    public static final void a(int i, int i2) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException("index (" + i + ") is out of bound of [0, " + i2 + ')');
        }
    }

    public static final boolean b(int i, int i2) {
        return i == i2;
    }

    public static final void c(C6721q12 c6721q12, InterfaceC1693Qh interfaceC1693Qh, int i) {
        while (true) {
            int i2 = c6721q12.v;
            if (i > i2 && i < c6721q12.u) {
                return;
            }
            if (i2 == 0 && i == 0) {
                return;
            }
            c6721q12.G();
            int i3 = c6721q12.v;
            if (PZ2.l(c6721q12.p(i3), c6721q12.b)) {
                interfaceC1693Qh.h();
            }
            c6721q12.i();
        }
    }

    public static String d(int i) {
        return b(i, 0) ? "Clamp" : b(i, 1) ? "Repeated" : b(i, 2) ? "Mirror" : b(i, 3) ? "Decal" : "Unknown";
    }
}
