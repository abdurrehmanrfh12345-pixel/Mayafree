package defpackage;

/* loaded from: classes.dex */
public final class NC extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ OC R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NC(OC oc, CS cs) {
        super(2, cs);
        this.R = oc;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((NC) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new NC(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        OC oc = this.R;
        String str = (String) oc.c.getAndSet(null);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (str == null) {
            return c0589Fq2;
        }
        AbstractC4084fU2.j(oc.a, str);
        return c0589Fq2;
    }
}
