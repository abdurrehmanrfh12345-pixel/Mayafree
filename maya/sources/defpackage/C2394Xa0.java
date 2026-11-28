package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: Xa0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C2394Xa0 implements Iterator, PA0 {
    public final Iterator O;
    public Object Q;
    public final /* synthetic */ VT1 R;
    public final /* synthetic */ int N = 1;
    public int P = -1;

    public C2394Xa0(C2498Ya0 c2498Ya0) {
        this.R = c2498Ya0;
        this.O = c2498Ya0.a.iterator();
    }

    public void a() {
        Object next;
        C2498Ya0 c2498Ya0;
        do {
            Iterator it = this.O;
            if (!it.hasNext()) {
                this.P = 0;
                return;
            } else {
                next = it.next();
                c2498Ya0 = (C2498Ya0) this.R;
            }
        } while (((Boolean) c2498Ya0.c.l(next)).booleanValue() != c2498Ya0.b);
        this.Q = next;
        this.P = 1;
    }

    public void b() {
        Iterator it = this.O;
        if (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) ((InterfaceC0543Ff0) ((C1590Ph0) this.R).c).l(next)).booleanValue()) {
                this.P = 1;
                this.Q = next;
                return;
            }
        }
        this.P = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.N) {
            case 0:
                if (this.P == -1) {
                    a();
                }
                return this.P == 1;
            default:
                if (this.P == -1) {
                    b();
                }
                return this.P == 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.N) {
            case 0:
                if (this.P == -1) {
                    a();
                }
                if (this.P == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.Q;
                this.Q = null;
                this.P = -1;
                return obj;
            default:
                if (this.P == -1) {
                    b();
                }
                if (this.P == 0) {
                    throw new NoSuchElementException();
                }
                Object obj2 = this.Q;
                this.Q = null;
                this.P = -1;
                return obj2;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.N) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C2394Xa0(C1590Ph0 c1590Ph0) {
        this.R = c1590Ph0;
        this.O = ((VT1) c1590Ph0.b).iterator();
    }
}
