package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class R61 {
    public static final List a = TK.m(Q61.MIC, Q61.RECOGNITION);

    public static int a(String str) {
        if (TX2.b(str, "recognition")) {
            return 360;
        }
        return TX2.b(str, "unprocessed") ? 300 : 320;
    }

    public static C5163jo b(String str) {
        int a2 = a(str);
        return new C5163jo(4, 150, 7, 0.4f, 3, 40, 300, Math.max(280, a2 - 20), 20, Math.max(200, a2), 3, 0.5f, false, 30, 280, 100, 60, 40, 220, 6.0f, 0.5f, 1200L, 50L, 400, 1, 2, 600, 300, 30000, 2000, 50, 10);
    }

    public static int c(int i, float f, boolean z) {
        if (i < 0) {
            return -1;
        }
        return BU2.l(i, 0, 999) + (Math.round(BU2.k(f, 0.0f, 1.0f) * 100.0f) * 1000) + ((!z ? 1 : 0) * 1000000);
    }
}
