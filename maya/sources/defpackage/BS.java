package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public abstract class BS {
    public static Context a(Context context, String str) {
        return context.createAttributionContext(str);
    }

    public static String b(Context context) {
        return context.getAttributionTag();
    }
}
