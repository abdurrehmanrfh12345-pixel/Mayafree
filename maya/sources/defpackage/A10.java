package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public final class A10 implements Iterator, PA0 {
    public final /* synthetic */ int N = 0;
    public final Iterator O;
    public int P;

    public A10(Iterator it) {
        this.O = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Iterator it;
        switch (this.N) {
            case 0:
                break;
            case 1:
                return this.O.hasNext();
            default:
                return this.P > 0 && this.O.hasNext();
        }
        while (true) {
            int i = this.P;
            it = this.O;
            if (i > 0 && it.hasNext()) {
                it.next();
                this.P--;
            }
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Iterator it;
        switch (this.N) {
            case 0:
                break;
            case 1:
                int i = this.P;
                this.P = i + 1;
                if (i >= 0) {
                    return new C8946yw0(i, this.O.next());
                }
                TK.s();
                throw null;
            default:
                int i2 = this.P;
                if (i2 == 0) {
                    throw new NoSuchElementException();
                }
                this.P = i2 - 1;
                return this.O.next();
        }
        while (true) {
            int i3 = this.P;
            it = this.O;
            if (i3 > 0 && it.hasNext()) {
                it.next();
                this.P--;
            }
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.N) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public A10(B10 b10, byte b) {
        this.P = b10.c;
        this.O = b10.b.iterator();
    }

    public A10(B10 b10) {
        this.O = b10.b.iterator();
        this.P = b10.c;
    }
}
