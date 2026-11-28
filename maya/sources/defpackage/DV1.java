package defpackage;

/* loaded from: classes.dex */
public final class DV1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DV1(int i, CS cs) {
        super(2, cs);
        this.S = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        DV1 dv1 = (DV1) r((CS) obj2, (C0224Cd1) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        dv1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        DV1 dv1 = new DV1(this.S, cs);
        dv1.R = obj;
        return dv1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        ((C0224Cd1) this.R).e(IW1.K, new Integer(BU2.l(this.S, 0, 60)));
        return C0589Fq2.a;
    }
}
