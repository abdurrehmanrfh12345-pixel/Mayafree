package defpackage;

/* renamed from: Xs, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC2465Xs implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ C2673Zs O;

    public /* synthetic */ RunnableC2465Xs(C2673Zs c2673Zs, int i) {
        this.N = i;
        this.O = c2673Zs;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.N) {
            case 0:
                C2673Zs c2673Zs = this.O;
                c2673Zs.k.set(false);
                c2673Zs.g.f();
                synchronized (c2673Zs.e) {
                    c2673Zs.f = null;
                    c2673Zs.c.clear();
                }
                return;
            case 1:
                C2673Zs c2673Zs2 = this.O;
                c2673Zs2.getClass();
                try {
                    c2673Zs2.g.d();
                    if (c2673Zs2.k.getAndSet(true)) {
                        return;
                    }
                    c2673Zs2.b();
                    return;
                } catch (C4893ij e) {
                    throw new RuntimeException(e);
                }
            case 2:
                this.O.b();
                return;
            default:
                C2673Zs c2673Zs3 = this.O;
                c2673Zs3.k.set(false);
                c2673Zs3.g.e();
                synchronized (c2673Zs3.e) {
                    c2673Zs3.f = null;
                    c2673Zs3.c.clear();
                }
                return;
        }
    }
}
