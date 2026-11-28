package defpackage;

/* loaded from: classes2.dex */
public final class DY extends AbstractC2749aA0 {
    public final /* synthetic */ int R;
    public final Object S;

    public /* synthetic */ DY(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // defpackage.InterfaceC2074Ty0
    public final void b(Throwable th) {
        switch (this.R) {
            case 0:
                ((BY) this.S).a();
                return;
            case 1:
                ((InterfaceC2074Ty0) this.S).b(th);
                return;
            case 2:
                C5004jA0 c5004jA0 = this.Q;
                if (c5004jA0 == null) {
                    c5004jA0 = null;
                }
                Object X = c5004jA0.X();
                boolean z = X instanceof RL;
                C1865Ry c1865Ry = (C1865Ry) this.S;
                if (z) {
                    c1865Ry.k(new RK1(((RL) X).a));
                    return;
                } else {
                    c1865Ry.k(WJ2.c(X));
                    return;
                }
            default:
                ((CS) this.S).k(C0589Fq2.a);
                return;
        }
    }
}
