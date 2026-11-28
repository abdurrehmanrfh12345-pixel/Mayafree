package defpackage;

import android.view.Choreographer;

/* renamed from: tc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ChoreographerFrameCallbackC7615tc implements Choreographer.FrameCallback {
    public final /* synthetic */ InterfaceC1761Qy N;
    public final /* synthetic */ InterfaceC0543Ff0 O;

    public ChoreographerFrameCallbackC7615tc(C1865Ry c1865Ry, C7865uc c7865uc, InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.N = c1865Ry;
        this.O = interfaceC0543Ff0;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        Object rk1;
        try {
            rk1 = this.O.l(Long.valueOf(j));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        this.N.k(rk1);
    }
}
