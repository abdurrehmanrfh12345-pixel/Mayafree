package defpackage;

/* renamed from: iw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC4944iw implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ C6446ow O;

    public /* synthetic */ RunnableC4944iw(C6446ow c6446ow, int i) {
        this.N = i;
        this.O = c6446ow;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.N) {
            case 0:
                C6446ow c6446ow = this.O;
                c6446ow.a(c6446ow.Y.h);
                return;
            default:
                this.O.q();
                return;
        }
    }
}
