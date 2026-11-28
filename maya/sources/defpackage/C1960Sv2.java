package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* renamed from: Sv2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1960Sv2 implements InterfaceC1030Jx {
    public final Set N;
    public final InterfaceC7432ss2 Q;
    public final InterfaceC1030Jx R;
    public final C2064Tv2 T;
    public final HashMap O = new HashMap();
    public final HashMap P = new HashMap();
    public final C91 S = new C91(this, 1);

    public C1960Sv2(InterfaceC1030Jx interfaceC1030Jx, HashSet hashSet, InterfaceC7432ss2 interfaceC7432ss2, N2 n2) {
        this.R = interfaceC1030Jx;
        this.Q = interfaceC7432ss2;
        this.N = hashSet;
        this.T = new C2064Tv2(interfaceC1030Jx.k(), n2);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            this.P.put((AbstractC5933ms2) it.next(), Boolean.FALSE);
        }
    }

    public static void o(C2300Wc2 c2300Wc2, AbstractC4842iW abstractC4842iW, C4836iU1 c4836iU1) {
        c2300Wc2.e();
        try {
            AbstractC2811aP2.a();
            c2300Wc2.b();
            c2300Wc2.m.f(abstractC4842iW, new RunnableC1884Sc2(c2300Wc2, 1));
        } catch (C4591hW unused) {
            Iterator it = c4836iU1.e.iterator();
            while (it.hasNext()) {
                ((InterfaceC4334gU1) it.next()).a();
            }
        }
    }

    public static AbstractC4842iW p(AbstractC5933ms2 abstractC5933ms2) {
        List b = abstractC5933ms2 instanceof C3680dt0 ? abstractC5933ms2.l.b() : Collections.unmodifiableList(abstractC5933ms2.l.f.a);
        AbstractC9082zT2.h(null, b.size() <= 1);
        if (b.size() == 1) {
            return (AbstractC4842iW) b.get(0);
        }
        return null;
    }

    @Override // defpackage.InterfaceC1030Jx
    public final void d(AbstractC5933ms2 abstractC5933ms2) {
        AbstractC4842iW p;
        AbstractC2811aP2.a();
        C2300Wc2 q = q(abstractC5933ms2);
        q.e();
        if (r(abstractC5933ms2) && (p = p(abstractC5933ms2)) != null) {
            o(q, p, abstractC5933ms2.l);
        }
    }

    @Override // defpackage.InterfaceC1030Jx
    public final void e(Collection collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // defpackage.InterfaceC1030Jx
    public final void f(ArrayList arrayList) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // defpackage.InterfaceC1030Jx
    public final boolean g() {
        return false;
    }

    @Override // defpackage.InterfaceC1030Jx
    public final InterfaceC0822Hx h() {
        return this.R.h();
    }

    @Override // defpackage.InterfaceC1030Jx
    public final void i(AbstractC5933ms2 abstractC5933ms2) {
        AbstractC2811aP2.a();
        if (r(abstractC5933ms2)) {
            return;
        }
        this.P.put(abstractC5933ms2, Boolean.TRUE);
        AbstractC4842iW p = p(abstractC5933ms2);
        if (p != null) {
            o(q(abstractC5933ms2), p, abstractC5933ms2.l);
        }
    }

    @Override // defpackage.InterfaceC1030Jx
    public final InterfaceC3888ei1 j() {
        return this.R.j();
    }

    @Override // defpackage.InterfaceC1030Jx
    public final InterfaceC8199vx k() {
        return this.T;
    }

    @Override // defpackage.InterfaceC1030Jx
    public final void l(AbstractC5933ms2 abstractC5933ms2) {
        AbstractC2811aP2.a();
        if (r(abstractC5933ms2)) {
            this.P.put(abstractC5933ms2, Boolean.FALSE);
            C2300Wc2 q = q(abstractC5933ms2);
            AbstractC2811aP2.a();
            q.b();
            q.d();
        }
    }

    @Override // defpackage.InterfaceC1030Jx
    public final void n(AbstractC5933ms2 abstractC5933ms2) {
        AbstractC2811aP2.a();
        if (r(abstractC5933ms2)) {
            C2300Wc2 q = q(abstractC5933ms2);
            AbstractC4842iW p = p(abstractC5933ms2);
            if (p != null) {
                o(q, p, abstractC5933ms2.l);
                return;
            }
            AbstractC2811aP2.a();
            q.b();
            q.d();
        }
    }

    public final C2300Wc2 q(AbstractC5933ms2 abstractC5933ms2) {
        C2300Wc2 c2300Wc2 = (C2300Wc2) this.O.get(abstractC5933ms2);
        Objects.requireNonNull(c2300Wc2);
        return c2300Wc2;
    }

    public final boolean r(AbstractC5933ms2 abstractC5933ms2) {
        Boolean bool = (Boolean) this.P.get(abstractC5933ms2);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
    }
}
