package defpackage;

/* loaded from: classes.dex */
public final class GF0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ JF0 R;
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GF0(JF0 jf0, int i, int i2, CS cs) {
        super(2, cs);
        this.R = jf0;
        this.S = i;
        this.T = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        GF0 gf0 = (GF0) r((CS) obj2, (ZP1) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        gf0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new GF0(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        this.R.k(this.S, this.T);
        return C0589Fq2.a;
    }
}
