package defpackage;

/* loaded from: classes.dex */
public final class TE extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ J92 R;
    public final /* synthetic */ C2663Zp1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TE(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, C2663Zp1 c2663Zp1) {
        super(2, cs);
        this.R = interfaceC1367Nd1;
        this.S = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        TE te = (TE) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        te.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new TE(cs, (InterfaceC1367Nd1) this.R, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        int intValue = ((Number) ((C1727Qp1) this.R.getValue()).N).intValue();
        C5520lE c5520lE = C5520lE.a;
        if (intValue != C5520lE.g) {
            C5520lE.g = ((Number) ((C1727Qp1) this.R.getValue()).N).intValue();
            GZ2.m(((Number) ((C1727Qp1) this.R.getValue()).O).intValue() != 2 ? 1 : 2, this.S);
        }
        return C0589Fq2.a;
    }
}
