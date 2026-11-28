package defpackage;

/* loaded from: classes.dex */
public final class SW1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ SU1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SW1(SU1 su1, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.R = su1;
        this.S = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((SW1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new SW1(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        RQ1 rq1 = RQ1.a;
        float f = AbstractC2842aX1.a;
        return RQ1.b(this.R, (String) this.S.getValue(), 40);
    }
}
