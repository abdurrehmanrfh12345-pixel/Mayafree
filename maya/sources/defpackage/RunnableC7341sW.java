package defpackage;

/* renamed from: sW, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC7341sW implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ C7591tW O;

    public /* synthetic */ RunnableC7341sW(C7591tW c7591tW, int i) {
        this.N = i;
        this.O = c7591tW;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.N) {
            case 0:
                C7591tW.a(this.O);
                return;
            default:
                C7591tW.c(this.O);
                return;
        }
    }
}
