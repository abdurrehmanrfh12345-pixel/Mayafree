package defpackage;

import android.view.Choreographer;

/* renamed from: fD1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class ChoreographerFrameCallbackC4015fD1 implements Choreographer.FrameCallback {
    public final /* synthetic */ int N;
    public final /* synthetic */ Object O;

    public /* synthetic */ ChoreographerFrameCallbackC4015fD1(Object obj, int i) {
        this.N = i;
        this.O = obj;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        switch (this.N) {
            case 0:
                ((Runnable) this.O).run();
                return;
            case 1:
                ((Runnable) this.O).run();
                return;
            default:
                C6040nJ c6040nJ = (C6040nJ) this.O;
                c6040nJ.i0 = false;
                c6040nJ.invalidate();
                return;
        }
    }
}
