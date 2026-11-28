package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class R92 implements Iterator, PA0 {
    public final C7486t52 N;
    public final Iterator O;
    public int P;
    public Map.Entry Q;
    public Map.Entry R;
    public final /* synthetic */ int S;

    public R92(C7486t52 c7486t52, Iterator it, int i) {
        this.S = i;
        this.N = c7486t52;
        this.O = it;
        this.P = c7486t52.a().d;
        a();
    }

    public final void a() {
        this.Q = this.R;
        Iterator it = this.O;
        this.R = it.hasNext() ? (Map.Entry) it.next() : null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.R != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.S) {
            case 0:
                a();
                if (this.Q != null) {
                    return new Q92(this);
                }
                throw new IllegalStateException();
            case 1:
                Map.Entry entry = this.R;
                if (entry == null) {
                    throw new IllegalStateException();
                }
                a();
                return entry.getKey();
            default:
                Map.Entry entry2 = this.R;
                if (entry2 == null) {
                    throw new IllegalStateException();
                }
                a();
                return entry2.getValue();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        C7486t52 c7486t52 = this.N;
        if (c7486t52.a().d != this.P) {
            throw new ConcurrentModificationException();
        }
        Map.Entry entry = this.Q;
        if (entry == null) {
            throw new IllegalStateException();
        }
        c7486t52.remove(entry.getKey());
        this.Q = null;
        this.P = c7486t52.a().d;
    }
}
