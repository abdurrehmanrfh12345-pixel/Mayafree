package defpackage;

/* loaded from: classes.dex */
public final class M6 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C8741y7 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M6(C8741y7 c8741y7, CS cs) {
        super(2, cs);
        this.R = c8741y7;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        M6 m6 = (M6) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        m6.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new M6(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        if (!this.R.t0) {
            this.R.k.a();
        }
        return C0589Fq2.a;
    }
}
