package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: a0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC2706a0 implements Iterator, PA0 {
    public int N = 2;
    public Object O;

    public abstract void a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.N;
        if (i == 4) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int C = AbstractC8195vw.C(i);
        if (C == 0) {
            return true;
        }
        if (C != 2) {
            this.N = 4;
            a();
            if (this.N == 1) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.N = 2;
        return this.O;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
