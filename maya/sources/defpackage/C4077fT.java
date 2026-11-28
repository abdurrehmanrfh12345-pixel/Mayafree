package defpackage;

/* renamed from: fT, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4077fT extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C0329Dd2 S;
    public final /* synthetic */ InterfaceC2640Zj2 T;
    public final /* synthetic */ C8900yk2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4077fT(C0329Dd2 c0329Dd2, InterfaceC2640Zj2 interfaceC2640Zj2, C8900yk2 c8900yk2, CS cs) {
        super(2, cs);
        this.S = c0329Dd2;
        this.T = interfaceC2640Zj2;
        this.U = c8900yk2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C4077fT c4077fT = (C4077fT) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c4077fT.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4077fT c4077fT = new C4077fT(this.S, this.T, this.U, cs);
        c4077fT.R = obj;
        return c4077fT;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.R;
        C0329Dd2 c0329Dd2 = this.S;
        KX2.d(interfaceC7329sT, null, 4, new C3576dT(c0329Dd2, this.T, null), 1);
        KX2.d(interfaceC7329sT, null, 4, new C3826eT(c0329Dd2, this.U, null), 1);
        return C0589Fq2.a;
    }
}
