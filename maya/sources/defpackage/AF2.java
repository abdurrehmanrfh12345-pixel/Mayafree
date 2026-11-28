package defpackage;

import com.getmaya.android.R;

/* loaded from: classes.dex */
public final class AF2 implements UO, InterfaceC8286wI0 {
    public final C4105fa N;
    public final UO O;
    public boolean P;
    public BI0 Q;
    public InterfaceC0959Jf0 R = AbstractC7559tO.a;

    public AF2(C4105fa c4105fa, YO yo) {
        this.N = c4105fa;
        this.O = yo;
    }

    @Override // defpackage.UO
    public final void a() {
        if (!this.P) {
            this.P = true;
            this.N.getView().setTag(R.id.wrapped_composition_tag, null);
            BI0 bi0 = this.Q;
            if (bi0 != null) {
                bi0.f(this);
            }
        }
        this.O.a();
    }

    @Override // defpackage.UO
    public final void b(InterfaceC0959Jf0 interfaceC0959Jf0) {
        this.N.setOnViewTreeOwnersAvailable(new C6401ok2(17, this, interfaceC0959Jf0));
    }

    @Override // defpackage.InterfaceC8286wI0
    public final void w(InterfaceC9036zI0 interfaceC9036zI0, EnumC5787mI0 enumC5787mI0) {
        if (enumC5787mI0 == EnumC5787mI0.ON_DESTROY) {
            a();
        } else {
            if (enumC5787mI0 != EnumC5787mI0.ON_CREATE || this.P) {
                return;
            }
            b(this.R);
        }
    }
}
