package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class MT implements TD1 {
    public final /* synthetic */ int N;
    public final TD1 O;
    public final TD1 P;
    public final TD1 Q;

    public MT(C2711a1 c2711a1, int i) {
        this.N = i;
        switch (i) {
            case 1:
                C1779Rc1 c1779Rc1 = AbstractC8292wJ2.a;
                C7562tO2 c7562tO2 = CJ2.c;
                this.O = c2711a1;
                this.P = c1779Rc1;
                this.Q = c7562tO2;
                return;
            default:
                C1310Mp0 c1310Mp0 = UP2.a;
                C2566Yr0 c2566Yr0 = WP2.a;
                this.O = c2711a1;
                this.P = c1310Mp0;
                this.Q = c2566Yr0;
                return;
        }
    }

    @Override // defpackage.TD1
    public final Object get() {
        switch (this.N) {
            case 0:
                return new LT((Context) this.O.get(), (C5182js2) this.P.get(), (C5182js2) this.Q.get());
            default:
                return new NO1(((Integer) this.Q.get()).intValue(), (Context) this.O.get(), (String) this.P.get());
        }
    }
}
