package defpackage;

/* loaded from: classes.dex */
public final class W6 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C8741y7 R;
    public final /* synthetic */ XO S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W6(C8741y7 c8741y7, XO xo, String str, CS cs) {
        super(2, cs);
        this.R = c8741y7;
        this.S = xo;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        W6 w6 = (W6) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        w6.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new W6(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C8741y7.C(this.R, this.S, this.T);
        return C0589Fq2.a;
    }
}
