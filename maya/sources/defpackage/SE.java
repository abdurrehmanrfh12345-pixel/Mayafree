package defpackage;

/* loaded from: classes.dex */
public final class SE extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ J92 R;
    public final /* synthetic */ C2663Zp1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SE(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, C2663Zp1 c2663Zp1) {
        super(2, cs);
        this.R = interfaceC1367Nd1;
        this.S = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        SE se = (SE) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        se.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new SE(cs, (InterfaceC1367Nd1) this.R, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        J92 j92 = this.R;
        if (((CD) j92.getValue()).s != null && System.currentTimeMillis() - ((CD) j92.getValue()).t < 15000) {
            GZ2.m(2, this.S);
        }
        return C0589Fq2.a;
    }
}
