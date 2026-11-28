package defpackage;

/* renamed from: rv0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7192rv0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1438Nv0 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ C2058Tu0 T;
    public final /* synthetic */ C2158Ut0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7192rv0(C1438Nv0 c1438Nv0, String str, C2058Tu0 c2058Tu0, C2158Ut0 c2158Ut0, CS cs) {
        super(2, cs);
        this.R = c1438Nv0;
        this.S = str;
        this.T = c2058Tu0;
        this.U = c2158Ut0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7192rv0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7192rv0(this.R, this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return UG.W(this.R.a, "edit_".concat(AbstractC1564Pa2.p0(24, this.S)), this.T.a, this.U);
    }
}
