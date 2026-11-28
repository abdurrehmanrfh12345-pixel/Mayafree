package defpackage;

import android.view.WindowInsetsAnimation;

/* loaded from: classes.dex */
public final class UD2 extends VD2 {
    public final WindowInsetsAnimation d;

    public UD2(WindowInsetsAnimation windowInsetsAnimation) {
        super(null, 0L);
        this.d = windowInsetsAnimation;
    }

    @Override // defpackage.VD2
    public final long a() {
        long durationMillis;
        durationMillis = this.d.getDurationMillis();
        return durationMillis;
    }

    @Override // defpackage.VD2
    public final float b() {
        float interpolatedFraction;
        interpolatedFraction = this.d.getInterpolatedFraction();
        return interpolatedFraction;
    }

    @Override // defpackage.VD2
    public final void c(float f) {
        this.d.setFraction(f);
    }
}
