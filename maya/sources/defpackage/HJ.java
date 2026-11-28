package defpackage;

/* loaded from: classes.dex */
public final class HJ extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6544pK R;
    public final /* synthetic */ FI S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HJ(C6544pK c6544pK, FI fi, CS cs) {
        super(2, cs);
        this.R = c6544pK;
        this.S = fi;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        HJ hj = (HJ) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        hj.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new HJ(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        this.R.e.r(FI.a(this.S, null, null, null, System.currentTimeMillis(), null, null, null, null, null, null, 8127));
        return C0589Fq2.a;
    }
}
