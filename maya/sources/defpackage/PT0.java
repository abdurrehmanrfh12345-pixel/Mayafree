package defpackage;

/* loaded from: classes.dex */
public final class PT0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ J92 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC7329sT U;
    public final /* synthetic */ C5129jf1 V;
    public final /* synthetic */ C5218k10 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PT0(String str, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC7329sT interfaceC7329sT, C5129jf1 c5129jf1, C5218k10 c5218k10, CS cs) {
        super(2, cs);
        this.R = str;
        this.S = interfaceC1367Nd1;
        this.T = interfaceC1367Nd12;
        this.U = interfaceC7329sT;
        this.V = c5129jf1;
        this.W = c5218k10;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        PT0 pt0 = (PT0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        pt0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        InterfaceC7329sT interfaceC7329sT = this.U;
        return new PT0(this.R, (InterfaceC1367Nd1) this.S, this.T, interfaceC7329sT, this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.S;
        int intValue = ((Number) interfaceC1367Nd1.getValue()).intValue();
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.T;
        boolean z = intValue > ((Number) interfaceC1367Nd12.getValue()).intValue();
        interfaceC1367Nd12.setValue(Integer.valueOf(((Number) interfaceC1367Nd1.getValue()).intValue()));
        if (z) {
            String str = this.R;
            if (TX2.b(str, "scanner")) {
                L7.k(this.U, str, this.V, this.W, "home");
            }
        }
        return C0589Fq2.a;
    }
}
