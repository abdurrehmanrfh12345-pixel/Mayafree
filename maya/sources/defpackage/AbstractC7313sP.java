package defpackage;

import android.content.res.Configuration;
import android.os.LocaleList;

/* renamed from: sP, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7313sP {
    public static LocaleList a(Configuration configuration) {
        return configuration.getLocales();
    }

    public static void b(Configuration configuration, C8798yL0 c8798yL0) {
        configuration.setLocales(c8798yL0.a.a);
    }
}
