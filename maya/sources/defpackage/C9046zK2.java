package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: zK2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9046zK2 implements Iterator {
    public int N;
    public int O;
    public int P;
    public final /* synthetic */ UK2 Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ UK2 S;

    public C9046zK2(UK2 uk2, int i) {
        this.R = i;
        this.S = uk2;
        this.Q = uk2;
        this.N = uk2.R;
        this.O = uk2.isEmpty() ? -1 : 0;
        this.P = -1;
    }

    public final Object a(int i) {
        UK2 uk2 = this.S;
        switch (this.R) {
            case 0:
                Object obj = UK2.W;
                return uk2.b()[i];
            case 1:
                return new PK2(uk2, i);
            default:
                Object obj2 = UK2.W;
                return uk2.c()[i];
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.O >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        UK2 uk2 = this.Q;
        if (uk2.R != this.N) {
            throw new ConcurrentModificationException();
        }
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.O;
        this.P = i;
        Object a = a(i);
        int i2 = this.O + 1;
        if (i2 >= uk2.S) {
            i2 = -1;
        }
        this.O = i2;
        return a;
    }

    @Override // java.util.Iterator
    public final void remove() {
        UK2 uk2 = this.Q;
        if (uk2.R != this.N) {
            throw new ConcurrentModificationException();
        }
        RU2.i("no calls to next() since the last call to remove()", this.P >= 0);
        this.N += 32;
        uk2.remove(uk2.b()[this.P]);
        this.O--;
        this.P = -1;
    }
}
