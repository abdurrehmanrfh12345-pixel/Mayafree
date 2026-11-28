package defpackage;

/* loaded from: classes.dex */
public final class CC1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ DC1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CC1(DC1 dc1, CS cs) {
        super(2, cs);
        this.R = dc1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        CC1 cc1 = (CC1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        cc1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new CC1(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        DC1.a(this.R);
        return C0589Fq2.a;
    }
}
