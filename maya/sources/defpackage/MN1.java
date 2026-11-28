package defpackage;

/* loaded from: classes.dex */
public final class MN1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6315oP0 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MN1(C6315oP0 c6315oP0, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.R = c6315oP0;
        this.S = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        MN1 mn1 = (MN1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        mn1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new MN1(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        if (!((Boolean) this.S.getValue()).booleanValue()) {
            this.R.b("android.permission.CAMERA");
        }
        return C0589Fq2.a;
    }
}
