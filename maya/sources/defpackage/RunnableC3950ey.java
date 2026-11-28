package defpackage;

/* renamed from: ey, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC3950ey implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ C4201fy O;
    public final /* synthetic */ String P;

    public /* synthetic */ RunnableC3950ey(C4201fy c4201fy, String str, int i) {
        this.N = i;
        this.O = c4201fy;
        this.P = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.N) {
            case 0:
                this.O.b.onCameraAvailable(this.P);
                return;
            default:
                this.O.b.onCameraUnavailable(this.P);
                return;
        }
    }
}
