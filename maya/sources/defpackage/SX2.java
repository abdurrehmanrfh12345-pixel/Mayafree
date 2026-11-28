package defpackage;

import android.content.Context;
import java.io.File;

/* loaded from: classes.dex */
public abstract class SX2 {
    public static volatile boolean a;

    public static final C5804mM1 a(float f, float f2, float f3, float f4, long j) {
        long a2 = AbstractC7583tU.a(AbstractC4579hT.b(j), AbstractC4579hT.c(j));
        return new C5804mM1(f, f2, f3, f4, a2, a2, a2, a2);
    }

    public static boolean b(Context context) {
        Object rk1;
        Object rk12;
        try {
            rk1 = Boolean.valueOf(context.getApplicationContext().getSharedPreferences("maya_intimacy", 0).getBoolean("device_locked", false));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        boolean booleanValue = ((Boolean) rk1).booleanValue();
        if (!booleanValue) {
            return false;
        }
        try {
            rk12 = Integer.valueOf(context.getApplicationContext().getSharedPreferences("maya_intimacy", 0).getInt("classifier_version", 1));
        } catch (Throwable th2) {
            rk12 = new RK1(th2);
        }
        if (rk12 instanceof RK1) {
            rk12 = 1;
        }
        int intValue = ((Number) rk12).intValue();
        if (!booleanValue || intValue >= 3) {
            return true;
        }
        try {
            context.getApplicationContext().getSharedPreferences("maya_intimacy", 0).edit().putBoolean("device_locked", false).putInt("classifier_version", 3).commit();
        } catch (Throwable unused) {
        }
        try {
            File file = W5.a;
            W5.c("[intimacy] stale minor lock cleared (classifier v" + intValue + " < v3)");
        } catch (Throwable unused2) {
        }
        return false;
    }

    public static final boolean c(C5804mM1 c5804mM1) {
        float b = AbstractC4579hT.b(c5804mM1.e);
        long j = c5804mM1.e;
        if (b == AbstractC4579hT.c(j)) {
            float b2 = AbstractC4579hT.b(j);
            long j2 = c5804mM1.f;
            if (b2 == AbstractC4579hT.b(j2) && AbstractC4579hT.b(j) == AbstractC4579hT.c(j2)) {
                float b3 = AbstractC4579hT.b(j);
                long j3 = c5804mM1.g;
                if (b3 == AbstractC4579hT.b(j3) && AbstractC4579hT.b(j) == AbstractC4579hT.c(j3)) {
                    float b4 = AbstractC4579hT.b(j);
                    long j4 = c5804mM1.h;
                    if (b4 == AbstractC4579hT.b(j4) && AbstractC4579hT.b(j) == AbstractC4579hT.c(j4)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean d(Context context) {
        return a || b(context);
    }

    public abstract void e(byte[] bArr, int i, int i2);
}
