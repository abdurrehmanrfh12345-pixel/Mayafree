package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;

/* loaded from: classes.dex */
public final class WD2 {
    public VD2 a;

    public WD2(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new UD2(AbstractC3908en1.j(i, interpolator, j));
        } else {
            this.a = new VD2(interpolator, j);
        }
    }
}
