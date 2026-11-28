package defpackage;

import android.content.ClipDescription;
import android.view.ActionMode;

/* renamed from: yk2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8900yk2 {
    public final C0173Bq2 a;
    public InterfaceC8641xi1 b = AbstractC5937mt2.a;
    public InterfaceC0543Ff0 c = C3893ej2.Y;
    public C7032rH0 d;
    public final C3419cq1 e;
    public InterfaceC2376Wv2 f;
    public TG g;
    public InterfaceC6905ql2 h;
    public InterfaceC0259Cm0 i;
    public C1466Oc0 j;
    public final C3419cq1 k;
    public final C3419cq1 l;
    public long m;
    public Integer n;
    public long o;
    public final C3419cq1 p;
    public final C3419cq1 q;
    public int r;
    public C0669Gk2 s;
    public C4354gZ1 t;
    public final C8650xk2 u;
    public final C9126ze2 v;

    public C8900yk2(C0173Bq2 c0173Bq2) {
        this.a = c0173Bq2;
        C0669Gk2 c0669Gk2 = new C0669Gk2(0L, 7, (String) null);
        C7562tO2 c7562tO2 = C7562tO2.d0;
        this.e = AbstractC6217o03.g(c0669Gk2, c7562tO2);
        this.f = C7363sb1.o0;
        Boolean bool = Boolean.TRUE;
        this.k = AbstractC6217o03.g(bool, c7562tO2);
        this.l = AbstractC6217o03.g(bool, c7562tO2);
        this.m = 0L;
        this.o = 0L;
        this.p = AbstractC6217o03.g(null, c7562tO2);
        this.q = AbstractC6217o03.g(null, c7562tO2);
        this.r = -1;
        this.s = new C0669Gk2(0L, 7, (String) null);
        int i = 1;
        this.u = new C8650xk2(this, i);
        this.v = new C9126ze2(this, i);
    }

    public static final void a(C8900yk2 c8900yk2, C7891ui1 c7891ui1) {
        c8900yk2.q.setValue(c7891ui1);
    }

    public static final void b(C8900yk2 c8900yk2, EnumC2230Vl0 enumC2230Vl0) {
        c8900yk2.p.setValue(enumC2230Vl0);
    }

    public static final long c(C8900yk2 c8900yk2, C0669Gk2 c0669Gk2, long j, boolean z, boolean z2, XR1 xr1, boolean z3) {
        C2436Xk2 d;
        int i;
        long j2;
        WR1 wr1;
        boolean z4;
        boolean z5;
        InterfaceC0259Cm0 interfaceC0259Cm0;
        int i2;
        C7032rH0 c7032rH0 = c8900yk2.d;
        if (c7032rH0 == null || (d = c7032rH0.d()) == null) {
            return C4904il2.b;
        }
        InterfaceC8641xi1 interfaceC8641xi1 = c8900yk2.b;
        long j3 = c0669Gk2.b;
        int i3 = C4904il2.c;
        int g = interfaceC8641xi1.g((int) (j3 >> 32));
        InterfaceC8641xi1 interfaceC8641xi12 = c8900yk2.b;
        long j4 = c0669Gk2.b;
        long a = JO2.a(g, interfaceC8641xi12.g((int) (j4 & 4294967295L)));
        int b = d.b(j, false);
        int i4 = (z2 || z) ? b : (int) (a >> 32);
        int i5 = (!z2 || z) ? b : (int) (a & 4294967295L);
        C4354gZ1 c4354gZ1 = c8900yk2.t;
        int i6 = (z || c4354gZ1 == null || (i2 = c8900yk2.r) == -1) ? -1 : i2;
        C2332Wk2 c2332Wk2 = d.a;
        if (z) {
            wr1 = null;
            j2 = j4;
            i = b;
        } else {
            i = b;
            int i7 = (int) (a >> 32);
            j2 = j4;
            VR1 vr1 = new VR1(ZY2.a(c2332Wk2, i7), i7, 1L);
            int i8 = (int) (a & 4294967295L);
            wr1 = new WR1(vr1, new VR1(ZY2.a(c2332Wk2, i8), i8, 1L), C4904il2.f(a));
        }
        C4354gZ1 c4354gZ12 = new C4354gZ1(z2, 1, 1, wr1, new SR1(1L, 1, i4, i5, i6, c2332Wk2));
        if (!c4354gZ12.g(c4354gZ1)) {
            return j2;
        }
        c8900yk2.t = c4354gZ12;
        c8900yk2.r = i;
        WR1 a2 = xr1.a(c4354gZ12);
        long a3 = JO2.a(c8900yk2.b.e(a2.a.b), c8900yk2.b.e(a2.b.b));
        long j5 = j2;
        if (C4904il2.a(a3, j5)) {
            return j5;
        }
        boolean z6 = C4904il2.f(a3) != C4904il2.f(j5) && C4904il2.a(JO2.a((int) (a3 & 4294967295L), (int) (a3 >> 32)), j5);
        boolean z7 = C4904il2.b(a3) && C4904il2.b(j5);
        C9119zd c9119zd = c0669Gk2.a;
        if (z3 && c9119zd.N.length() > 0 && !z6 && !z7 && (interfaceC0259Cm0 = c8900yk2.i) != null) {
            ((C7447sw1) interfaceC0259Cm0).a(9);
        }
        c8900yk2.c.l(e(c9119zd, a3));
        if (!z3) {
            c8900yk2.u(!C4904il2.b(a3));
        }
        C7032rH0 c7032rH02 = c8900yk2.d;
        if (c7032rH02 != null) {
            c7032rH02.q.setValue(Boolean.valueOf(z3));
        }
        C7032rH0 c7032rH03 = c8900yk2.d;
        if (c7032rH03 != null) {
            c7032rH03.m.setValue(Boolean.valueOf(!C4904il2.b(a3) && AbstractC6063nO2.b(c8900yk2, true)));
        }
        C7032rH0 c7032rH04 = c8900yk2.d;
        if (c7032rH04 == null) {
            z4 = false;
        } else {
            if (C4904il2.b(a3)) {
                z4 = false;
            } else {
                z4 = false;
                if (AbstractC6063nO2.b(c8900yk2, false)) {
                    z5 = true;
                    c7032rH04.n.setValue(Boolean.valueOf(z5));
                }
            }
            z5 = z4;
            c7032rH04.n.setValue(Boolean.valueOf(z5));
        }
        C7032rH0 c7032rH05 = c8900yk2.d;
        if (c7032rH05 != null) {
            c7032rH05.o.setValue(Boolean.valueOf((C4904il2.b(a3) && AbstractC6063nO2.b(c8900yk2, true)) ? true : z4));
        }
        return a3;
    }

    public static C0669Gk2 e(C9119zd c9119zd, long j) {
        return new C0669Gk2(c9119zd, j, (C4904il2) null);
    }

    public final void d(boolean z) {
        if (C4904il2.b(l().b)) {
            return;
        }
        TG tg = this.g;
        if (tg != null) {
            ((L9) tg).b(AbstractC7062rO2.c(l()));
        }
        if (z) {
            int d = C4904il2.d(l().b);
            this.c.l(e(l().a, JO2.a(d, d)));
            r(EnumC2438Xl0.N);
        }
    }

    public final void f() {
        if (C4904il2.b(l().b)) {
            return;
        }
        TG tg = this.g;
        if (tg != null) {
            ((L9) tg).b(AbstractC7062rO2.c(l()));
        }
        C9119zd e = AbstractC7062rO2.e(l(), l().a.N.length());
        C9119zd d = AbstractC7062rO2.d(l(), l().a.N.length());
        C8619xd c8619xd = new C8619xd(e);
        c8619xd.b(d);
        C9119zd f = c8619xd.f();
        int e2 = C4904il2.e(l().b);
        this.c.l(e(f, JO2.a(e2, e2)));
        r(EnumC2438Xl0.N);
        C0173Bq2 c0173Bq2 = this.a;
        if (c0173Bq2 != null) {
            c0173Bq2.f = true;
        }
    }

    public final void g(C7891ui1 c7891ui1) {
        if (!C4904il2.b(l().b)) {
            C7032rH0 c7032rH0 = this.d;
            C2436Xk2 d = c7032rH0 != null ? c7032rH0.d() : null;
            int d2 = (c7891ui1 == null || d == null) ? C4904il2.d(l().b) : this.b.e(d.b(c7891ui1.a, true));
            this.c.l(C0669Gk2.a(l(), null, JO2.a(d2, d2), 5));
        }
        r((c7891ui1 == null || l().a.N.length() <= 0) ? EnumC2438Xl0.N : EnumC2438Xl0.P);
        u(false);
    }

    public final void h(boolean z) {
        C1466Oc0 c1466Oc0;
        C7032rH0 c7032rH0 = this.d;
        if (c7032rH0 != null && !c7032rH0.b() && (c1466Oc0 = this.j) != null) {
            c1466Oc0.b();
        }
        this.s = l();
        u(z);
        r(EnumC2438Xl0.O);
    }

    public final C7891ui1 i() {
        return (C7891ui1) this.q.getValue();
    }

    public final boolean j() {
        return ((Boolean) this.l.getValue()).booleanValue();
    }

    public final long k(boolean z) {
        C2436Xk2 d;
        C2332Wk2 c2332Wk2;
        long j;
        C2432Xj2 c2432Xj2;
        C7032rH0 c7032rH0 = this.d;
        if (c7032rH0 == null || (d = c7032rH0.d()) == null || (c2332Wk2 = d.a) == null) {
            return 9205357640488583168L;
        }
        C7032rH0 c7032rH02 = this.d;
        C9119zd c9119zd = (c7032rH02 == null || (c2432Xj2 = c7032rH02.a) == null) ? null : c2432Xj2.a;
        if (c9119zd == null) {
            return 9205357640488583168L;
        }
        if (!TX2.b(c9119zd.N, c2332Wk2.a.a.N)) {
            return 9205357640488583168L;
        }
        C0669Gk2 l = l();
        if (z) {
            long j2 = l.b;
            int i = C4904il2.c;
            j = j2 >> 32;
        } else {
            long j3 = l.b;
            int i2 = C4904il2.c;
            j = j3 & 4294967295L;
        }
        return MO2.a(c2332Wk2, this.b.g((int) j), z, C4904il2.f(l().b));
    }

    public final C0669Gk2 l() {
        return (C0669Gk2) this.e.getValue();
    }

    public final void m() {
        InterfaceC6905ql2 interfaceC6905ql2 = this.h;
        if ((interfaceC6905ql2 != null ? ((C6366oc) interfaceC6905ql2).d : 0) != 1 || interfaceC6905ql2 == null) {
            return;
        }
        C6366oc c6366oc = (C6366oc) interfaceC6905ql2;
        c6366oc.d = 2;
        ActionMode actionMode = c6366oc.b;
        if (actionMode != null) {
            actionMode.finish();
        }
        c6366oc.b = null;
    }

    public final void n() {
        C9119zd a;
        TG tg = this.g;
        if (tg == null || (a = ((L9) tg).a()) == null) {
            return;
        }
        C8619xd c8619xd = new C8619xd(AbstractC7062rO2.e(l(), l().a.N.length()));
        c8619xd.b(a);
        C9119zd f = c8619xd.f();
        C9119zd d = AbstractC7062rO2.d(l(), l().a.N.length());
        C8619xd c8619xd2 = new C8619xd(f);
        c8619xd2.b(d);
        C9119zd f2 = c8619xd2.f();
        int length = a.N.length() + C4904il2.e(l().b);
        this.c.l(e(f2, JO2.a(length, length)));
        r(EnumC2438Xl0.N);
        C0173Bq2 c0173Bq2 = this.a;
        if (c0173Bq2 != null) {
            c0173Bq2.f = true;
        }
    }

    public final void o() {
        C0669Gk2 e = e(l().a, JO2.a(0, l().a.N.length()));
        this.c.l(e);
        this.s = C0669Gk2.a(this.s, null, e.b, 5);
        h(true);
    }

    public final void p(boolean z) {
        this.k.setValue(Boolean.valueOf(z));
    }

    public final void q(boolean z) {
        this.l.setValue(Boolean.valueOf(z));
    }

    public final void r(EnumC2438Xl0 enumC2438Xl0) {
        C7032rH0 c7032rH0 = this.d;
        if (c7032rH0 != null) {
            if (c7032rH0.a() == enumC2438Xl0) {
                c7032rH0 = null;
            }
            if (c7032rH0 != null) {
                c7032rH0.k.setValue(enumC2438Xl0);
            }
        }
    }

    public final void s(C0669Gk2 c0669Gk2) {
        this.e.setValue(c0669Gk2);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t() {
        YS ys;
        InterfaceC6905ql2 interfaceC6905ql2;
        YS ys2;
        WF1 wf1;
        float f;
        GD0 c;
        C2332Wk2 c2332Wk2;
        GD0 c2;
        C2332Wk2 c2332Wk22;
        GD0 c3;
        GD0 c4;
        TG tg;
        if (!j()) {
            return;
        }
        C7032rH0 c7032rH0 = this.d;
        if (c7032rH0 != null && !((Boolean) c7032rH0.q.getValue()).booleanValue()) {
            return;
        }
        boolean z = this.f instanceof C4923iq1;
        YS ys3 = (C4904il2.b(l().b) || z) ? null : new YS(this, 4);
        boolean b = C4904il2.b(l().b);
        C3419cq1 c3419cq1 = this.k;
        YS ys4 = (b || !((Boolean) c3419cq1.getValue()).booleanValue() || z) ? null : new YS(this, 5);
        if (((Boolean) c3419cq1.getValue()).booleanValue() && (tg = this.g) != null) {
            ClipDescription primaryClipDescription = ((L9) tg).a.getPrimaryClipDescription();
            if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false) {
                ys = new YS(this, 6);
                YS ys5 = C4904il2.c(l().b) == l().a.N.length() ? new YS(this, 7) : null;
                interfaceC6905ql2 = this.h;
                if (interfaceC6905ql2 == null) {
                    C7032rH0 c7032rH02 = this.d;
                    if (c7032rH02 != null) {
                        C7032rH0 c7032rH03 = c7032rH02.p ^ true ? c7032rH02 : null;
                        if (c7032rH03 != null) {
                            int g = this.b.g((int) (l().b >> 32));
                            int g2 = this.b.g((int) (l().b & 4294967295L));
                            C7032rH0 c7032rH04 = this.d;
                            long j = 0;
                            long W = (c7032rH04 == null || (c4 = c7032rH04.c()) == null) ? 0L : c4.W(k(true));
                            C7032rH0 c7032rH05 = this.d;
                            if (c7032rH05 != null && (c3 = c7032rH05.c()) != null) {
                                j = c3.W(k(false));
                            }
                            C7032rH0 c7032rH06 = this.d;
                            float f2 = 0.0f;
                            if (c7032rH06 == null || (c2 = c7032rH06.c()) == null) {
                                ys2 = ys5;
                                f = 0.0f;
                            } else {
                                C2436Xk2 d = c7032rH03.d();
                                ys2 = ys5;
                                f = C7891ui1.f(c2.W(HO2.a(0.0f, (d == null || (c2332Wk22 = d.a) == null) ? 0.0f : c2332Wk22.c(g).b)));
                            }
                            C7032rH0 c7032rH07 = this.d;
                            if (c7032rH07 != null && (c = c7032rH07.c()) != null) {
                                C2436Xk2 d2 = c7032rH03.d();
                                f2 = C7891ui1.f(c.W(HO2.a(0.0f, (d2 == null || (c2332Wk2 = d2.a) == null) ? 0.0f : c2332Wk2.c(g2).b)));
                            }
                            wf1 = new WF1(Math.min(C7891ui1.e(W), C7891ui1.e(j)), Math.min(f, f2), Math.max(C7891ui1.e(W), C7891ui1.e(j)), (c7032rH03.a.g.a() * 25) + Math.max(C7891ui1.f(W), C7891ui1.f(j)));
                            ((C6366oc) interfaceC6905ql2).a(wf1, ys3, ys, ys4, ys2);
                            return;
                        }
                    }
                    ys2 = ys5;
                    wf1 = WF1.e;
                    ((C6366oc) interfaceC6905ql2).a(wf1, ys3, ys, ys4, ys2);
                    return;
                }
                return;
            }
        }
        ys = null;
        if (C4904il2.c(l().b) == l().a.N.length()) {
        }
        interfaceC6905ql2 = this.h;
        if (interfaceC6905ql2 == null) {
        }
    }

    public final void u(boolean z) {
        C7032rH0 c7032rH0 = this.d;
        if (c7032rH0 != null) {
            c7032rH0.l.setValue(Boolean.valueOf(z));
        }
        if (z) {
            t();
        } else {
            m();
        }
    }
}
