package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* renamed from: Oh0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1486Oh0 implements Iterator, PA0 {
    public final /* synthetic */ int N;
    public int O;
    public Object P;
    public final Object Q;

    public C1486Oh0(Object obj, Map map) {
        this.N = 2;
        this.P = obj;
        this.Q = map;
    }

    public void a() {
        int i = this.O;
        C1590Ph0 c1590Ph0 = (C1590Ph0) this.Q;
        Object a = i == -2 ? ((InterfaceC0439Ef0) c1590Ph0.b).a() : ((InterfaceC0543Ff0) c1590Ph0.c).l(this.P);
        this.P = a;
        this.O = a == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        C0737Hb2 c0737Hb2;
        Iterator it;
        switch (this.N) {
            case 0:
                if (this.O < 0) {
                    a();
                }
                return this.O == 1;
            case 1:
                return ((WT1) this.P).hasNext();
            case 2:
                return this.O < ((Map) this.Q).size();
        }
        while (true) {
            int i = this.O;
            c0737Hb2 = (C0737Hb2) this.Q;
            int i2 = c0737Hb2.b;
            it = (Iterator) this.P;
            if (i < i2 && it.hasNext()) {
                it.next();
                this.O++;
            }
        }
        return this.O < c0737Hb2.c && it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        C0737Hb2 c0737Hb2;
        Iterator it;
        switch (this.N) {
            case 0:
                if (this.O < 0) {
                    a();
                }
                if (this.O == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.P;
                this.O = -1;
                return obj;
            case 1:
                return ((WT1) this.P).next();
            case 2:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object obj2 = this.P;
                this.O++;
                Object obj3 = ((Map) this.Q).get(obj2);
                if (obj3 != null) {
                    this.P = ((C4289gJ0) obj3).b;
                    return obj2;
                }
                throw new ConcurrentModificationException("Hash code of an element (" + obj2 + ") has changed after it was added to the persistent set.");
        }
        while (true) {
            int i = this.O;
            c0737Hb2 = (C0737Hb2) this.Q;
            int i2 = c0737Hb2.b;
            it = (Iterator) this.P;
            if (i < i2 && it.hasNext()) {
                it.next();
                this.O++;
            }
        }
        int i3 = this.O;
        if (i3 >= c0737Hb2.c) {
            throw new NoSuchElementException();
        }
        this.O = i3 + 1;
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.N) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                int i = this.O;
                if (i != -1) {
                    ((C1056Kd1) this.Q).k(i);
                    this.O = -1;
                    return;
                }
                return;
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C1486Oh0(C0737Hb2 c0737Hb2) {
        this.N = 3;
        this.Q = c0737Hb2;
        this.P = c0737Hb2.a.iterator();
    }

    public C1486Oh0(C1590Ph0 c1590Ph0) {
        this.N = 0;
        this.Q = c1590Ph0;
        this.O = -2;
    }

    public C1486Oh0(C1056Kd1 c1056Kd1) {
        this.N = 1;
        this.Q = c1056Kd1;
        this.O = -1;
        this.P = YT1.c(new C0848Id1(c1056Kd1, this, null));
    }
}
