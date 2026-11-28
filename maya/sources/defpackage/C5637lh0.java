package defpackage;

import java.util.concurrent.TimeUnit;

/* renamed from: lh0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5637lh0 {
    public static final C5637lh0 a = new Object();
    public static final C0868Ii1 b;
    public static volatile long c;

    /* JADX WARN: Type inference failed for: r0v0, types: [lh0, java.lang.Object] */
    static {
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        c0764Hi1.d(0L, TimeUnit.MILLISECONDS);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0764Hi1.b(60L, timeUnit);
        c0764Hi1.e(60L, timeUnit);
        c0764Hi1.A = AbstractC1013Js2.b("interval", 20L, timeUnit);
        C8861yb c8861yb = new C8861yb();
        synchronized (c8861yb) {
            c8861yb.N = 16;
        }
        c8861yb.i();
        c0764Hi1.a = c8861yb;
        b = new C0868Ii1(c0764Hi1);
    }
}
