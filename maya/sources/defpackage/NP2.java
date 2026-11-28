package defpackage;

import android.os.Build;
import android.os.Trace;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class NP2 {
    public static final C1357Nb a = new C1357Nb(1008);
    public static long b;
    public static Method c;

    public static boolean a() {
        boolean isEnabled;
        try {
            if (c == null) {
                isEnabled = Trace.isEnabled();
                return isEnabled;
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        try {
            if (c == null) {
                b = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                c = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) c.invoke(null, Long.valueOf(b))).booleanValue();
        } catch (Exception e) {
            if (!(e instanceof InvocationTargetException)) {
                return false;
            }
            Throwable cause = e.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static float[] b(float[] fArr) {
        double d = 0.0d;
        for (float f : fArr) {
            d += f * f;
        }
        double sqrt = d >= 1.0E-12d ? 1.0d / Math.sqrt(d) : 0.0d;
        int length = fArr.length;
        float[] fArr2 = new float[length];
        for (int i = 0; i < length; i++) {
            fArr2[i] = (float) (fArr[i] * sqrt);
        }
        return fArr2;
    }

    public static String c() {
        String lowerCase = Build.MANUFACTURER.toLowerCase(Locale.ROOT);
        return (AbstractC1564Pa2.x(lowerCase, "realme", false) || AbstractC1564Pa2.x(lowerCase, "oppo", false)) ? "coloros" : (AbstractC1564Pa2.x(lowerCase, "xiaomi", false) || AbstractC1564Pa2.x(lowerCase, "redmi", false) || AbstractC1564Pa2.x(lowerCase, "poco", false)) ? "miui" : (AbstractC1564Pa2.x(lowerCase, "vivo", false) || AbstractC1564Pa2.x(lowerCase, "iqoo", false)) ? "funtouch" : (AbstractC1564Pa2.x(lowerCase, "huawei", false) || AbstractC1564Pa2.x(lowerCase, "honor", false)) ? "emui" : AbstractC1564Pa2.x(lowerCase, "asus", false) ? "zenui" : AbstractC1564Pa2.x(lowerCase, "samsung", false) ? "oneui" : AbstractC1564Pa2.p0(16, lowerCase);
    }
}
