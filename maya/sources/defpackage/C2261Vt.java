package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: Vt, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2261Vt implements Iterator {
    public int N = 0;
    public final int O;
    public final /* synthetic */ C2573Yt P;

    public C2261Vt(C2573Yt c2573Yt) {
        this.P = c2573Yt;
        this.O = c2573Yt.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.N < this.O;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.N;
        if (i >= this.O) {
            throw new NoSuchElementException();
        }
        this.N = i + 1;
        return Byte.valueOf(this.P.i(i));
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
