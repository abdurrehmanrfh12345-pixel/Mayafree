package defpackage;

/* renamed from: bj1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3141bj1 implements InterfaceC8286wI0, InterfaceC1657Py {
    public final BI0 N;
    public final AbstractC2219Vi1 O;
    public C3391cj1 P;
    public final /* synthetic */ C3642dj1 Q;

    public C3141bj1(C3642dj1 c3642dj1, BI0 bi0, AbstractC2219Vi1 abstractC2219Vi1) {
        this.Q = c3642dj1;
        this.N = bi0;
        this.O = abstractC2219Vi1;
        bi0.a(this);
    }

    @Override // defpackage.InterfaceC1657Py
    public final void cancel() {
        this.N.f(this);
        this.O.b.remove(this);
        C3391cj1 c3391cj1 = this.P;
        if (c3391cj1 != null) {
            c3391cj1.cancel();
        }
        this.P = null;
    }

    @Override // defpackage.InterfaceC8286wI0
    public final void w(InterfaceC9036zI0 interfaceC9036zI0, EnumC5787mI0 enumC5787mI0) {
        if (enumC5787mI0 == EnumC5787mI0.ON_START) {
            this.P = this.Q.b(this.O);
            return;
        }
        if (enumC5787mI0 != EnumC5787mI0.ON_STOP) {
            if (enumC5787mI0 == EnumC5787mI0.ON_DESTROY) {
                cancel();
            }
        } else {
            C3391cj1 c3391cj1 = this.P;
            if (c3391cj1 != null) {
                c3391cj1.cancel();
            }
        }
    }
}
