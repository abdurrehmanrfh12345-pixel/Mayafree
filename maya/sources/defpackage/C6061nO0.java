package defpackage;

/* renamed from: nO0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6061nO0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ J92 R;
    public final /* synthetic */ C2663Zp1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6061nO0(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, C2663Zp1 c2663Zp1) {
        super(2, cs);
        this.R = interfaceC1367Nd1;
        this.S = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C6061nO0 c6061nO0 = (C6061nO0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c6061nO0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6061nO0(cs, (InterfaceC1367Nd1) this.R, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        int intValue = ((Number) ((InterfaceC1367Nd1) this.R).getValue()).intValue();
        C5056jN0 c5056jN0 = C5056jN0.a;
        if (intValue != C5056jN0.g) {
            C5056jN0.g = ((Number) ((InterfaceC1367Nd1) this.R).getValue()).intValue();
            AbstractC5967n03.f(1, this.S);
        }
        return C0589Fq2.a;
    }
}
