package defpackage;

import android.view.Choreographer;
import java.util.List;

/* renamed from: rc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ChoreographerFrameCallbackC7115rc implements Choreographer.FrameCallback, Runnable {
    public final /* synthetic */ C7365sc N;

    public ChoreographerFrameCallbackC7115rc(C7365sc c7365sc) {
        this.N = c7365sc;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.N.P.removeCallbacks(this);
        C7365sc.v0(this.N);
        C7365sc c7365sc = this.N;
        synchronized (c7365sc.Q) {
            if (c7365sc.V) {
                c7365sc.V = false;
                List list = c7365sc.S;
                c7365sc.S = c7365sc.T;
                c7365sc.T = list;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ((Choreographer.FrameCallback) list.get(i)).doFrame(j);
                }
                list.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        C7365sc.v0(this.N);
        C7365sc c7365sc = this.N;
        synchronized (c7365sc.Q) {
            if (c7365sc.S.isEmpty()) {
                c7365sc.O.removeFrameCallback(this);
                c7365sc.V = false;
            }
        }
    }
}
