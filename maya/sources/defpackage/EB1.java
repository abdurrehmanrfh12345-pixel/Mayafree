package defpackage;

/* loaded from: classes.dex */
public final class EB1 implements InterfaceC2607Zb1 {
    public long N;
    public long O;
    public final Object P;
    public final Object Q;

    public EB1() {
        int i = AbstractC3137bi1.a;
        this.P = new C0016Ad1(6);
        this.Q = new C0016Ad1(6);
    }

    public static final long c(EB1 eb1, long j, long j2) {
        eb1.getClass();
        if (j2 == 0) {
            return j;
        }
        long j3 = 4;
        return (j / j3) + ((j2 / j3) * 3);
    }

    @Override // defpackage.InterfaceC2607Zb1
    public void a() {
        InterfaceC0439Ef0 interfaceC0439Ef0 = ((DS1) ((CS1) this.Q)).h;
        if (interfaceC0439Ef0 != null) {
            interfaceC0439Ef0.a();
        }
    }

    @Override // defpackage.InterfaceC2607Zb1
    public boolean b(long j, XR1 xr1) {
        GD0 gd0 = (GD0) ((InterfaceC0439Ef0) this.P).a();
        if (gd0 == null || !gd0.I()) {
            return false;
        }
        DS1 ds1 = (DS1) ((CS1) this.Q);
        InterfaceC1167Lf0 interfaceC1167Lf0 = ds1.f;
        if (interfaceC1167Lf0 != null) {
            interfaceC1167Lf0.q(Boolean.FALSE, gd0, new C7891ui1(j), xr1);
        }
        this.N = j;
        return ES1.a(ds1, this.O);
    }

    @Override // defpackage.InterfaceC2607Zb1
    public boolean f(long j, XR1 xr1) {
        GD0 gd0 = (GD0) ((InterfaceC0439Ef0) this.P).a();
        if (gd0 == null) {
            return true;
        }
        if (!gd0.I()) {
            return false;
        }
        long j2 = this.O;
        CS1 cs1 = (CS1) this.Q;
        if (!ES1.a(cs1, j2)) {
            return false;
        }
        if (!((DS1) cs1).b(gd0, j, this.N, xr1, false)) {
            return true;
        }
        this.N = j;
        return true;
    }

    public EB1(C3574dS1 c3574dS1, CS1 cs1, long j) {
        this.P = c3574dS1;
        this.Q = cs1;
        this.O = j;
        this.N = 0L;
    }

    public EB1(long j, long j2, String str, String str2) {
        this.P = str;
        this.N = j;
        this.O = j2;
        this.Q = str2;
    }
}
