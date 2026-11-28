package defpackage;

/* loaded from: classes.dex */
public final class SU extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ I92 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SU(I92 i92, CS cs) {
        super(2, cs);
        this.S = i92;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((SU) r((CS) obj2, (I92) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        SU su = new SU(this.S, cs);
        su.R = obj;
        return su;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        I92 i92 = (I92) this.R;
        return Boolean.valueOf((i92 instanceof AU) && i92.a <= this.S.a);
    }
}
