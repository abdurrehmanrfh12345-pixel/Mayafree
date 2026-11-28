package defpackage;

/* loaded from: classes.dex */
public final class DJ extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6544pK R;
    public final /* synthetic */ T51 S;
    public final /* synthetic */ FI T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DJ(C6544pK c6544pK, K51 k51, FI fi, CS cs) {
        super(2, cs);
        this.R = c6544pK;
        this.S = k51;
        this.T = fi;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        DJ dj = (DJ) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        dj.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new DJ(this.R, (K51) this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Z71 z71;
        LX2.c(obj);
        C6544pK c6544pK = this.R;
        JK jk = c6544pK.e;
        K51 k51 = (K51) this.S;
        jk.r(FI.a(this.T, null, null, null, System.currentTimeMillis(), null, null, k51.a, k51.b, null, null, 6591));
        if (k51.c && (z71 = c6544pK.c) != null) {
            Z71.p(z71, AbstractC3830eU.k("'", this.T.b, "' website online hai: ", k51.b), "project", 2, null, 24);
        }
        return C0589Fq2.a;
    }
}
