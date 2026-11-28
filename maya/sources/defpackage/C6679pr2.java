package defpackage;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: pr2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6679pr2 extends AbstractList implements TF0, RandomAccess {
    public final TF0 N;

    public C6679pr2(TF0 tf0) {
        this.N = tf0;
    }

    @Override // defpackage.TF0
    public final void c(C2573Yt c2573Yt) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return (String) this.N.get(i);
    }

    @Override // defpackage.TF0
    public final Object getRaw(int i) {
        return this.N.getRaw(i);
    }

    @Override // defpackage.TF0
    public final List getUnderlyingElements() {
        return this.N.getUnderlyingElements();
    }

    @Override // defpackage.TF0
    public final TF0 getUnmodifiableView() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new C6429or2(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        return new C6179nr2(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.N.size();
    }
}
