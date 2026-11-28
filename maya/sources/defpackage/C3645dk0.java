package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* renamed from: dk0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3645dk0 implements Iterator, PA0 {
    public final /* synthetic */ int N = 0;
    public final C6221o12 O;
    public final int P;
    public int Q;
    public int R;

    public C3645dk0(C6221o12 c6221o12, int i, int i2) {
        this.O = c6221o12;
        this.P = i2;
        this.Q = i;
        this.R = c6221o12.T;
        if (c6221o12.S) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.N) {
            case 0:
                return this.Q < this.P;
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.N) {
            case 0:
                C6221o12 c6221o12 = this.O;
                int i = c6221o12.T;
                int i2 = this.R;
                if (i != i2) {
                    throw new ConcurrentModificationException();
                }
                int i3 = this.Q;
                this.Q = PZ2.i(i3, c6221o12.N) + i3;
                return new C6471p12(c6221o12, i3, i2);
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.N) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C3645dk0(C6221o12 c6221o12, int i, AbstractC3895ek0 abstractC3895ek0, C8499x9 c8499x9) {
        this.O = c6221o12;
        this.P = i;
        this.Q = c6221o12.T;
    }
}
