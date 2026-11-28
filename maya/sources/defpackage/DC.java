package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public final class DC implements Iterator, PA0 {
    public final int N;
    public final int O;
    public boolean P;
    public int Q;

    public DC(char c, char c2, int i) {
        this.N = i;
        this.O = c2;
        boolean z = false;
        if (i <= 0 ? TX2.c(c, c2) >= 0 : TX2.c(c, c2) <= 0) {
            z = true;
        }
        this.P = z;
        this.Q = z ? c : c2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.P;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.Q;
        if (i != this.O) {
            this.Q = this.N + i;
        } else {
            if (!this.P) {
                throw new NoSuchElementException();
            }
            this.P = false;
        }
        return Character.valueOf((char) i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
