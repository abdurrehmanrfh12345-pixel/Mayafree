package defpackage;

import java.util.Iterator;
import java.util.Map;

/* renamed from: or2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6429or2 implements Iterator {
    public final /* synthetic */ int N;
    public final Iterator O;

    public C6429or2(Iterator it, int i) {
        this.N = i;
        switch (i) {
            case 2:
                this.O = it;
                return;
            default:
                it.getClass();
                this.O = it;
                return;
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
                return this.O.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.N) {
            case 0:
                return (String) this.O.next();
            case 1:
                return ((Map.Entry) this.O.next()).getValue();
            default:
                Map.Entry entry = (Map.Entry) this.O.next();
                entry.getValue();
                return entry;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.N) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                this.O.remove();
                return;
            default:
                this.O.remove();
                return;
        }
    }

    public C6429or2(C6679pr2 c6679pr2) {
        this.N = 0;
        this.O = c6679pr2.N.iterator();
    }
}
