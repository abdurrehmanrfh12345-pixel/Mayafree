package defpackage;

import java.util.Collections;

/* loaded from: classes.dex */
public final class F60 {
    public static volatile F60 a;
    public static final F60 b;

    /* JADX WARN: Type inference failed for: r0v0, types: [F60, java.lang.Object] */
    static {
        ?? obj = new Object();
        Collections.emptyMap();
        b = obj;
    }

    public static F60 a() {
        F60 f60 = a;
        if (f60 == null) {
            synchronized (F60.class) {
                try {
                    f60 = a;
                    if (f60 == null) {
                        Class cls = E60.a;
                        F60 f602 = null;
                        if (cls != null) {
                            try {
                                f602 = (F60) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                            } catch (Exception unused) {
                            }
                        }
                        if (f602 == null) {
                            f602 = b;
                        }
                        a = f602;
                        f60 = f602;
                    }
                } finally {
                }
            }
        }
        return f60;
    }
}
