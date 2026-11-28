package defpackage;

/* loaded from: classes.dex */
public final class AJ extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6544pK R;
    public final /* synthetic */ FI S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AJ(C6544pK c6544pK, FI fi, CS cs) {
        super(2, cs);
        this.R = c6544pK;
        this.S = fi;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((AJ) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new AJ(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        JK jk = this.R.e;
        FI fi = this.S;
        boolean f = AbstractC1250Ma0.f(jk.d(fi.a));
        String str = fi.b;
        return f ? AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str, "' delete kar diya."), true) : AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str, "' delete nahi ho paaya."), false);
    }
}
