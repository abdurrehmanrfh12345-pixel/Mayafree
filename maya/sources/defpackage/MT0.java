package defpackage;

/* loaded from: classes.dex */
public final class MT0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ String S;
    public final /* synthetic */ C5129jf1 T;
    public final /* synthetic */ J92 U;
    public final /* synthetic */ InterfaceC7329sT V;
    public final /* synthetic */ C5218k10 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MT0(CS cs, InterfaceC7329sT interfaceC7329sT, C5218k10 c5218k10, InterfaceC1367Nd1 interfaceC1367Nd1, C5129jf1 c5129jf1, String str) {
        super(2, cs);
        this.S = str;
        this.T = c5129jf1;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC7329sT;
        this.W = c5218k10;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        MT0 mt0 = (MT0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        mt0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.U;
        String str = this.S;
        MT0 mt0 = new MT0(cs, this.V, this.W, interfaceC1367Nd1, this.T, str);
        mt0.R = obj;
        return mt0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        boolean booleanValue = ((Boolean) ((InterfaceC1367Nd1) this.U).getValue()).booleanValue();
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (booleanValue) {
            String str = this.S;
            if (!TX2.b(str, "scanner")) {
                C5129jf1 c5129jf1 = this.T;
                if (c5129jf1.f() != null) {
                    try {
                        L7.k(this.V, str, c5129jf1, this.W, "scanner");
                        rk1 = c0589Fq2;
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    SK1.a(rk1);
                }
            }
        }
        return c0589Fq2;
    }
}
