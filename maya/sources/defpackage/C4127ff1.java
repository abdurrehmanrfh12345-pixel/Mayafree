package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: ff1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4127ff1 implements Iterator, PA0 {
    public int N = -1;
    public boolean O;
    public final /* synthetic */ C4378gf1 P;

    public C4127ff1(C4378gf1 c4378gf1) {
        this.P = c4378gf1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.N + 1 < this.P.W.g();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.O = true;
        C8494x72 c8494x72 = this.P.W;
        int i = this.N + 1;
        this.N = i;
        return (AbstractC3876ef1) c8494x72.h(i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.O) {
            throw new IllegalStateException("You must call next() before you can remove an element".toString());
        }
        C8494x72 c8494x72 = this.P.W;
        ((AbstractC3876ef1) c8494x72.h(this.N)).O = null;
        int i = this.N;
        Object[] objArr = c8494x72.P;
        Object obj = objArr[i];
        Object obj2 = AbstractC6817qP2.a;
        if (obj != obj2) {
            objArr[i] = obj2;
            c8494x72.N = true;
        }
        this.N = i - 1;
        this.O = false;
    }
}
