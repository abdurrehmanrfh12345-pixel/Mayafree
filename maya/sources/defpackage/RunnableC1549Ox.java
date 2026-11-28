package defpackage;

/* renamed from: Ox, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1549Ox implements Runnable {
    public final /* synthetic */ int N = 1;
    public final /* synthetic */ CS O;
    public final /* synthetic */ InterfaceFutureC8790yJ0 P;

    public RunnableC1549Ox(RunnableC3508dC runnableC3508dC, SM1 sm1) {
        this.P = runnableC3508dC;
        this.O = sm1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EC1 ec1;
        Object rk1;
        switch (this.N) {
            case 0:
                try {
                    ec1 = (EC1) this.P.get();
                } catch (Throwable th) {
                    th.getMessage();
                    ec1 = null;
                }
                this.O.k(ec1);
                return;
            default:
                try {
                    rk1 = (EC1) this.P.get();
                } catch (Throwable th2) {
                    rk1 = new RK1(th2);
                }
                if (rk1 instanceof RK1) {
                    rk1 = null;
                }
                this.O.k(rk1);
                return;
        }
    }

    public RunnableC1549Ox(SM1 sm1, C5251k90 c5251k90, RunnableC3508dC runnableC3508dC) {
        this.O = sm1;
        this.P = runnableC3508dC;
    }
}
