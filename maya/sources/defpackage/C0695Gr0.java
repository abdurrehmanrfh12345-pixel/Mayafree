package defpackage;

/* renamed from: Gr0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0695Gr0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ InterfaceC1367Nd1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0695Gr0(InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.R = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C0695Gr0 c0695Gr0 = (C0695Gr0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c0695Gr0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0695Gr0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        this.R.setValue(Boolean.FALSE);
        return C0589Fq2.a;
    }
}
