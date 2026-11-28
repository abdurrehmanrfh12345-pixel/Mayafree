package defpackage;

/* loaded from: classes.dex */
public final class KX0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C5751m90 R;
    public final /* synthetic */ C8610xa2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KX0(C5751m90 c5751m90, C8610xa2 c8610xa2, CS cs) {
        super(2, cs);
        this.R = c5751m90;
        this.S = c8610xa2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((KX0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new KX0(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        String str = this.S.a;
        this.R.getClass();
        return Boolean.valueOf(C5751m90.h(str));
    }
}
