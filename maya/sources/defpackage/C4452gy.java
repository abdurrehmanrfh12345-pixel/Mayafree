package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.util.ArrayMap;

/* renamed from: gy, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4452gy {
    public final WW a;
    public final ArrayMap b = new ArrayMap(4);

    public C4452gy(WW ww) {
        this.a = ww;
    }

    public static C4452gy a(Context context, Handler handler) {
        int i = Build.VERSION.SDK_INT;
        return new C4452gy(i >= 30 ? new WW(context, (C5454ky) null) : i >= 29 ? new WW(context, (C5454ky) null) : i >= 28 ? new WW(context, (C5454ky) null) : new WW(context, new C5454ky(handler)));
    }

    public final C7199rx b(String str) {
        C7199rx c7199rx;
        synchronized (this.b) {
            c7199rx = (C7199rx) this.b.get(str);
            if (c7199rx == null) {
                try {
                    C7199rx c7199rx2 = new C7199rx(this.a.k(str), str);
                    this.b.put(str, c7199rx2);
                    c7199rx = c7199rx2;
                } catch (AssertionError e) {
                    throw new C2944ax(e.getMessage(), e);
                }
            }
        }
        return c7199rx;
    }
}
