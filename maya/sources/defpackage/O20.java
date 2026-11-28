package defpackage;

/* loaded from: classes.dex */
public final class O20 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ N20 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O20(N20 n20, CS cs) {
        super(2, cs);
        this.R = n20;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((O20) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new O20(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return this.R.a();
    }
}
