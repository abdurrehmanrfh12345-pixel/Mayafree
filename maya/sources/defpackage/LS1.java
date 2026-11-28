package defpackage;

/* loaded from: classes.dex */
public final class LS1 implements InterfaceC8849yY {
    public final /* synthetic */ InterfaceC0543Ff0 a;
    public final /* synthetic */ C1634Ps0 b;
    public final /* synthetic */ UG1 c;
    public final /* synthetic */ ZB1 d;
    public final /* synthetic */ C3680dt0 e;

    public LS1(PS1 ps1, C1634Ps0 c1634Ps0, C9099zY c9099zY, UG1 ug1, ZB1 zb1, C3680dt0 c3680dt0) {
        this.a = ps1;
        this.b = c1634Ps0;
        this.c = ug1;
        this.d = zb1;
        this.e = c3680dt0;
    }

    @Override // defpackage.InterfaceC8849yY
    public final void a() {
        this.a.l(null);
        C1634Ps0 c1634Ps0 = this.b;
        c1634Ps0.C();
        try {
            EC1 ec1 = (EC1) this.c.N;
            if (ec1 != null) {
                ec1.d(this.d, c1634Ps0, this.e);
            }
        } catch (Throwable unused) {
        }
    }
}
