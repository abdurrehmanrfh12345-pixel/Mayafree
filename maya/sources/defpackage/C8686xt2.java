package defpackage;

import java.util.Iterator;
import java.util.List;

/* renamed from: xt2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8686xt2 extends AbstractC0081At2 implements Iterable, PA0 {
    public final String N;
    public final float O;
    public final float P;
    public final float Q;
    public final float R;
    public final float S;
    public final float T;
    public final float U;
    public final List V;
    public final List W;

    public C8686xt2(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List list, List list2) {
        this.N = str;
        this.O = f;
        this.P = f2;
        this.Q = f3;
        this.R = f4;
        this.S = f5;
        this.T = f6;
        this.U = f7;
        this.V = list;
        this.W = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof C8686xt2)) {
            C8686xt2 c8686xt2 = (C8686xt2) obj;
            return TX2.b(this.N, c8686xt2.N) && this.O == c8686xt2.O && this.P == c8686xt2.P && this.Q == c8686xt2.Q && this.R == c8686xt2.R && this.S == c8686xt2.S && this.T == c8686xt2.T && this.U == c8686xt2.U && TX2.b(this.V, c8686xt2.V) && TX2.b(this.W, c8686xt2.W);
        }
        return false;
    }

    public final int hashCode() {
        return this.W.hashCode() + AbstractC8232w42.d(this.V, AbstractC3830eU.g(this.U, AbstractC3830eU.g(this.T, AbstractC3830eU.g(this.S, AbstractC3830eU.g(this.R, AbstractC3830eU.g(this.Q, AbstractC3830eU.g(this.P, AbstractC3830eU.g(this.O, this.N.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C4934it1(this);
    }
}
