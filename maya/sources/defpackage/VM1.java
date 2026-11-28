package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class VM1 extends WM1 implements Iterator {
    public UM1 N;
    public boolean O = true;
    public final /* synthetic */ XM1 P;

    public VM1(XM1 xm1) {
        this.P = xm1;
    }

    @Override // defpackage.WM1
    public final void a(UM1 um1) {
        UM1 um12 = this.N;
        if (um1 == um12) {
            UM1 um13 = um12.Q;
            this.N = um13;
            this.O = um13 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.O) {
            return this.P.N != null;
        }
        UM1 um1 = this.N;
        return (um1 == null || um1.P == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.O) {
            this.O = false;
            this.N = this.P.N;
        } else {
            UM1 um1 = this.N;
            this.N = um1 != null ? um1.P : null;
        }
        return this.N;
    }
}
