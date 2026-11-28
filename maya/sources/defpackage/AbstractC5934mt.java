package defpackage;

import android.os.Build;
import java.util.Locale;

/* renamed from: mt, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5934mt {
    static {
        int i = Build.VERSION.SDK_INT;
        C5684lt c5684lt = C5684lt.a;
        if (i >= 30) {
            c5684lt.a(30);
        }
        if (i >= 30) {
            c5684lt.a(31);
        }
        if (i >= 30) {
            c5684lt.a(33);
        }
        if (i >= 30) {
            c5684lt.a(1000000);
        }
    }

    public static final boolean a() {
        int i = Build.VERSION.SDK_INT;
        if (i < 33) {
            if (i >= 32) {
                String str = Build.VERSION.CODENAME;
                if (!"REL".equals(str)) {
                    Locale locale = Locale.ROOT;
                    if (str.toUpperCase(locale).compareTo("Tiramisu".toUpperCase(locale)) >= 0) {
                    }
                }
            }
            return false;
        }
        return true;
    }
}
