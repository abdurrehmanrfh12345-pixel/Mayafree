package defpackage;

/* renamed from: Sc2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1884Sc2 implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ C2300Wc2 O;

    public /* synthetic */ RunnableC1884Sc2(C2300Wc2 c2300Wc2, int i) {
        this.N = i;
        this.O = c2300Wc2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.N) {
            case 0:
                C2300Wc2 c2300Wc2 = this.O;
                c2300Wc2.getClass();
                AbstractC7102rY2.n().execute(new RunnableC1884Sc2(c2300Wc2, 2));
                return;
            case 1:
                this.O.d();
                return;
            default:
                C2300Wc2 c2300Wc22 = this.O;
                if (c2300Wc22.o) {
                    return;
                }
                c2300Wc22.e();
                return;
        }
    }
}
