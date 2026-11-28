package defpackage;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public class RJ2 implements Iterator {
    public final /* synthetic */ int N = 0;
    public final Iterator O;
    public Object P;
    public final /* synthetic */ Object Q;

    public RJ2(XJ2 xj2, Iterator it) {
        this.O = it;
        this.Q = xj2;
    }

    public void a() {
        C5046jK2 c5046jK2 = (C5046jK2) this.Q;
        c5046jK2.e();
        if (c5046jK2.O != ((Collection) this.P)) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.N) {
            case 0:
                return this.O.hasNext();
            case 1:
                return this.O.hasNext();
            default:
                a();
                return this.O.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.N) {
            case 0:
                Map.Entry entry = (Map.Entry) this.O.next();
                this.P = (Collection) entry.getValue();
                Object key = entry.getKey();
                Collection collection = (Collection) entry.getValue();
                C8046vK2 c8046vK2 = ((TJ2) this.Q).Q;
                c8046vK2.getClass();
                List list = (List) collection;
                return new C3797eL2(key, list instanceof RandomAccess ? new C5046jK2(c8046vK2, key, list, null) : new C5046jK2(c8046vK2, key, list, null));
            case 1:
                Map.Entry entry2 = (Map.Entry) this.O.next();
                this.P = entry2;
                return entry2.getKey();
            default:
                a();
                return this.O.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.N) {
            case 0:
                RU2.i("no calls to next() since the last call to remove()", ((Collection) this.P) != null);
                this.O.remove();
                ((TJ2) this.Q).Q.Q -= ((Collection) this.P).size();
                ((Collection) this.P).clear();
                this.P = null;
                return;
            case 1:
                RU2.i("no calls to next() since the last call to remove()", ((Map.Entry) this.P) != null);
                Collection collection = (Collection) ((Map.Entry) this.P).getValue();
                this.O.remove();
                ((XJ2) this.Q).O.Q -= collection.size();
                collection.clear();
                this.P = null;
                return;
            default:
                this.O.remove();
                C5046jK2 c5046jK2 = (C5046jK2) this.Q;
                C8046vK2 c8046vK2 = c5046jK2.R;
                c8046vK2.Q--;
                c5046jK2.f();
                return;
        }
    }

    public RJ2(C5046jK2 c5046jK2, ListIterator listIterator) {
        this.Q = c5046jK2;
        this.P = c5046jK2.O;
        this.O = listIterator;
    }

    public RJ2(TJ2 tj2) {
        this.Q = tj2;
        this.O = tj2.P.entrySet().iterator();
    }

    public RJ2(C5046jK2 c5046jK2) {
        Iterator it;
        this.Q = c5046jK2;
        Collection collection = c5046jK2.O;
        this.P = collection;
        if (collection instanceof List) {
            it = ((List) collection).listIterator();
        } else {
            it = collection.iterator();
        }
        this.O = it;
    }
}
