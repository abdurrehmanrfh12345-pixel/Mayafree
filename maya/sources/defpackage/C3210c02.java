package defpackage;

/* renamed from: c02, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3210c02 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ InterfaceC0439Ef0 R;
    public final /* synthetic */ J92 S;
    public final /* synthetic */ C2663Zp1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3210c02(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC1367Nd1 interfaceC1367Nd1, C2663Zp1 c2663Zp1, CS cs) {
        super(2, cs);
        this.R = interfaceC0439Ef0;
        this.S = interfaceC1367Nd1;
        this.T = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C3210c02 c3210c02 = (C3210c02) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c3210c02.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3210c02(this.R, (InterfaceC1367Nd1) this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C9169zp1 c9169zp1 = AbstractC5466l02.a;
        if (((OZ1) this.S.getValue()) instanceof LZ1) {
            this.R.a();
            C2663Zp1 c2663Zp1 = this.T;
            AbstractC5466l02.f(c2663Zp1.h() + 1, c2663Zp1);
        }
        return C0589Fq2.a;
    }
}
