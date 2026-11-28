package defpackage;

/* renamed from: Jo2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0997Jo2 implements J92 {
    public final C1412No2 N;
    public InterfaceC0543Ff0 O;
    public InterfaceC0543Ff0 P;
    public final /* synthetic */ C1101Ko2 Q;

    public C0997Jo2(C1101Ko2 c1101Ko2, C1412No2 c1412No2, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02) {
        this.Q = c1101Ko2;
        this.N = c1412No2;
        this.O = interfaceC0543Ff0;
        this.P = interfaceC0543Ff02;
    }

    public final void c(InterfaceC1205Lo2 interfaceC1205Lo2) {
        Object l = this.P.l(interfaceC1205Lo2.c());
        boolean g = this.Q.c.g();
        C1412No2 c1412No2 = this.N;
        if (g) {
            c1412No2.f(this.P.l(interfaceC1205Lo2.a()), l, (InterfaceC6113nb0) this.O.l(interfaceC1205Lo2));
        } else {
            c1412No2.g(l, (InterfaceC6113nb0) this.O.l(interfaceC1205Lo2));
        }
    }

    @Override // defpackage.J92
    public final Object getValue() {
        c(this.Q.c.f());
        return this.N.U.getValue();
    }
}
