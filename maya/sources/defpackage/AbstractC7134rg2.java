package defpackage;

import java.util.concurrent.TimeUnit;

/* renamed from: rg2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC7134rg2 {
    public static final String a;
    public static final long b;
    public static final int c;
    public static final int d;
    public static final long e;
    public static final q13 f;
    public static final C6664po g;
    public static final C6664po h;

    static {
        String str;
        int i = AbstractC2100Ue2.a;
        try {
            str = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str == null) {
            str = "DefaultDispatcher";
        }
        a = str;
        b = AbstractC3539dJ2.d("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i2 = AbstractC2100Ue2.a;
        if (i2 < 2) {
            i2 = 2;
        }
        c = AbstractC3539dJ2.e(i2, 1, 0, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        d = AbstractC3539dJ2.e(2097150, 0, 2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        e = TimeUnit.SECONDS.toNanos(AbstractC3539dJ2.d("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f = q13.U;
        g = new C6664po(0);
        h = new C6664po(1);
    }
}
