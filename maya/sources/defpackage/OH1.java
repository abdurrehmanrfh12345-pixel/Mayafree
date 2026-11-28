package defpackage;

/* loaded from: classes.dex */
public final class OH1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C3534dI1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OH1(C3534dI1 c3534dI1, CS cs) {
        super(2, cs);
        this.R = c3534dI1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((OH1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new OH1(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        AbstractC4100fY2 abstractC4100fY2 = this.R.B;
        C0918Iv c0918Iv = abstractC4100fY2 instanceof C0918Iv ? (C0918Iv) abstractC4100fY2 : null;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (c0918Iv != null && c0918Iv.d.b()) {
            this.R.F(c0918Iv.d.a, c0918Iv.a);
        }
        return c0589Fq2;
    }
}
