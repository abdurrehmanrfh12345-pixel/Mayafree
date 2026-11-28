package defpackage;

/* renamed from: aN1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2802aN1 implements II1 {
    public InterfaceC7807uN1 N;
    public InterfaceC4055fN1 O;
    public String P;
    public Object Q;
    public Object[] R;
    public InterfaceC3804eN1 S;
    public final C5776mF1 T = new C5776mF1(this, 2);

    public C2802aN1(InterfaceC7807uN1 interfaceC7807uN1, InterfaceC4055fN1 interfaceC4055fN1, String str, Object obj, Object[] objArr) {
        this.N = interfaceC7807uN1;
        this.O = interfaceC4055fN1;
        this.P = str;
        this.Q = obj;
        this.R = objArr;
    }

    public final void a() {
        String a;
        InterfaceC4055fN1 interfaceC4055fN1 = this.O;
        if (this.S != null) {
            throw new IllegalArgumentException(("entry(" + this.S + ") is not null").toString());
        }
        if (interfaceC4055fN1 != null) {
            C5776mF1 c5776mF1 = this.T;
            Object a2 = c5776mF1.a();
            if (a2 == null || interfaceC4055fN1.b(a2)) {
                this.S = interfaceC4055fN1.a(this.P, c5776mF1);
                return;
            }
            if (a2 instanceof InterfaceC3984f52) {
                InterfaceC3984f52 interfaceC3984f52 = (InterfaceC3984f52) a2;
                if (interfaceC3984f52.b() == UG.Y || interfaceC3984f52.b() == C7562tO2.d0 || interfaceC3984f52.b() == C8356wZ2.a0) {
                    a = "MutableState containing " + interfaceC3984f52.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    a = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                a = AbstractC9098zX2.a(a2);
            }
            throw new IllegalArgumentException(a);
        }
    }

    @Override // defpackage.II1
    public final void b() {
        a();
    }

    @Override // defpackage.II1
    public final void c() {
        InterfaceC3804eN1 interfaceC3804eN1 = this.S;
        if (interfaceC3804eN1 != null) {
            ((C0556Fi1) interfaceC3804eN1).B();
        }
    }

    @Override // defpackage.II1
    public final void d() {
        InterfaceC3804eN1 interfaceC3804eN1 = this.S;
        if (interfaceC3804eN1 != null) {
            ((C0556Fi1) interfaceC3804eN1).B();
        }
    }
}
