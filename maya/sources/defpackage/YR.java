package defpackage;

/* loaded from: classes.dex */
public final class YR extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C3572dS R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YR(C3572dS c3572dS, CS cs) {
        super(2, cs);
        this.R = c3572dS;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        YR yr = (YR) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        yr.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new YR(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C3572dS c3572dS = this.R;
        synchronized (c3572dS.b) {
            c3572dS.c();
        }
        return C0589Fq2.a;
    }
}
