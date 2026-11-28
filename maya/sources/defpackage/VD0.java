package defpackage;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class VD0 {
    public final T8 a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public T8 h;
    public final /* synthetic */ int j;
    public boolean b = true;
    public final HashMap i = new HashMap();

    public VD0(T8 t8, int i) {
        this.j = i;
        this.a = t8;
    }

    public static final void a(VD0 vd0, C0683Go0 c0683Go0, int i, AbstractC8883yg1 abstractC8883yg1) {
        vd0.getClass();
        float f = i;
        long a = HO2.a(f, f);
        while (true) {
            a = vd0.b(abstractC8883yg1, a);
            abstractC8883yg1 = abstractC8883yg1.b0;
            if (abstractC8883yg1.equals(vd0.a.l())) {
                break;
            } else if (vd0.c(abstractC8883yg1).containsKey(c0683Go0)) {
                float d = vd0.d(abstractC8883yg1, c0683Go0);
                a = HO2.a(d, d);
            }
        }
        int round = Math.round(c0683Go0 instanceof C0683Go0 ? C7891ui1.f(a) : C7891ui1.e(a));
        HashMap hashMap = vd0.i;
        if (hashMap.containsKey(c0683Go0)) {
            int intValue = ((Number) CP0.c(c0683Go0, hashMap)).intValue();
            C0683Go0 c0683Go02 = S8.a;
            round = ((Number) c0683Go0.a.j(Integer.valueOf(intValue), Integer.valueOf(round))).intValue();
        }
        hashMap.put(c0683Go0, Integer.valueOf(round));
    }

    public final long b(AbstractC8883yg1 abstractC8883yg1, long j) {
        switch (this.j) {
            case 0:
                TK1 tk1 = AbstractC8883yg1.t0;
                return abstractC8883yg1.s1(j, true);
            default:
                long j2 = abstractC8883yg1.X0().Z;
                return C7891ui1.i(HO2.a((int) (j2 >> 32), (int) (j2 & 4294967295L)), j);
        }
    }

    public final Map c(AbstractC8883yg1 abstractC8883yg1) {
        switch (this.j) {
            case 0:
                return abstractC8883yg1.I0().c();
            default:
                return abstractC8883yg1.X0().I0().c();
        }
    }

    public final int d(AbstractC8883yg1 abstractC8883yg1, C0683Go0 c0683Go0) {
        switch (this.j) {
            case 0:
                return abstractC8883yg1.j0(c0683Go0);
            default:
                return abstractC8883yg1.X0().j0(c0683Go0);
        }
    }

    public final boolean e() {
        return this.c || this.e || this.f || this.g;
    }

    public final boolean f() {
        i();
        return this.h != null;
    }

    public final void g() {
        this.b = true;
        T8 t8 = this.a;
        T8 m = t8.m();
        if (m == null) {
            return;
        }
        if (this.c) {
            m.Z();
        } else if (this.e || this.d) {
            m.requestLayout();
        }
        if (this.f) {
            t8.Z();
        }
        if (this.g) {
            t8.requestLayout();
        }
        m.c().g();
    }

    public final void h() {
        HashMap hashMap = this.i;
        hashMap.clear();
        I i = new I(this, 5);
        T8 t8 = this.a;
        t8.h(i);
        hashMap.putAll(c(t8.l()));
        this.b = false;
    }

    public final void i() {
        VD0 c;
        VD0 c2;
        boolean e = e();
        T8 t8 = this.a;
        if (!e) {
            T8 m = t8.m();
            if (m == null) {
                return;
            }
            t8 = m.c().h;
            if (t8 == null || !t8.c().e()) {
                T8 t82 = this.h;
                if (t82 == null || t82.c().e()) {
                    return;
                }
                T8 m2 = t82.m();
                if (m2 != null && (c2 = m2.c()) != null) {
                    c2.i();
                }
                T8 m3 = t82.m();
                t8 = (m3 == null || (c = m3.c()) == null) ? null : c.h;
            }
        }
        this.h = t8;
    }
}
