package defpackage;

/* loaded from: classes.dex */
public final class LU extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ InterfaceC1974Sz0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LU(F82 f82, CS cs) {
        super(2, cs);
        this.R = f82;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        LU lu = (LU) r((CS) obj2, (InterfaceC1151Lb0) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        lu.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new LU((F82) this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        this.R.d();
        return C0589Fq2.a;
    }
}
