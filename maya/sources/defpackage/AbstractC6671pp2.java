package defpackage;

import java.util.Iterator;

/* renamed from: pp2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6671pp2 implements Iterator, PA0 {
    public Object[] N = C6421op2.e.d;
    public int O;
    public int P;

    public final void a(Object[] objArr, int i, int i2) {
        this.N = objArr;
        this.O = i;
        this.P = i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.P < this.O;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
