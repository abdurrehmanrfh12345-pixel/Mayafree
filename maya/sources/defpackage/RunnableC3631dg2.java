package defpackage;

/* renamed from: dg2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC3631dg2 implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ C4634hg2 O;

    public /* synthetic */ RunnableC3631dg2(C4634hg2 c4634hg2, int i) {
        this.N = i;
        this.O = c4634hg2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.N) {
            case 0:
                C4634hg2 c4634hg2 = this.O;
                c4634hg2.c.clear();
                c4634hg2.a();
                return;
            default:
                C4634hg2 c4634hg22 = this.O;
                if (c4634hg22.c.isEmpty()) {
                    c4634hg22.a();
                    return;
                }
                return;
        }
    }
}
