package defpackage;

/* renamed from: yf2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC8880yf2 implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ C9130zf2 O;

    public /* synthetic */ RunnableC8880yf2(C9130zf2 c9130zf2, int i) {
        this.N = i;
        this.O = c9130zf2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.N) {
            case 0:
                C9130zf2 c9130zf2 = this.O;
                c9130zf2.Q = null;
                c9130zf2.b();
                return;
            default:
                this.O.b();
                return;
        }
    }
}
