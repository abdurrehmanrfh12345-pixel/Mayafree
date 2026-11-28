package defpackage;

/* renamed from: ej, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC3890ej implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ boolean O;
    public final /* synthetic */ Object P;

    public /* synthetic */ RunnableC3890ej(Object obj, boolean z, int i) {
        this.N = i;
        this.P = obj;
        this.O = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.N) {
            case 0:
                EF1 ef1 = (EF1) ((C6527pF2) this.P).P;
                boolean z = ef1.S;
                boolean z2 = this.O;
                if (z != z2) {
                    ef1.S = z2;
                    ef1.F();
                    return;
                }
                return;
            case 1:
                C4392gj c4392gj = (C4392gj) ((CP) this.P).O;
                c4392gj.q = this.O;
                if (c4392gj.g == 2) {
                    c4392gj.a();
                    return;
                }
                return;
            case 2:
                C4193fw c4193fw = (C4193fw) this.P;
                boolean z3 = c4193fw.a;
                boolean z4 = this.O;
                if (z3 == z4) {
                    return;
                }
                c4193fw.a = z4;
                if (!z4) {
                    C2165Uv c2165Uv = c4193fw.g;
                    if (c2165Uv != null) {
                        c2165Uv.c(new Exception("The camera control has became inactive."));
                        c4193fw.g = null;
                        return;
                    }
                    return;
                }
                if (c4193fw.b) {
                    C6446ow c6446ow = c4193fw.c;
                    c6446ow.getClass();
                    c6446ow.O.execute(new RunnableC4944iw(c6446ow, 1));
                    c4193fw.b = false;
                    return;
                }
                return;
            default:
                C8945yw c8945yw = (C8945yw) this.P;
                boolean z5 = this.O;
                c8945yw.j0 = z5;
                if (z5 && c8945yw.m0 == 2) {
                    c8945yw.G(false);
                    return;
                }
                return;
        }
    }
}
