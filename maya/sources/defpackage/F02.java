package defpackage;

/* loaded from: classes.dex */
public final class F02 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ InterfaceC7329sT R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ B02 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F02(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, B02 b02, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, CS cs) {
        super(2, cs);
        this.R = as;
        this.S = interfaceC1367Nd1;
        this.T = interfaceC1367Nd12;
        this.U = b02;
        this.V = interfaceC1367Nd13;
        this.W = interfaceC1367Nd14;
        this.X = interfaceC1367Nd15;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        F02 f02 = (F02) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        f02.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new F02((AS) this.R, this.S, this.T, this.U, this.V, this.W, this.X, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        Boolean bool = Boolean.TRUE;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.S;
        interfaceC1367Nd1.setValue(bool);
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.T;
        interfaceC1367Nd12.setValue(null);
        KX2.d(this.R, null, 0, new J02(this.U, false, this.V, interfaceC1367Nd12, this.W, this.X, interfaceC1367Nd1, null), 3);
        return C0589Fq2.a;
    }
}
