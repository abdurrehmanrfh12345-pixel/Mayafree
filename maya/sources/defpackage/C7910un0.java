package defpackage;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* renamed from: un0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7910un0 implements ListIterator, PA0 {
    public final /* synthetic */ int N;
    public int O;
    public int P;
    public int Q;
    public final Object R;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7910un0(C8410wn0 c8410wn0, int i, int i2) {
        this(c8410wn0, (i2 & 1) != 0 ? 0 : i, 0, c8410wn0.Q);
        this.N = 0;
    }

    public void a() {
        int i;
        i = ((AbstractList) ((C5040jJ0) this.R)).modCount;
        if (i != this.Q) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        int i;
        switch (this.N) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                a();
                int i2 = this.O;
                this.O = i2 + 1;
                C5040jJ0 c5040jJ0 = (C5040jJ0) this.R;
                c5040jJ0.add(i2, obj);
                this.P = -1;
                i = ((AbstractList) c5040jJ0).modCount;
                this.Q = i;
                return;
            default:
                b();
                int i3 = this.O + 1;
                C6986r52 c6986r52 = (C6986r52) this.R;
                c6986r52.add(i3, obj);
                this.P = -1;
                this.O++;
                this.Q = c6986r52.i();
                return;
        }
    }

    public void b() {
        if (((C6986r52) this.R).i() != this.Q) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.N) {
            case 0:
                return this.O < this.Q;
            case 1:
                return this.O < ((C5040jJ0) this.R).P;
            default:
                return this.O < ((C6986r52) this.R).size() - 1;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.N) {
            case 0:
                return this.O > this.P;
            case 1:
                return this.O > 0;
            default:
                return this.O >= 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.N) {
            case 0:
                Object[] objArr = ((C8410wn0) this.R).N;
                int i = this.O;
                this.O = i + 1;
                return (AbstractC0112Bb1) objArr[i];
            case 1:
                a();
                int i2 = this.O;
                C5040jJ0 c5040jJ0 = (C5040jJ0) this.R;
                if (i2 >= c5040jJ0.P) {
                    throw new NoSuchElementException();
                }
                this.O = i2 + 1;
                this.P = i2;
                return c5040jJ0.N[c5040jJ0.O + i2];
            default:
                b();
                int i3 = this.O + 1;
                this.P = i3;
                C6986r52 c6986r52 = (C6986r52) this.R;
                AbstractC5567lP2.a(i3, c6986r52.size());
                Object obj = c6986r52.get(i3);
                this.O = i3;
                return obj;
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.N) {
            case 0:
                return this.O - this.P;
            case 1:
                return this.O;
            default:
                return this.O + 1;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.N) {
            case 0:
                Object[] objArr = ((C8410wn0) this.R).N;
                int i = this.O - 1;
                this.O = i;
                return (AbstractC0112Bb1) objArr[i];
            case 1:
                a();
                int i2 = this.O;
                if (i2 <= 0) {
                    throw new NoSuchElementException();
                }
                int i3 = i2 - 1;
                this.O = i3;
                this.P = i3;
                C5040jJ0 c5040jJ0 = (C5040jJ0) this.R;
                return c5040jJ0.N[c5040jJ0.O + i3];
            default:
                b();
                int i4 = this.O;
                C6986r52 c6986r52 = (C6986r52) this.R;
                AbstractC5567lP2.a(i4, c6986r52.size());
                int i5 = this.O;
                this.P = i5;
                this.O--;
                return c6986r52.get(i5);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.N) {
            case 0:
                return (this.O - this.P) - 1;
            case 1:
                return this.O - 1;
            default:
                return this.O;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i;
        switch (this.N) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                a();
                int i2 = this.P;
                if (i2 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
                }
                C5040jJ0 c5040jJ0 = (C5040jJ0) this.R;
                c5040jJ0.e(i2);
                this.O = this.P;
                this.P = -1;
                i = ((AbstractList) c5040jJ0).modCount;
                this.Q = i;
                return;
            default:
                b();
                int i3 = this.O;
                C6986r52 c6986r52 = (C6986r52) this.R;
                c6986r52.remove(i3);
                this.O--;
                this.P = -1;
                this.Q = c6986r52.i();
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.N) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                a();
                int i = this.P;
                if (i == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.".toString());
                }
                ((C5040jJ0) this.R).set(i, obj);
                return;
            default:
                b();
                int i2 = this.P;
                if (i2 < 0) {
                    throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()".toString());
                }
                C6986r52 c6986r52 = (C6986r52) this.R;
                c6986r52.set(i2, obj);
                this.Q = c6986r52.i();
                return;
        }
    }

    public C7910un0(C8410wn0 c8410wn0, int i, int i2, int i3) {
        this.N = 0;
        this.R = c8410wn0;
        this.O = i;
        this.P = i2;
        this.Q = i3;
    }

    public C7910un0(C6986r52 c6986r52, int i) {
        this.N = 2;
        this.R = c6986r52;
        this.O = i - 1;
        this.P = -1;
        this.Q = c6986r52.i();
    }

    public C7910un0(C5040jJ0 c5040jJ0, int i) {
        int i2;
        this.N = 1;
        this.R = c5040jJ0;
        this.O = i;
        this.P = -1;
        i2 = ((AbstractList) c5040jJ0).modCount;
        this.Q = i2;
    }
}
