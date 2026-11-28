package defpackage;

/* renamed from: Eh2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0449Eh2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ InterfaceC1367Nd1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0449Eh2(InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.R = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C0449Eh2 c0449Eh2 = (C0449Eh2) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c0449Eh2.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0449Eh2(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        EnumC1104Kp1 enumC1104Kp1 = EnumC1104Kp1.O;
        C0341Dg2 c0341Dg2 = AbstractC1073Kh2.a;
        this.R.setValue(enumC1104Kp1);
        return C0589Fq2.a;
    }
}
