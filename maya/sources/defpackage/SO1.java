package defpackage;

import android.media.projection.MediaProjection;

/* loaded from: classes.dex */
public final class SO1 extends MediaProjection.Callback {
    public final /* synthetic */ XO a;

    public SO1(XO xo) {
        this.a = xo;
    }

    @Override // android.media.projection.MediaProjection.Callback
    public final void onStop() {
        this.a.m();
    }
}
