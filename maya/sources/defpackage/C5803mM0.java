package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: mM0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C5803mM0 implements Iterator, PA0 {
    public final long N;
    public final long O;
    public boolean P;
    public long Q;

    public C5803mM0(long j, long j2, long j3) {
        this.N = j3;
        this.O = j2;
        boolean z = false;
        if (j3 <= 0 ? j >= j2 : j <= j2) {
            z = true;
        }
        this.P = z;
        this.Q = z ? j : j2;
    }

    public final long a() {
        long j = this.Q;
        if (j != this.O) {
            this.Q = this.N + j;
        } else {
            if (!this.P) {
                throw new NoSuchElementException();
            }
            this.P = false;
        }
        return j;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.P;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Long.valueOf(a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
