package defpackage;

/* loaded from: classes.dex */
public final class NK0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C0204By1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NK0(C0204By1 c0204By1, CS cs) {
        super(2, cs);
        this.R = c0204By1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        NK0 nk0 = (NK0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        nk0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new NK0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        this.R.v();
        return C0589Fq2.a;
    }
}
