package defpackage;

import java.util.List;
import java.util.ListIterator;

/* renamed from: Ud1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2095Ud1 implements ListIterator, PA0 {
    public final List N;
    public int O;

    public C2095Ud1(int i, List list) {
        this.N = list;
        this.O = i;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        this.N.add(this.O, obj);
        this.O++;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.O < this.N.size();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.O > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i = this.O;
        this.O = i + 1;
        return this.N.get(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.O;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i = this.O - 1;
        this.O = i;
        return this.N.get(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.O - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i = this.O - 1;
        this.O = i;
        this.N.remove(i);
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        this.N.set(this.O, obj);
    }
}
