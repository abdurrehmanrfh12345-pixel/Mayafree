package defpackage;

import java.util.Iterator;

/* renamed from: Ho2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0789Ho2 implements Iterator, PA0 {
    public final Iterator N;
    public final /* synthetic */ C0893Io2 O;

    public C0789Ho2(C0893Io2 c0893Io2) {
        this.O = c0893Io2;
        this.N = c0893Io2.a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.N.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.O.b.l(this.N.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
