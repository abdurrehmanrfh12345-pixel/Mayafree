package defpackage;

/* loaded from: classes.dex */
public final class SH1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C3534dI1 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T = "pc";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SH1(CS cs, C3534dI1 c3534dI1, String str) {
        super(2, cs);
        this.R = c3534dI1;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((SH1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new SH1(cs, this.R, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        B92 b92 = this.R.d(new C5191jv(this.S, this.T)).c;
        return b92 == null ? B92.Q : b92;
    }
}
