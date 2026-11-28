package defpackage;

/* renamed from: El2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC0465El2 {
    public static final ThreadLocal a = new ThreadLocal();

    public static AbstractC8234w50 a() {
        ThreadLocal threadLocal = a;
        AbstractC8234w50 abstractC8234w50 = (AbstractC8234w50) threadLocal.get();
        if (abstractC8234w50 != null) {
            return abstractC8234w50;
        }
        C2661Zp c2661Zp = new C2661Zp(Thread.currentThread());
        threadLocal.set(c2661Zp);
        return c2661Zp;
    }
}
