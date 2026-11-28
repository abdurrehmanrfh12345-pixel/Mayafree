package defpackage;

/* renamed from: Zl1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC2647Zl1 implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ C3403cm1 O;

    public /* synthetic */ RunnableC2647Zl1(C3403cm1 c3403cm1, int i) {
        this.N = i;
        this.O = c3403cm1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.N) {
            case 0:
                this.O.g(2, "the key is empty or has whitespace in it");
                return;
            case 1:
                C3403cm1 c3403cm1 = this.O;
                if (c3403cm1.q) {
                    return;
                }
                c3403cm1.e.a();
                return;
            default:
                C3403cm1 c3403cm12 = this.O;
                if (c3403cm12.q || c3403cm12.r) {
                    return;
                }
                c3403cm12.e.d("");
                return;
        }
    }
}
