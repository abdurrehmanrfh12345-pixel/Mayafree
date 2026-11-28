package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;

/* loaded from: classes.dex */
public abstract class LX2 {
    public static volatile C6955qy0 a;

    public static final RK1 a(Throwable th) {
        return new RK1(th);
    }

    public static Object b(String str, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 34) {
            return AbstractC6684pt.a(bundle, str, G2.class);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (G2.class.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    public static final void c(Object obj) {
        if (obj instanceof RK1) {
            throw ((RK1) obj).N;
        }
    }
}
