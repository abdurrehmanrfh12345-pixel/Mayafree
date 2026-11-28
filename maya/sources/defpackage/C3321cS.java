package defpackage;

/* renamed from: cS, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3321cS extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C3572dS R;
    public final /* synthetic */ C7571tR S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3321cS(C3572dS c3572dS, C7571tR c7571tR, CS cs) {
        super(2, cs);
        this.R = c3572dS;
        this.S = c7571tR;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3321cS) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3321cS(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return Boolean.valueOf(this.R.i(this.S));
    }
}
