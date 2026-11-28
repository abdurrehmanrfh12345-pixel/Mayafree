package defpackage;

/* renamed from: fS1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4075fS1 implements InterfaceC2640Zj2 {
    public long a = 0;
    public long b = 0;
    public final /* synthetic */ InterfaceC0439Ef0 c;
    public final /* synthetic */ CS1 d;
    public final /* synthetic */ long e;

    public C4075fS1(C3574dS1 c3574dS1, CS1 cs1, long j) {
        this.c = c3574dS1;
        this.d = cs1;
        this.e = j;
    }

    @Override // defpackage.InterfaceC2640Zj2
    public final void a() {
        InterfaceC0439Ef0 interfaceC0439Ef0;
        CS1 cs1 = this.d;
        if (!ES1.a(cs1, this.e) || (interfaceC0439Ef0 = ((DS1) cs1).h) == null) {
            return;
        }
        interfaceC0439Ef0.a();
    }

    @Override // defpackage.InterfaceC2640Zj2
    public final void b() {
    }

    @Override // defpackage.InterfaceC2640Zj2
    public final void c(long j) {
        GD0 gd0 = (GD0) this.c.a();
        CS1 cs1 = this.d;
        if (gd0 != null) {
            if (!gd0.I()) {
                return;
            }
            XR1 xr1 = q13.Y;
            InterfaceC1167Lf0 interfaceC1167Lf0 = ((DS1) cs1).f;
            if (interfaceC1167Lf0 != null) {
                interfaceC1167Lf0.q(Boolean.TRUE, gd0, new C7891ui1(j), xr1);
            }
            this.a = j;
        }
        if (ES1.a(cs1, this.e)) {
            this.b = 0L;
        }
    }

    @Override // defpackage.InterfaceC2640Zj2
    public final void d() {
    }

    @Override // defpackage.InterfaceC2640Zj2
    public final void e(long j) {
        GD0 gd0 = (GD0) this.c.a();
        if (gd0 == null || !gd0.I()) {
            return;
        }
        long j2 = this.e;
        CS1 cs1 = this.d;
        if (ES1.a(cs1, j2)) {
            long i = C7891ui1.i(this.b, j);
            this.b = i;
            long i2 = C7891ui1.i(this.a, i);
            if (((DS1) cs1).b(gd0, i2, this.a, q13.Y, true)) {
                this.a = i2;
                this.b = 0L;
            }
        }
    }

    @Override // defpackage.InterfaceC2640Zj2
    public final void onCancel() {
        InterfaceC0439Ef0 interfaceC0439Ef0;
        CS1 cs1 = this.d;
        if (!ES1.a(cs1, this.e) || (interfaceC0439Ef0 = ((DS1) cs1).h) == null) {
            return;
        }
        interfaceC0439Ef0.a();
    }
}
