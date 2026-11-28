package defpackage;

/* renamed from: k01, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5214k01 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C5251k90 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5214k01(C5251k90 c5251k90, CS cs) {
        super(2, cs);
        this.R = c5251k90;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C5214k01 c5214k01 = (C5214k01) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c5214k01.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5214k01(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        this.R.e();
        return C0589Fq2.a;
    }
}
