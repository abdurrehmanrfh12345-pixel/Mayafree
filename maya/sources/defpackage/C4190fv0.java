package defpackage;

/* renamed from: fv0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4190fv0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1438Nv0 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ AbstractC1326Mt0 T;
    public final /* synthetic */ C2158Ut0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4190fv0(C1438Nv0 c1438Nv0, String str, C1222Lt0 c1222Lt0, C2158Ut0 c2158Ut0, CS cs) {
        super(2, cs);
        this.R = c1438Nv0;
        this.S = str;
        this.T = c1222Lt0;
        this.U = c2158Ut0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4190fv0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4190fv0(this.R, this.S, (C1222Lt0) this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return UG.W(this.R.a, this.S, ((C1222Lt0) this.T).a, this.U);
    }
}
