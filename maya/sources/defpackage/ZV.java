package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class ZV implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ C5373kd2 O;

    public /* synthetic */ ZV(C5373kd2 c5373kd2, int i) {
        this.N = i;
        this.O = c5373kd2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.N) {
            case 0:
                this.O.d();
                return;
            default:
                this.O.f.cancel(true);
                return;
        }
    }
}
