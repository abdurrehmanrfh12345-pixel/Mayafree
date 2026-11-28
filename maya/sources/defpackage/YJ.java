package defpackage;

/* loaded from: classes.dex */
public final class YJ extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6544pK R;
    public final /* synthetic */ FI S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YJ(C6544pK c6544pK, FI fi, String str, CS cs) {
        super(2, cs);
        this.R = c6544pK;
        this.S = fi;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        YJ yj = (YJ) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        yj.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new YJ(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        Z71 z71 = this.R.c;
        if (z71 != null) {
            Z71.p(z71, AbstractC3830eU.k("User ne '", this.S.b, "' naam ka project/website banwaya tha - ", AbstractC1564Pa2.p0(160, this.T)), "project", 2, null, 24);
        }
        return C0589Fq2.a;
    }
}
