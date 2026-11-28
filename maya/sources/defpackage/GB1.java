package defpackage;

import android.os.Build;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class GB1 {
    public static final C1310Mp0 a;

    static {
        a = Build.FINGERPRINT.toLowerCase(Locale.ROOT).equals("robolectric") ? new C1310Mp0(9) : null;
    }
}
