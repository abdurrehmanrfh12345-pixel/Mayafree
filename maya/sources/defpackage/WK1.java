package defpackage;

import java.util.List;
import java.util.ListIterator;

/* loaded from: classes2.dex */
public final class WK1 implements ListIterator, PA0 {
    public final /* synthetic */ int N = 2;
    public final Object O;
    public final /* synthetic */ Object P;

    public WK1(C3076bT0 c3076bT0, int i) {
        this.P = c3076bT0;
        this.O = ((List) c3076bT0.O).listIterator(SK.B(i, c3076bT0));
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.N) {
            case 0:
                ListIterator listIterator = (ListIterator) this.O;
                listIterator.add(obj);
                listIterator.previous();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator".toString());
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.N) {
            case 0:
                return ((ListIterator) this.O).hasPrevious();
            case 1:
                return ((ListIterator) this.O).hasPrevious();
            default:
                return ((SG1) this.O).N < ((C0529Fb2) this.P).Q - 1;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.N) {
            case 0:
                return ((ListIterator) this.O).hasNext();
            case 1:
                return ((ListIterator) this.O).hasNext();
            default:
                return ((SG1) this.O).N >= 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.N) {
            case 0:
                return ((ListIterator) this.O).previous();
            case 1:
                return ((ListIterator) this.O).previous();
            default:
                SG1 sg1 = (SG1) this.O;
                int i = sg1.N + 1;
                C0529Fb2 c0529Fb2 = (C0529Fb2) this.P;
                AbstractC5567lP2.a(i, c0529Fb2.Q);
                sg1.N = i;
                return c0529Fb2.get(i);
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.N) {
            case 0:
                return TK.l((XK1) this.P) - ((ListIterator) this.O).previousIndex();
            case 1:
                return TK.l((C3076bT0) this.P) - ((ListIterator) this.O).previousIndex();
            default:
                return ((SG1) this.O).N + 1;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.N) {
            case 0:
                return ((ListIterator) this.O).next();
            case 1:
                return ((ListIterator) this.O).next();
            default:
                SG1 sg1 = (SG1) this.O;
                int i = sg1.N;
                C0529Fb2 c0529Fb2 = (C0529Fb2) this.P;
                AbstractC5567lP2.a(i, c0529Fb2.Q);
                sg1.N = i - 1;
                return c0529Fb2.get(i);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.N) {
            case 0:
                return TK.l((XK1) this.P) - ((ListIterator) this.O).nextIndex();
            case 1:
                return TK.l((C3076bT0) this.P) - ((ListIterator) this.O).nextIndex();
            default:
                return ((SG1) this.O).N;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.N) {
            case 0:
                ((ListIterator) this.O).remove();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator".toString());
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.N) {
            case 0:
                ((ListIterator) this.O).set(obj);
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator".toString());
        }
    }

    public WK1(XK1 xk1, int i) {
        this.P = xk1;
        this.O = xk1.N.listIterator(SK.B(i, xk1));
    }

    public WK1(SG1 sg1, C0529Fb2 c0529Fb2) {
        this.O = sg1;
        this.P = c0529Fb2;
    }
}
