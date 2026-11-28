package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public final class MW implements Iterator, PA0 {
    public int N = -1;
    public int O;
    public int P;
    public C9204zy0 Q;
    public int R;
    public final /* synthetic */ NW S;

    public MW(NW nw) {
        this.S = nw;
        int l = BU2.l(nw.b, 0, nw.a.length());
        this.O = l;
        this.P = l;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
    
        if (r6 < r3) goto L9;
     */
    /* JADX WARN: Type inference failed for: r0v7, types: [zy0, xy0] */
    /* JADX WARN: Type inference failed for: r0v8, types: [zy0, xy0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        int i = this.P;
        if (i < 0) {
            this.N = 0;
            this.Q = null;
            return;
        }
        NW nw = this.S;
        int i2 = nw.c;
        if (i2 > 0) {
            int i3 = this.R + 1;
            this.R = i3;
        }
        if (i <= nw.a.length()) {
            C1727Qp1 c1727Qp1 = (C1727Qp1) nw.d.j(nw.a, Integer.valueOf(this.P));
            if (c1727Qp1 == null) {
                this.Q = new C8704xy0(this.O, AbstractC1564Pa2.G(nw.a), 1);
                this.P = -1;
            } else {
                int intValue = ((Number) c1727Qp1.N).intValue();
                int intValue2 = ((Number) c1727Qp1.O).intValue();
                this.Q = BU2.v(this.O, intValue);
                int i4 = intValue + intValue2;
                this.O = i4;
                this.P = i4 + (intValue2 == 0 ? 1 : 0);
            }
            this.N = 1;
        }
        this.Q = new C8704xy0(this.O, AbstractC1564Pa2.G(nw.a), 1);
        this.P = -1;
        this.N = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.N == -1) {
            a();
        }
        return this.N == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.N == -1) {
            a();
        }
        if (this.N == 0) {
            throw new NoSuchElementException();
        }
        C9204zy0 c9204zy0 = this.Q;
        this.Q = null;
        this.N = -1;
        return c9204zy0;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
