package defpackage;

import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;
import java.util.List;

/* renamed from: sc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7365sc extends AbstractC5830mT {
    public static final C0021Ae2 Y = new C0021Ae2(C7711u.j0);
    public static final C6866qc Z = new C6866qc(0);
    public final Choreographer O;
    public final Handler P;
    public boolean U;
    public boolean V;
    public final C7865uc X;
    public final Object Q = new Object();
    public final C3886ei R = new C3886ei();
    public List S = new ArrayList();
    public List T = new ArrayList();
    public final ChoreographerFrameCallbackC7115rc W = new ChoreographerFrameCallbackC7115rc(this);

    public C7365sc(Choreographer choreographer, Handler handler) {
        this.O = choreographer;
        this.P = handler;
        this.X = new C7865uc(choreographer, this);
    }

    public static final void v0(C7365sc c7365sc) {
        Runnable runnable;
        boolean z;
        do {
            synchronized (c7365sc.Q) {
                C3886ei c3886ei = c7365sc.R;
                runnable = (Runnable) (c3886ei.isEmpty() ? null : c3886ei.o());
            }
            while (runnable != null) {
                runnable.run();
                synchronized (c7365sc.Q) {
                    C3886ei c3886ei2 = c7365sc.R;
                    runnable = (Runnable) (c3886ei2.isEmpty() ? null : c3886ei2.o());
                }
            }
            synchronized (c7365sc.Q) {
                if (c7365sc.R.isEmpty()) {
                    z = false;
                    c7365sc.U = false;
                } else {
                    z = true;
                }
            }
        } while (z);
    }

    @Override // defpackage.AbstractC5830mT
    public final void s0(InterfaceC5580lT interfaceC5580lT, Runnable runnable) {
        synchronized (this.Q) {
            this.R.h(runnable);
            if (!this.U) {
                this.U = true;
                this.P.post(this.W);
                if (!this.V) {
                    this.V = true;
                    this.O.postFrameCallback(this.W);
                }
            }
        }
    }
}
