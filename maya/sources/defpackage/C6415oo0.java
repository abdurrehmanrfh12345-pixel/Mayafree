package defpackage;

/* renamed from: oo0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6415oo0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6915qo0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6415oo0(C6915qo0 c6915qo0, CS cs) {
        super(2, cs);
        this.R = c6915qo0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C6415oo0 c6415oo0 = (C6415oo0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c6415oo0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6415oo0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        this.R.n();
        return C0589Fq2.a;
    }
}
