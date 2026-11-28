package defpackage;

/* renamed from: xk2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8650xk2 implements InterfaceC2640Zj2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ C8900yk2 b;

    public /* synthetic */ C8650xk2(C8900yk2 c8900yk2, int i) {
        this.a = i;
        this.b = c8900yk2;
    }

    private final void f() {
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void j() {
    }

    @Override // defpackage.InterfaceC2640Zj2
    public final void a() {
        switch (this.a) {
            case 0:
                C8900yk2 c8900yk2 = this.b;
                C8900yk2.b(c8900yk2, null);
                C8900yk2.a(c8900yk2, null);
                return;
            default:
                i();
                return;
        }
    }

    @Override // defpackage.InterfaceC2640Zj2
    public final void b() {
        switch (this.a) {
            case 0:
                C8900yk2 c8900yk2 = this.b;
                C8900yk2.b(c8900yk2, null);
                C8900yk2.a(c8900yk2, null);
                return;
            default:
                return;
        }
    }

    @Override // defpackage.InterfaceC2640Zj2
    public final void c(long j) {
        C2436Xk2 d;
        C2436Xk2 d2;
        C2436Xk2 d3;
        switch (this.a) {
            case 0:
                C8900yk2 c8900yk2 = this.b;
                long a = AbstractC6328oS1.a(c8900yk2.k(true));
                C7032rH0 c7032rH0 = c8900yk2.d;
                if (c7032rH0 == null || (d = c7032rH0.d()) == null) {
                    return;
                }
                long e = d.e(a);
                c8900yk2.m = e;
                c8900yk2.q.setValue(new C7891ui1(e));
                c8900yk2.o = 0L;
                c8900yk2.p.setValue(EnumC2230Vl0.N);
                c8900yk2.u(false);
                return;
            default:
                C8900yk2 c8900yk22 = this.b;
                if (c8900yk22.j()) {
                    C3419cq1 c3419cq1 = c8900yk22.p;
                    if (((EnumC2230Vl0) c3419cq1.getValue()) != null) {
                        return;
                    }
                    c3419cq1.setValue(EnumC2230Vl0.P);
                    c8900yk22.r = -1;
                    c8900yk22.m();
                    C7032rH0 c7032rH02 = c8900yk22.d;
                    if (c7032rH02 == null || (d3 = c7032rH02.d()) == null || !d3.c(j)) {
                        C7032rH0 c7032rH03 = c8900yk22.d;
                        if (c7032rH03 != null && (d2 = c7032rH03.d()) != null) {
                            int e2 = c8900yk22.b.e(d2.b(j, true));
                            C0669Gk2 e3 = C8900yk2.e(c8900yk22.l().a, JO2.a(e2, e2));
                            c8900yk22.h(false);
                            InterfaceC0259Cm0 interfaceC0259Cm0 = c8900yk22.i;
                            if (interfaceC0259Cm0 != null) {
                                ((C7447sw1) interfaceC0259Cm0).a(9);
                            }
                            c8900yk22.c.l(e3);
                        }
                    } else {
                        if (c8900yk22.l().a.N.length() == 0) {
                            return;
                        }
                        c8900yk22.h(false);
                        c8900yk22.n = Integer.valueOf((int) (C8900yk2.c(c8900yk22, C0669Gk2.a(c8900yk22.l(), null, C4904il2.b, 5), j, true, false, q13.Y, true) >> 32));
                    }
                    c8900yk22.r(EnumC2438Xl0.N);
                    c8900yk22.m = j;
                    c8900yk22.q.setValue(new C7891ui1(j));
                    c8900yk22.o = 0L;
                    return;
                }
                return;
        }
    }

    @Override // defpackage.InterfaceC2640Zj2
    public final void d() {
        int i = this.a;
    }

    @Override // defpackage.InterfaceC2640Zj2
    public final void e(long j) {
        C2436Xk2 d;
        InterfaceC0259Cm0 interfaceC0259Cm0;
        C2436Xk2 d2;
        switch (this.a) {
            case 0:
                C8900yk2 c8900yk2 = this.b;
                c8900yk2.o = C7891ui1.i(c8900yk2.o, j);
                C7032rH0 c7032rH0 = c8900yk2.d;
                if (c7032rH0 == null || (d = c7032rH0.d()) == null) {
                    return;
                }
                c8900yk2.q.setValue(new C7891ui1(C7891ui1.i(c8900yk2.m, c8900yk2.o)));
                int e = c8900yk2.b.e(d.b(c8900yk2.i().a, true));
                long a = JO2.a(e, e);
                if (C4904il2.a(a, c8900yk2.l().b)) {
                    return;
                }
                C7032rH0 c7032rH02 = c8900yk2.d;
                if ((c7032rH02 == null || ((Boolean) c7032rH02.q.getValue()).booleanValue()) && (interfaceC0259Cm0 = c8900yk2.i) != null) {
                    ((C7447sw1) interfaceC0259Cm0).a(9);
                }
                c8900yk2.c.l(C8900yk2.e(c8900yk2.l().a, a));
                return;
            default:
                C8900yk2 c8900yk22 = this.b;
                if (!c8900yk22.j() || c8900yk22.l().a.N.length() == 0) {
                    return;
                }
                c8900yk22.o = C7891ui1.i(c8900yk22.o, j);
                C7032rH0 c7032rH03 = c8900yk22.d;
                if (c7032rH03 != null && (d2 = c7032rH03.d()) != null) {
                    c8900yk22.q.setValue(new C7891ui1(C7891ui1.i(c8900yk22.m, c8900yk22.o)));
                    Integer num = c8900yk22.n;
                    XR1 xr1 = q13.Y;
                    if (num != null || d2.c(c8900yk22.i().a)) {
                        Integer num2 = c8900yk22.n;
                        int intValue = num2 != null ? num2.intValue() : d2.b(c8900yk22.m, false);
                        int b = d2.b(c8900yk22.i().a, false);
                        if (c8900yk22.n == null && intValue == b) {
                            return;
                        } else {
                            C8900yk2.c(c8900yk22, c8900yk22.l(), c8900yk22.i().a, false, false, xr1, true);
                        }
                    } else {
                        if (c8900yk22.b.e(d2.b(c8900yk22.m, true)) == c8900yk22.b.e(d2.b(c8900yk22.i().a, true))) {
                            xr1 = q13.X;
                        }
                        C8900yk2.c(c8900yk22, c8900yk22.l(), c8900yk22.i().a, false, false, xr1, true);
                    }
                    int i = C4904il2.c;
                }
                c8900yk22.u(false);
                return;
        }
    }

    public void i() {
        C8900yk2 c8900yk2 = this.b;
        C8900yk2.b(c8900yk2, null);
        c8900yk2.q.setValue(null);
        c8900yk2.u(true);
        c8900yk2.n = null;
        boolean b = C4904il2.b(c8900yk2.l().b);
        c8900yk2.r(b ? EnumC2438Xl0.P : EnumC2438Xl0.O);
        C7032rH0 c7032rH0 = c8900yk2.d;
        if (c7032rH0 != null) {
            c7032rH0.m.setValue(Boolean.valueOf(!b && AbstractC6063nO2.b(c8900yk2, true)));
        }
        C7032rH0 c7032rH02 = c8900yk2.d;
        if (c7032rH02 != null) {
            c7032rH02.n.setValue(Boolean.valueOf(!b && AbstractC6063nO2.b(c8900yk2, false)));
        }
        C7032rH0 c7032rH03 = c8900yk2.d;
        if (c7032rH03 == null) {
            return;
        }
        c7032rH03.o.setValue(Boolean.valueOf(b && AbstractC6063nO2.b(c8900yk2, true)));
    }

    @Override // defpackage.InterfaceC2640Zj2
    public final void onCancel() {
        switch (this.a) {
            case 0:
                return;
            default:
                i();
                return;
        }
    }
}
