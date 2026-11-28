package defpackage;

import android.view.animation.Interpolator;

/* loaded from: classes.dex */
public abstract class VD2 {
    public float a;
    public final Interpolator b;
    public final long c;

    public VD2(Interpolator interpolator, long j) {
        this.b = interpolator;
        this.c = j;
    }

    public long a() {
        return this.c;
    }

    public float b() {
        Interpolator interpolator = this.b;
        return interpolator != null ? interpolator.getInterpolation(this.a) : this.a;
    }

    public void c(float f) {
        this.a = f;
    }
}
