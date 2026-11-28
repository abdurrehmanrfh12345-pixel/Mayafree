package defpackage;

/* loaded from: classes.dex */
public final class PV1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PV1(String str, CS cs) {
        super(2, cs);
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        PV1 pv1 = (PV1) r((CS) obj2, (C0224Cd1) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        pv1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        PV1 pv1 = new PV1(this.S, cs);
        pv1.R = obj;
        return pv1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        ((C0224Cd1) this.R).e(IW1.s, this.S);
        return C0589Fq2.a;
    }
}
