package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: gi, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4388gi implements Iterator, PA0 {
    public int N;
    public int O;
    public boolean P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;

    public C4388gi(int i) {
        this.N = i;
    }

    public final Object a(int i) {
        switch (this.Q) {
            case 0:
                return ((C5390ki) this.R).e(i);
            case 1:
                return ((C5390ki) this.R).i(i);
            default:
                return ((C5890mi) this.R).O[i];
        }
    }

    public final void b(int i) {
        switch (this.Q) {
            case 0:
                ((C5390ki) this.R).f(i);
                return;
            case 1:
                ((C5390ki) this.R).f(i);
                return;
            default:
                ((C5890mi) this.R).d(i);
                return;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.O < this.N;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object a = a(this.O);
        this.O++;
        this.P = true;
        return a;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.P) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i = this.O - 1;
        this.O = i;
        b(i);
        this.N--;
        this.P = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C4388gi(C5890mi c5890mi) {
        this(c5890mi.P);
        this.Q = 2;
        this.R = c5890mi;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C4388gi(C5390ki c5390ki, int i) {
        this(c5390ki.P);
        this.Q = i;
        switch (i) {
            case 1:
                this.R = c5390ki;
                this(c5390ki.P);
                return;
            default:
                this.R = c5390ki;
                return;
        }
    }
}
