package defpackage;

import java.util.concurrent.TimeUnit;

/* renamed from: qP, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6814qP {
    public static final C0868Ii1 a;
    public static volatile E03 b;

    static {
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0764Hi1.b(60L, timeUnit);
        c0764Hi1.d(90L, timeUnit);
        c0764Hi1.e(120L, timeUnit);
        a = new C0868Ii1(c0764Hi1);
    }
}
