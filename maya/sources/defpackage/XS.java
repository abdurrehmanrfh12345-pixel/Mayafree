package defpackage;

/* loaded from: classes.dex */
public final class XS extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ C7032rH0 O;
    public final /* synthetic */ C1466Oc0 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ C8900yk2 S;
    public final /* synthetic */ InterfaceC8641xi1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XS(C7032rH0 c7032rH0, C1466Oc0 c1466Oc0, boolean z, boolean z2, C8900yk2 c8900yk2, InterfaceC8641xi1 interfaceC8641xi1) {
        super(1);
        this.O = c7032rH0;
        this.P = c1466Oc0;
        this.Q = z;
        this.R = z2;
        this.S = c8900yk2;
        this.T = interfaceC8641xi1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        I62 i62;
        long j = ((C7891ui1) obj).a;
        boolean z = !this.Q;
        C7032rH0 c7032rH0 = this.O;
        if (!c7032rH0.b()) {
            this.P.b();
        } else if (z && (i62 = c7032rH0.c) != null) {
            ((BW) i62).b();
        }
        if (c7032rH0.b() && this.R) {
            if (c7032rH0.a() != EnumC2438Xl0.O) {
                C2436Xk2 d = c7032rH0.d();
                if (d != null) {
                    int e = this.T.e(d.b(j, true));
                    c7032rH0.t.l(C0669Gk2.a((C0669Gk2) c7032rH0.d.O, null, JO2.a(e, e), 5));
                    if (c7032rH0.a.a.N.length() > 0) {
                        c7032rH0.k.setValue(EnumC2438Xl0.P);
                    }
                }
            } else {
                this.S.g(new C7891ui1(j));
            }
        }
        return C0589Fq2.a;
    }
}
