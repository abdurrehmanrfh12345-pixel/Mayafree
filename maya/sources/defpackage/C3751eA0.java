package defpackage;

/* renamed from: eA0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C3751eA0 extends AbstractC2749aA0 {
    public final /* synthetic */ int R;
    public final NR1 S;
    public final /* synthetic */ C5004jA0 T;

    public /* synthetic */ C3751eA0(C5004jA0 c5004jA0, NR1 nr1, int i) {
        this.R = i;
        this.T = c5004jA0;
        this.S = nr1;
    }

    @Override // defpackage.InterfaceC2074Ty0
    public final void b(Throwable th) {
        switch (this.R) {
            case 0:
                C5004jA0 c5004jA0 = this.T;
                Object X = c5004jA0.X();
                if (!(X instanceof RL)) {
                    X = WJ2.c(X);
                }
                ((MR1) this.S).h(c5004jA0, X);
                return;
            default:
                ((MR1) this.S).h(this.T, C0589Fq2.a);
                return;
        }
    }
}
