package defpackage;

/* renamed from: c61, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC3235c61 implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ C3486d61 O;

    public /* synthetic */ RunnableC3235c61(C3486d61 c3486d61, int i) {
        this.N = i;
        this.O = c3486d61;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.N) {
            case 0:
                this.O.c(null);
                return;
            default:
                this.O.hide();
                return;
        }
    }
}
