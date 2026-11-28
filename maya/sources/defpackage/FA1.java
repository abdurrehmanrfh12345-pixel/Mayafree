package defpackage;

/* loaded from: classes.dex */
public final class FA1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ InterfaceC0543Ff0 R;
    public final /* synthetic */ C1371Ne1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FA1(InterfaceC0543Ff0 interfaceC0543Ff0, C1371Ne1 c1371Ne1, CS cs) {
        super(2, cs);
        this.R = interfaceC0543Ff0;
        this.S = c1371Ne1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((FA1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new FA1(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return this.R.l(this.S);
    }
}
