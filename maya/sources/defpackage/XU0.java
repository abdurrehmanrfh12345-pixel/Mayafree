package defpackage;

/* loaded from: classes.dex */
public final class XU0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C2360Wr2 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XU0(C2360Wr2 c2360Wr2, CS cs) {
        super(2, cs);
        this.R = c2360Wr2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        XU0 xu0 = (XU0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        xu0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new XU0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        this.R.g("offer shown via=dialog");
        return C0589Fq2.a;
    }
}
