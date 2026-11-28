package defpackage;

/* renamed from: wS1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8327wS1 implements InterfaceC2640Zj2 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public C8327wS1(C8900yk2 c8900yk2, boolean z) {
        this.c = c8900yk2;
        this.b = z;
    }

    private final void f() {
    }

    private final void g(long j) {
    }

    @Override // defpackage.InterfaceC2640Zj2
    public final void a() {
        switch (this.a) {
            case 0:
                C8827yS1 c8827yS1 = (C8827yS1) this.c;
                c8827yS1.s = true;
                c8827yS1.p();
                c8827yS1.p.setValue(null);
                c8827yS1.q.setValue(null);
                return;
            default:
                C8900yk2 c8900yk2 = (C8900yk2) this.c;
                C8900yk2.b(c8900yk2, null);
                C8900yk2.a(c8900yk2, null);
                c8900yk2.u(true);
                return;
        }
    }

    @Override // defpackage.InterfaceC2640Zj2
    public final void b() {
        switch (this.a) {
            case 0:
                C8827yS1 c8827yS1 = (C8827yS1) this.c;
                c8827yS1.s = true;
                c8827yS1.p();
                c8827yS1.p.setValue(null);
                c8827yS1.q.setValue(null);
                return;
            default:
                C8900yk2 c8900yk2 = (C8900yk2) this.c;
                C8900yk2.b(c8900yk2, null);
                C8900yk2.a(c8900yk2, null);
                c8900yk2.u(true);
                return;
        }
    }

    @Override // defpackage.InterfaceC2640Zj2
    public final void c(long j) {
        switch (this.a) {
            case 0:
                C8827yS1 c8827yS1 = (C8827yS1) this.c;
                if (c8827yS1.c() == null) {
                    return;
                }
                WR1 e = c8827yS1.e();
                boolean z = this.b;
                Object e2 = c8827yS1.a.c.e((z ? e.a : e.b).c);
                if (e2 == null) {
                    throw new IllegalStateException("SelectionRegistrar should contain the current selection's selectableIds".toString());
                }
                C2507Yc1 c2507Yc1 = (C2507Yc1) e2;
                GD0 c = c2507Yc1.c();
                if (c == null) {
                    throw new IllegalStateException("Current selectable should have layout coordinates.".toString());
                }
                long a = c2507Yc1.a(e, z);
                if (HO2.g(a)) {
                    return;
                }
                c8827yS1.l.setValue(new C7891ui1(c8827yS1.j().t(c, AbstractC6328oS1.a(a))));
                c8827yS1.m.setValue(new C7891ui1(0L));
                return;
            default:
                return;
        }
    }

    @Override // defpackage.InterfaceC2640Zj2
    public final void d() {
        WR1 e;
        GD0 c;
        C2436Xk2 d;
        switch (this.a) {
            case 0:
                C8827yS1 c8827yS1 = (C8827yS1) this.c;
                boolean z = this.b;
                if ((z ? (C7891ui1) c8827yS1.n.getValue() : (C7891ui1) c8827yS1.o.getValue()) == null || (e = c8827yS1.e()) == null) {
                    return;
                }
                C2507Yc1 c2507Yc1 = (C2507Yc1) c8827yS1.a.c.e((z ? e.a : e.b).c);
                if (c2507Yc1 == null || (c = c2507Yc1.c()) == null) {
                    return;
                }
                long a = c2507Yc1.a(e, z);
                if (HO2.g(a)) {
                    return;
                }
                c8827yS1.q.setValue(new C7891ui1(c8827yS1.j().t(c, AbstractC6328oS1.a(a))));
                c8827yS1.p.setValue(z ? EnumC2230Vl0.O : EnumC2230Vl0.P);
                c8827yS1.s = false;
                c8827yS1.p();
                return;
            default:
                boolean z2 = this.b;
                EnumC2230Vl0 enumC2230Vl0 = z2 ? EnumC2230Vl0.O : EnumC2230Vl0.P;
                C8900yk2 c8900yk2 = (C8900yk2) this.c;
                C8900yk2.b(c8900yk2, enumC2230Vl0);
                long a2 = AbstractC6328oS1.a(c8900yk2.k(z2));
                C7032rH0 c7032rH0 = c8900yk2.d;
                if (c7032rH0 == null || (d = c7032rH0.d()) == null) {
                    return;
                }
                long e2 = d.e(a2);
                c8900yk2.m = e2;
                c8900yk2.q.setValue(new C7891ui1(e2));
                c8900yk2.o = 0L;
                c8900yk2.r = -1;
                C7032rH0 c7032rH02 = c8900yk2.d;
                if (c7032rH02 != null) {
                    c7032rH02.q.setValue(Boolean.TRUE);
                }
                c8900yk2.u(false);
                return;
        }
    }

    @Override // defpackage.InterfaceC2640Zj2
    public final void e(long j) {
        switch (this.a) {
            case 0:
                C8827yS1 c8827yS1 = (C8827yS1) this.c;
                if (c8827yS1.c() == null) {
                    return;
                }
                C3419cq1 c3419cq1 = c8827yS1.m;
                c3419cq1.setValue(new C7891ui1(C7891ui1.i(((C7891ui1) c3419cq1.getValue()).a, j)));
                C3419cq1 c3419cq12 = c8827yS1.l;
                long i = C7891ui1.i(((C7891ui1) c3419cq12.getValue()).a, ((C7891ui1) c3419cq1.getValue()).a);
                if (c8827yS1.o(i, ((C7891ui1) c3419cq12.getValue()).a, this.b, q13.a0)) {
                    c3419cq12.setValue(new C7891ui1(i));
                    c3419cq1.setValue(new C7891ui1(0L));
                    return;
                }
                return;
            default:
                C8900yk2 c8900yk2 = (C8900yk2) this.c;
                long i2 = C7891ui1.i(c8900yk2.o, j);
                c8900yk2.o = i2;
                c8900yk2.q.setValue(new C7891ui1(C7891ui1.i(c8900yk2.m, i2)));
                C0669Gk2 l = c8900yk2.l();
                C7891ui1 i3 = c8900yk2.i();
                C8900yk2.c(c8900yk2, l, i3.a, false, this.b, q13.a0, true);
                c8900yk2.u(false);
                return;
        }
    }

    @Override // defpackage.InterfaceC2640Zj2
    public final void onCancel() {
        switch (this.a) {
            case 0:
                C8827yS1 c8827yS1 = (C8827yS1) this.c;
                c8827yS1.s = true;
                c8827yS1.p();
                c8827yS1.p.setValue(null);
                c8827yS1.q.setValue(null);
                return;
            default:
                return;
        }
    }

    public C8327wS1(boolean z, C8827yS1 c8827yS1) {
        this.b = z;
        this.c = c8827yS1;
    }
}
