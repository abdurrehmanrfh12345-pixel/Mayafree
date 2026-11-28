package defpackage;

/* renamed from: cw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C3441cw implements InterfaceC2269Vv {
    public final /* synthetic */ int N;
    public final /* synthetic */ C4193fw O;

    public /* synthetic */ C3441cw(C4193fw c4193fw, int i) {
        this.N = i;
        this.O = c4193fw;
    }

    @Override // defpackage.InterfaceC2269Vv
    public final Object p(final C2165Uv c2165Uv) {
        switch (this.N) {
            case 0:
                final C4193fw c4193fw = this.O;
                c4193fw.getClass();
                final int i = 0;
                c4193fw.d.execute(new Runnable() { // from class: ew
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i) {
                            case 0:
                                c4193fw.b(c2165Uv);
                                return;
                            default:
                                c4193fw.b(c2165Uv);
                                return;
                        }
                    }
                });
                return "addCaptureRequestOptions";
            default:
                final C4193fw c4193fw2 = this.O;
                c4193fw2.getClass();
                final int i2 = 1;
                c4193fw2.d.execute(new Runnable() { // from class: ew
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i2) {
                            case 0:
                                c4193fw2.b(c2165Uv);
                                return;
                            default:
                                c4193fw2.b(c2165Uv);
                                return;
                        }
                    }
                });
                return "clearCaptureRequestOptions";
        }
    }
}
