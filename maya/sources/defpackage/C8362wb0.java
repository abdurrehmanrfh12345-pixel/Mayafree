package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: wb0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C8362wb0 implements Iterator, PA0 {
    public final Iterator N;
    public Iterator O;
    public final /* synthetic */ C8612xb0 P;

    public C8362wb0(C8612xb0 c8612xb0) {
        this.P = c8612xb0;
        this.N = c8612xb0.a.iterator();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0038, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        Iterator it = this.O;
        if (it != null && !it.hasNext()) {
            this.O = null;
        }
        while (true) {
            if (this.O != null) {
                break;
            }
            Iterator it2 = this.N;
            if (!it2.hasNext()) {
                return false;
            }
            Object next = it2.next();
            C8612xb0 c8612xb0 = this.P;
            Iterator it3 = (Iterator) c8612xb0.c.l(c8612xb0.b.l(next));
            if (it3.hasNext()) {
                this.O = it3;
                break;
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return a();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (a()) {
            return this.O.next();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
