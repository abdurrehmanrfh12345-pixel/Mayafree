package defpackage;

import java.util.ArrayList;

/* renamed from: mM, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5802mM implements InterfaceC0959Jf0, InterfaceC1063Kf0, InterfaceC1167Lf0, InterfaceC1270Mf0, InterfaceC1374Nf0, InterfaceC0751Hf0 {
    public final int N;
    public final boolean O;
    public Object P;
    public C5276kF1 Q;
    public ArrayList R;

    public C5802mM(Object obj, boolean z, int i) {
        this.N = i;
        this.O = z;
        this.P = obj;
    }

    public final Object c(Boolean bool, Object obj, Object obj2, Object obj3, TO to, int i) {
        to.d0(this.N);
        k(to);
        int i2 = to.g(this) ? AbstractC1416Np2.i(2, 4) : AbstractC1416Np2.i(1, 4);
        Object obj4 = this.P;
        AbstractC1416Np2.h(6, obj4);
        Object g = ((InterfaceC1270Mf0) obj4).g(bool, obj, obj2, obj3, to, Integer.valueOf(i | i2));
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0946Jc(this, bool, obj, obj2, obj3, i, 2);
        }
        return g;
    }

    @Override // defpackage.InterfaceC1374Nf0
    public final /* bridge */ /* synthetic */ Object d(String str, String str2, Integer num, Boolean bool, Boolean bool2, Object obj, Object obj2) {
        return h(str, str2, num, bool, bool2, (TO) obj, ((Number) obj2).intValue());
    }

    public final Object e(Object obj, TO to, int i) {
        to.d0(this.N);
        k(to);
        int i2 = to.g(this) ? AbstractC1416Np2.i(2, 1) : AbstractC1416Np2.i(1, 1);
        Object obj2 = this.P;
        AbstractC1416Np2.h(3, obj2);
        Object i3 = ((InterfaceC1063Kf0) obj2).i(obj, to, Integer.valueOf(i2 | i));
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8217w1(this, obj, i, 12);
        }
        return i3;
    }

    public final Object f(Object obj, Object obj2, TO to, int i) {
        to.d0(this.N);
        k(to);
        int i2 = to.g(this) ? AbstractC1416Np2.i(2, 2) : AbstractC1416Np2.i(1, 2);
        Object obj3 = this.P;
        AbstractC1416Np2.h(4, obj3);
        Object q = ((InterfaceC1167Lf0) obj3).q(obj, obj2, to, Integer.valueOf(i2 | i));
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new B1(this, obj, obj2, i, 13);
        }
        return q;
    }

    @Override // defpackage.InterfaceC1270Mf0
    public final /* bridge */ /* synthetic */ Object g(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return c((Boolean) obj, obj2, obj3, obj4, (TO) obj5, ((Number) obj6).intValue());
    }

    public final Object h(String str, String str2, Integer num, Boolean bool, Boolean bool2, TO to, int i) {
        to.d0(this.N);
        k(to);
        int i2 = to.g(this) ? AbstractC1416Np2.i(2, 5) : AbstractC1416Np2.i(1, 5);
        Object obj = this.P;
        AbstractC1416Np2.h(7, obj);
        Object d = ((InterfaceC1374Nf0) obj).d(str, str2, num, bool, bool2, to, Integer.valueOf(i | i2));
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5226k3(this, str, str2, num, bool, bool2, i, 4);
        }
        return d;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final /* bridge */ /* synthetic */ Object i(Object obj, Object obj2, Object obj3) {
        return e(obj, (TO) obj2, ((Number) obj3).intValue());
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        TO to = (TO) obj;
        int intValue = ((Number) obj2).intValue();
        to.d0(this.N);
        k(to);
        int i = intValue | (to.g(this) ? AbstractC1416Np2.i(2, 0) : AbstractC1416Np2.i(1, 0));
        Object obj3 = this.P;
        AbstractC1416Np2.h(2, obj3);
        Object j = ((InterfaceC0959Jf0) obj3).j(to, Integer.valueOf(i));
        C5276kF1 v = to.v();
        if (v != null) {
            AbstractC1416Np2.h(2, this);
            v.d = this;
        }
        return j;
    }

    public final void k(TO to) {
        C5276kF1 C;
        if (!this.O || (C = to.C()) == null) {
            return;
        }
        to.getClass();
        C.a |= 1;
        if (AbstractC1416Np2.p(this.Q, C)) {
            this.Q = C;
            return;
        }
        ArrayList arrayList = this.R;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            this.R = arrayList2;
            arrayList2.add(C);
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (AbstractC1416Np2.p((C5276kF1) arrayList.get(i), C)) {
                arrayList.set(i, C);
                return;
            }
        }
        arrayList.add(C);
    }

    public final void m(AbstractC5016jD0 abstractC5016jD0) {
        if (TX2.b(this.P, abstractC5016jD0)) {
            return;
        }
        boolean z = this.P == null;
        this.P = abstractC5016jD0;
        if (z || !this.O) {
            return;
        }
        C5276kF1 c5276kF1 = this.Q;
        if (c5276kF1 != null) {
            YO yo = c5276kF1.b;
            if (yo != null) {
                yo.q(c5276kF1, null);
            }
            this.Q = null;
        }
        ArrayList arrayList = this.R;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                C5276kF1 c5276kF12 = (C5276kF1) arrayList.get(i);
                YO yo2 = c5276kF12.b;
                if (yo2 != null) {
                    yo2.q(c5276kF12, null);
                }
            }
            arrayList.clear();
        }
    }

    @Override // defpackage.InterfaceC1167Lf0
    public final /* bridge */ /* synthetic */ Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        return f(obj, obj2, (TO) obj3, ((Number) obj4).intValue());
    }
}
