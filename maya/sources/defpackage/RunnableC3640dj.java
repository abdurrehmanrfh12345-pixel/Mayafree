package defpackage;

/* renamed from: dj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC3640dj implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ C4392gj O;
    public final /* synthetic */ boolean P;

    public /* synthetic */ RunnableC3640dj(C4392gj c4392gj, boolean z, int i) {
        this.N = i;
        this.O = c4392gj;
        this.P = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.N) {
            case 0:
                C4392gj c4392gj = this.O;
                int C = AbstractC8195vw.C(c4392gj.g);
                if (C != 0) {
                    if (C == 2) {
                        throw new AssertionError("AudioSource is released");
                    }
                    return;
                }
                c4392gj.b.set(null);
                c4392gj.c.set(false);
                c4392gj.g = 2;
                c4392gj.a.execute(new RunnableC3640dj(c4392gj, this.P, 1));
                c4392gj.d();
                return;
            default:
                C4392gj c4392gj2 = this.O;
                int C2 = AbstractC8195vw.C(c4392gj2.g);
                if (C2 != 0 && C2 != 1) {
                    if (C2 == 2) {
                        throw new AssertionError("AudioSource is released");
                    }
                    return;
                }
                boolean z = c4392gj2.r;
                boolean z2 = this.P;
                if (z == z2) {
                    return;
                }
                c4392gj2.r = z2;
                if (c4392gj2.g == 2) {
                    c4392gj2.a();
                    return;
                }
                return;
        }
    }
}
