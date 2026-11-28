package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class WJ0 {
    public static final List a = TK.m(1, 2, 4);

    public static int a(int i, long j) {
        long i2 = BU2.i((i < 0 ? 0 : i) * 28, 1500L);
        if (i2 <= 0 || j >= i2) {
            return i;
        }
        if (j <= 0) {
            return 0;
        }
        return BU2.l((int) ((i * j) / i2), 0, i);
    }
}
