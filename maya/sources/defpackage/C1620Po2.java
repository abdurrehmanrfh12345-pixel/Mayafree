package defpackage;

/* renamed from: Po2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1620Po2 {
    public final C1783Rd1 a;
    public final C1620Po2 b;
    public final String c;
    public final C3419cq1 d;
    public final C3419cq1 e;
    public final C2918aq1 f;
    public final C2918aq1 g;
    public final C3419cq1 h;
    public final C6986r52 i;
    public final C6986r52 j;
    public final C3419cq1 k;

    public C1620Po2(C1783Rd1 c1783Rd1, C1620Po2 c1620Po2, String str) {
        this.a = c1783Rd1;
        this.b = c1620Po2;
        this.c = str;
        Object c = c();
        C7562tO2 c7562tO2 = C7562tO2.d0;
        this.d = AbstractC6217o03.g(c, c7562tO2);
        this.e = AbstractC6217o03.g(new C1308Mo2(c(), c()), c7562tO2);
        this.f = AbstractC5967n03.i(0L);
        this.g = AbstractC5967n03.i(Long.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        this.h = AbstractC6217o03.g(bool, c7562tO2);
        this.i = new C6986r52();
        this.j = new C6986r52();
        this.k = AbstractC6217o03.g(bool, c7562tO2);
        AbstractC6217o03.e(new C3866ed(this, 1));
    }

    public final void a(Object obj, TO to, int i) {
        int i2;
        to.d0(-1493585151);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? to.g(obj) : to.i(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.g(this) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && to.F()) {
            to.V();
        } else if (g()) {
            to.b0(1823992347);
            to.r(false);
        } else {
            to.b0(1822507602);
            l(obj);
            if (TX2.b(obj, c())) {
                if (!(this.g.h() != Long.MIN_VALUE) && !((Boolean) this.h.getValue()).booleanValue()) {
                    to.b0(1823982427);
                    to.r(false);
                    to.r(false);
                }
            }
            to.b0(1822738893);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
            boolean i3 = to.i(interfaceC7329sT) | ((i2 & 112) == 32);
            Object Q2 = to.Q();
            if (i3 || Q2 == c0767Hj0) {
                Q2 = new C6401ok2(4, (AS) interfaceC7329sT, this);
                to.l0(Q2);
            }
            AbstractC6793qJ2.c(interfaceC7329sT, this, (InterfaceC0543Ff0) Q2, to);
            to.r(false);
            to.r(false);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6126ne1(this, obj, i, 15);
        }
    }

    public final long b() {
        C6986r52 c6986r52 = this.i;
        int size = c6986r52.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            j = Math.max(j, ((C1412No2) c6986r52.get(i)).W.h());
        }
        C6986r52 c6986r522 = this.j;
        int size2 = c6986r522.size();
        for (int i2 = 0; i2 < size2; i2++) {
            j = Math.max(j, ((C1620Po2) c6986r522.get(i2)).b());
        }
        return j;
    }

    public final Object c() {
        return this.a.b.getValue();
    }

    public final boolean d() {
        C6986r52 c6986r52 = this.i;
        int size = c6986r52.size();
        for (int i = 0; i < size; i++) {
            ((C1412No2) c6986r52.get(i)).getClass();
        }
        C6986r52 c6986r522 = this.j;
        int size2 = c6986r522.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (((C1620Po2) c6986r522.get(i2)).d()) {
                return true;
            }
        }
        return false;
    }

    public final long e() {
        C1620Po2 c1620Po2 = this.b;
        return c1620Po2 != null ? c1620Po2.e() : this.f.h();
    }

    public final InterfaceC1205Lo2 f() {
        return (InterfaceC1205Lo2) this.e.getValue();
    }

    public final boolean g() {
        return ((Boolean) this.k.getValue()).booleanValue();
    }

    public final void h(long j, boolean z) {
        C2918aq1 c2918aq1 = this.g;
        long h = c2918aq1.h();
        C1783Rd1 c1783Rd1 = this.a;
        if (h == Long.MIN_VALUE) {
            c2918aq1.i(j);
            c1783Rd1.a.setValue(Boolean.TRUE);
        } else if (!((Boolean) c1783Rd1.a.getValue()).booleanValue()) {
            c1783Rd1.a.setValue(Boolean.TRUE);
        }
        this.h.setValue(Boolean.FALSE);
        C6986r52 c6986r52 = this.i;
        int size = c6986r52.size();
        boolean z2 = true;
        for (int i = 0; i < size; i++) {
            C1412No2 c1412No2 = (C1412No2) c6986r52.get(i);
            boolean booleanValue = ((Boolean) c1412No2.R.getValue()).booleanValue();
            C3419cq1 c3419cq1 = c1412No2.R;
            if (!booleanValue) {
                long c = z ? c1412No2.c().c() : j;
                c1412No2.U.setValue(c1412No2.c().b(c));
                c1412No2.V = c1412No2.c().f(c);
                if (c1412No2.c().g(c)) {
                    c3419cq1.setValue(Boolean.TRUE);
                }
            }
            if (!((Boolean) c3419cq1.getValue()).booleanValue()) {
                z2 = false;
            }
        }
        C6986r52 c6986r522 = this.j;
        int size2 = c6986r522.size();
        for (int i2 = 0; i2 < size2; i2++) {
            C1620Po2 c1620Po2 = (C1620Po2) c6986r522.get(i2);
            if (!TX2.b(c1620Po2.d.getValue(), c1620Po2.c())) {
                c1620Po2.h(j, z);
            }
            if (!TX2.b(c1620Po2.d.getValue(), c1620Po2.c())) {
                z2 = false;
            }
        }
        if (z2) {
            i();
        }
    }

    public final void i() {
        this.g.i(Long.MIN_VALUE);
        C1783Rd1 c1783Rd1 = this.a;
        if (c1783Rd1 instanceof C1783Rd1) {
            c1783Rd1.b.setValue(this.d.getValue());
        }
        if (this.b == null) {
            this.f.i(0L);
        }
        c1783Rd1.a.setValue(Boolean.FALSE);
        C6986r52 c6986r52 = this.j;
        int size = c6986r52.size();
        for (int i = 0; i < size; i++) {
            ((C1620Po2) c6986r52.get(i)).i();
        }
    }

    public final void j() {
        C6986r52 c6986r52 = this.i;
        int size = c6986r52.size();
        for (int i = 0; i < size; i++) {
            ((C1412No2) c6986r52.get(i)).S.i(-2.0f);
        }
        C6986r52 c6986r522 = this.j;
        int size2 = c6986r522.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((C1620Po2) c6986r522.get(i2)).j();
        }
    }

    public final void k(Object obj, Object obj2) {
        this.g.i(Long.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        C1783Rd1 c1783Rd1 = this.a;
        c1783Rd1.a.setValue(bool);
        boolean g = g();
        C3419cq1 c3419cq1 = this.d;
        if (!g || !TX2.b(c(), obj) || !TX2.b(c3419cq1.getValue(), obj2)) {
            if (!TX2.b(c(), obj) && (c1783Rd1 instanceof C1783Rd1)) {
                c1783Rd1.b.setValue(obj);
            }
            c3419cq1.setValue(obj2);
            this.k.setValue(Boolean.TRUE);
            this.e.setValue(new C1308Mo2(obj, obj2));
        }
        C6986r52 c6986r52 = this.j;
        int size = c6986r52.size();
        for (int i = 0; i < size; i++) {
            C1620Po2 c1620Po2 = (C1620Po2) c6986r52.get(i);
            if (c1620Po2.g()) {
                c1620Po2.k(c1620Po2.c(), c1620Po2.d.getValue());
            }
        }
        C6986r52 c6986r522 = this.i;
        int size2 = c6986r522.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((C1412No2) c6986r522.get(i2)).d();
        }
    }

    public final void l(Object obj) {
        C3419cq1 c3419cq1 = this.d;
        if (TX2.b(c3419cq1.getValue(), obj)) {
            return;
        }
        this.e.setValue(new C1308Mo2(c3419cq1.getValue(), obj));
        if (!TX2.b(c(), c3419cq1.getValue())) {
            this.a.b.setValue(c3419cq1.getValue());
        }
        c3419cq1.setValue(obj);
        if (this.g.h() == Long.MIN_VALUE) {
            this.h.setValue(Boolean.TRUE);
        }
        j();
    }

    public final String toString() {
        C6986r52 c6986r52 = this.i;
        int size = c6986r52.size();
        String str = "Transition animation values: ";
        for (int i = 0; i < size; i++) {
            str = str + ((C1412No2) c6986r52.get(i)) + ", ";
        }
        return str;
    }
}
