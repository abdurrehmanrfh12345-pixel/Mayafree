package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class EF2 {
    public static final EF2 b;
    public C8583xU a;

    /* JADX WARN: Type inference failed for: r0v0, types: [EF2, java.lang.Object] */
    static {
        ?? obj = new Object();
        obj.a = null;
        b = obj;
    }

    public static C8583xU a(Context context) {
        C8583xU c8583xU;
        EF2 ef2 = b;
        synchronized (ef2) {
            try {
                if (ef2.a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    ef2.a = new C8583xU(context, 1);
                }
                c8583xU = ef2.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c8583xU;
    }
}
