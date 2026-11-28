package defpackage;

import android.hardware.camera2.params.OutputConfiguration;

/* renamed from: Eo1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0476Eo1 extends C0372Do1 {
    @Override // defpackage.C0372Do1, defpackage.C0164Bo1
    public final Object c() {
        Object obj = this.a;
        AbstractC9082zT2.e(obj instanceof OutputConfiguration);
        return obj;
    }

    @Override // defpackage.C0372Do1, defpackage.C0164Bo1
    public final void f(long j) {
        ((OutputConfiguration) c()).setDynamicRangeProfile(j);
    }

    @Override // defpackage.C0164Bo1
    public final void h(long j) {
        if (j == -1) {
            return;
        }
        ((OutputConfiguration) c()).setStreamUseCase(j);
    }
}
