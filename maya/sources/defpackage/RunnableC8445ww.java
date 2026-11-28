package defpackage;

import java.util.concurrent.Executor;

/* renamed from: ww, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC8445ww implements Runnable {
    public final /* synthetic */ int N;
    public boolean O;
    public final Object P;
    public final Object Q;

    public RunnableC8445ww(BI0 bi0, EnumC5787mI0 enumC5787mI0) {
        this.N = 1;
        this.P = bi0;
        this.Q = enumC5787mI0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.N) {
            case 0:
                ((Executor) this.P).execute(new Q9(this, 7));
                return;
            default:
                if (this.O) {
                    return;
                }
                ((BI0) this.P).d((EnumC5787mI0) this.Q);
                this.O = true;
                return;
        }
    }

    public RunnableC8445ww(C8695xw c8695xw, Executor executor) {
        this.N = 0;
        this.Q = c8695xw;
        this.O = false;
        this.P = executor;
    }
}
