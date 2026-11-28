package defpackage;

/* loaded from: classes.dex */
public abstract class IJ2 {
    public static final float[] a = {38.2946f, 51.6963f, 73.5318f, 51.5014f, 56.0252f, 71.7366f, 41.5493f, 92.3655f, 70.7299f, 92.2041f};
    public static C1854Rv0 b;

    public static void a(StringBuilder sb, String str) {
        sb.append('\"');
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt == '\n') {
                sb.append("%0A");
            } else if (charAt == '\r') {
                sb.append("%0D");
            } else if (charAt == '\"') {
                sb.append("%22");
            } else {
                sb.append(charAt);
            }
        }
        sb.append('\"');
    }

    public static final boolean b(int i) {
        return i == 1 || i == 2;
    }

    public static final void c(AbstractC6850qY abstractC6850qY, CS cs, boolean z) {
        Object l = abstractC6850qY.l();
        Throwable g = abstractC6850qY.g(l);
        Object rk1 = g != null ? new RK1(g) : abstractC6850qY.i(l);
        if (!z) {
            cs.k(rk1);
            return;
        }
        C6350oY c6350oY = (C6350oY) cs;
        CS cs2 = c6350oY.R;
        InterfaceC5580lT h = cs2.h();
        Object i = PP2.i(h, c6350oY.T);
        C9174zq2 h2 = i != PP2.a ? AbstractC6209nz0.h(cs2, h, i) : null;
        try {
            cs2.k(rk1);
        } finally {
            if (h2 == null || h2.w0()) {
                PP2.g(h, i);
            }
        }
    }
}
