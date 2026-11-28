package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class TM1 extends WM1 implements Iterator {
    public UM1 N;
    public UM1 O;
    public final /* synthetic */ int P;

    public TM1(UM1 um1, UM1 um12, int i) {
        this.P = i;
        this.N = um12;
        this.O = um1;
    }

    @Override // defpackage.WM1
    public final void a(UM1 um1) {
        UM1 um12 = null;
        if (this.N == um1 && um1 == this.O) {
            this.O = null;
            this.N = null;
        }
        UM1 um13 = this.N;
        if (um13 == um1) {
            this.N = b(um13);
        }
        UM1 um14 = this.O;
        if (um14 == um1) {
            UM1 um15 = this.N;
            if (um14 != um15 && um15 != null) {
                um12 = c(um14);
            }
            this.O = um12;
        }
    }

    public final UM1 b(UM1 um1) {
        switch (this.P) {
            case 0:
                return um1.Q;
            default:
                return um1.P;
        }
    }

    public final UM1 c(UM1 um1) {
        switch (this.P) {
            case 0:
                return um1.P;
            default:
                return um1.Q;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.O != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        UM1 um1 = this.O;
        UM1 um12 = this.N;
        this.O = (um1 == um12 || um12 == null) ? null : c(um1);
        return um1;
    }
}
