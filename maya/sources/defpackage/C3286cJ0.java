package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: cJ0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C3286cJ0 implements Iterator {
    public C3787eJ0 N;
    public C3787eJ0 O = null;
    public int P;
    public final /* synthetic */ C4038fJ0 Q;
    public final /* synthetic */ int R;

    public C3286cJ0(C4038fJ0 c4038fJ0, int i) {
        this.R = i;
        this.Q = c4038fJ0;
        this.N = c4038fJ0.R.Q;
        this.P = c4038fJ0.Q;
    }

    public final Object a() {
        return b();
    }

    public final C3787eJ0 b() {
        C3787eJ0 c3787eJ0 = this.N;
        C4038fJ0 c4038fJ0 = this.Q;
        if (c3787eJ0 == c4038fJ0.R) {
            throw new NoSuchElementException();
        }
        if (c4038fJ0.Q != this.P) {
            throw new ConcurrentModificationException();
        }
        this.N = c3787eJ0.Q;
        this.O = c3787eJ0;
        return c3787eJ0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.N != this.Q.R;
    }

    @Override // java.util.Iterator
    public Object next() {
        switch (this.R) {
            case 1:
                return b().S;
            default:
                return a();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        C3787eJ0 c3787eJ0 = this.O;
        if (c3787eJ0 == null) {
            throw new IllegalStateException();
        }
        C4038fJ0 c4038fJ0 = this.Q;
        c4038fJ0.c(c3787eJ0, true);
        this.O = null;
        this.P = c4038fJ0.Q;
    }
}
