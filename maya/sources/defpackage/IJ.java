package defpackage;

/* loaded from: classes.dex */
public final class IJ extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6544pK R;
    public final /* synthetic */ FI S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IJ(C6544pK c6544pK, FI fi, CS cs) {
        super(2, cs);
        this.R = c6544pK;
        this.S = fi;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((IJ) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new IJ(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return this.R.e.s(this.S.a);
    }
}
