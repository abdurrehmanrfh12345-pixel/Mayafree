package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: We1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2307We1 {
    public final ReentrantLock a = new ReentrantLock(true);
    public final M92 b;
    public final M92 c;
    public boolean d;
    public final ME1 e;
    public final ME1 f;
    public final AbstractC0024Af1 g;
    public final /* synthetic */ C5129jf1 h;

    public C2307We1(C5129jf1 c5129jf1, AbstractC0024Af1 abstractC0024Af1) {
        this.h = c5129jf1;
        M92 b = AbstractC8066vP2.b(H30.N);
        this.b = b;
        M92 b2 = AbstractC8066vP2.b(M30.N);
        this.c = b2;
        this.e = new ME1(b);
        this.f = new ME1(b2);
        this.g = abstractC0024Af1;
    }

    public final void a(C1995Te1 c1995Te1) {
        ReentrantLock reentrantLock = this.a;
        reentrantLock.lock();
        try {
            M92 m92 = this.b;
            ArrayList e0 = SK.e0(c1995Te1, (Collection) m92.getValue());
            m92.getClass();
            m92.j(null, e0);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void b(C1995Te1 c1995Te1) {
        C2515Ye1 c2515Ye1;
        C0609Fv2 c0609Fv2;
        C5129jf1 c5129jf1 = this.h;
        boolean b = TX2.b(c5129jf1.z.get(c1995Te1), Boolean.TRUE);
        M92 m92 = this.c;
        m92.j(null, AbstractC7835uU1.d((Set) m92.getValue(), c1995Te1));
        c5129jf1.z.remove(c1995Te1);
        C3886ei c3886ei = c5129jf1.g;
        boolean contains = c3886ei.contains(c1995Te1);
        M92 m922 = c5129jf1.i;
        if (contains) {
            if (this.d) {
                return;
            }
            c5129jf1.s();
            ArrayList arrayList = new ArrayList(c3886ei);
            M92 m923 = c5129jf1.h;
            m923.getClass();
            m923.j(null, arrayList);
            ArrayList p = c5129jf1.p();
            m922.getClass();
            m922.j(null, p);
            return;
        }
        c5129jf1.r(c1995Te1);
        if (c1995Te1.U.d.a(EnumC6037nI0.P)) {
            c1995Te1.h(EnumC6037nI0.N);
        }
        boolean z = c3886ei instanceof Collection;
        String str = c1995Te1.S;
        if (!z || !c3886ei.isEmpty()) {
            Iterator it = c3886ei.iterator();
            while (it.hasNext()) {
                if (TX2.b(((C1995Te1) it.next()).S, str)) {
                    break;
                }
            }
        }
        if (!b && (c2515Ye1 = c5129jf1.p) != null && (c0609Fv2 = (C0609Fv2) c2515Ye1.b.remove(str)) != null) {
            c0609Fv2.a();
        }
        c5129jf1.s();
        ArrayList p2 = c5129jf1.p();
        m922.getClass();
        m922.j(null, p2);
    }

    public final void c(C1995Te1 c1995Te1, boolean z) {
        C5129jf1 c5129jf1 = this.h;
        AbstractC0024Af1 b = c5129jf1.v.b(c1995Te1.O.N);
        if (!b.equals(this.g)) {
            ((C2307We1) c5129jf1.w.get(b)).c(c1995Te1, z);
            return;
        }
        InterfaceC0543Ff0 interfaceC0543Ff0 = c5129jf1.y;
        if (interfaceC0543Ff0 != null) {
            interfaceC0543Ff0.l(c1995Te1);
            d(c1995Te1);
            return;
        }
        C3886ei c3886ei = c5129jf1.g;
        int indexOf = c3886ei.indexOf(c1995Te1);
        if (indexOf < 0) {
            c1995Te1.toString();
            return;
        }
        int i = indexOf + 1;
        if (i != c3886ei.P) {
            c5129jf1.l(((C1995Te1) c3886ei.get(i)).O.T, true, false);
        }
        C5129jf1.o(c5129jf1, c1995Te1);
        d(c1995Te1);
        c5129jf1.t();
        c5129jf1.b();
    }

    public final void d(C1995Te1 c1995Te1) {
        ReentrantLock reentrantLock = this.a;
        reentrantLock.lock();
        try {
            M92 m92 = this.b;
            Iterable iterable = (Iterable) m92.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterable) {
                if (!(!TX2.b((C1995Te1) obj, c1995Te1))) {
                    break;
                } else {
                    arrayList.add(obj);
                }
            }
            m92.getClass();
            m92.j(null, arrayList);
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void e(C1995Te1 c1995Te1, boolean z) {
        Object obj;
        M92 m92 = this.c;
        Iterable iterable = (Iterable) m92.getValue();
        boolean z2 = iterable instanceof Collection;
        ME1 me1 = this.e;
        if (!z2 || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((C1995Te1) it.next()) == c1995Te1) {
                    Iterable iterable2 = (Iterable) me1.N.getValue();
                    if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                        Iterator it2 = iterable2.iterator();
                        while (it2.hasNext()) {
                            if (((C1995Te1) it2.next()) == c1995Te1) {
                            }
                        }
                    }
                }
            }
            this.h.z.put(c1995Te1, Boolean.valueOf(z));
        }
        m92.j(null, AbstractC7835uU1.g((Set) m92.getValue(), c1995Te1));
        List list = (List) me1.N.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            C1995Te1 c1995Te12 = (C1995Te1) obj;
            if (!TX2.b(c1995Te12, c1995Te1)) {
                K92 k92 = me1.N;
                if (((List) k92.getValue()).lastIndexOf(c1995Te12) < ((List) k92.getValue()).lastIndexOf(c1995Te1)) {
                    break;
                }
            }
        }
        C1995Te1 c1995Te13 = (C1995Te1) obj;
        if (c1995Te13 != null) {
            m92.j(null, AbstractC7835uU1.g((Set) m92.getValue(), c1995Te13));
        }
        c(c1995Te1, z);
        this.h.z.put(c1995Te1, Boolean.valueOf(z));
    }

    public final void f(C1995Te1 c1995Te1) {
        C5129jf1 c5129jf1 = this.h;
        AbstractC0024Af1 b = c5129jf1.v.b(c1995Te1.O.N);
        if (!b.equals(this.g)) {
            Object obj = c5129jf1.w.get(b);
            if (obj == null) {
                throw new IllegalStateException(AbstractC6454oy.g(new StringBuilder("NavigatorBackStack for "), c1995Te1.O.N, " should already be created").toString());
            }
            ((C2307We1) obj).f(c1995Te1);
            return;
        }
        InterfaceC0543Ff0 interfaceC0543Ff0 = c5129jf1.x;
        if (interfaceC0543Ff0 == null) {
            Objects.toString(c1995Te1.O);
        } else {
            interfaceC0543Ff0.l(c1995Te1);
            a(c1995Te1);
        }
    }
}
