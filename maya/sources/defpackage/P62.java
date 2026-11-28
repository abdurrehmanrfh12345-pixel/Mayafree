package defpackage;

/* loaded from: classes.dex */
public final class P62 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ X62 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P62(X62 x62, CS cs) {
        super(2, cs);
        this.R = x62;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        P62 p62 = (P62) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        p62.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new P62(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        X62 x62 = this.R;
        X62.b(x62);
        X62.c(x62);
        return C0589Fq2.a;
    }
}
