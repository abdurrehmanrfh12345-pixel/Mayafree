package defpackage;

/* loaded from: classes.dex */
public final class ZC2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C5269kD2 R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZC2(C5269kD2 c5269kD2, String str, CS cs) {
        super(2, cs);
        this.R = c5269kD2;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((ZC2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new ZC2(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return this.R.f.e(this.S);
    }
}
