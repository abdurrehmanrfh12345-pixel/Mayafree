package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public final class WT1 implements Iterator, CS, PA0 {
    public int N;
    public Object O;
    public Iterator P;
    public CS Q;

    public final RuntimeException a() {
        int i = this.N;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.N);
    }

    public final void b(CS cs, Object obj) {
        this.O = obj;
        this.N = 3;
        this.Q = cs;
    }

    @Override // defpackage.CS
    public final InterfaceC5580lT h() {
        return F30.N;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            int i = this.N;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        return true;
                    }
                    if (i == 4) {
                        return false;
                    }
                    throw a();
                }
                if (this.P.hasNext()) {
                    this.N = 2;
                    return true;
                }
                this.P = null;
            }
            this.N = 5;
            CS cs = this.Q;
            this.Q = null;
            cs.k(C0589Fq2.a);
        }
    }

    @Override // defpackage.CS
    public final void k(Object obj) {
        LX2.c(obj);
        this.N = 4;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.N;
        if (i == 0 || i == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i == 2) {
            this.N = 1;
            return this.P.next();
        }
        if (i != 3) {
            throw a();
        }
        this.N = 0;
        Object obj = this.O;
        this.O = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
