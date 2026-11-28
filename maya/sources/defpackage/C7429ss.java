package defpackage;

/* renamed from: ss, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7429ss extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1466Oc0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7429ss(C1466Oc0 c1466Oc0, CS cs) {
        super(2, cs);
        this.R = c1466Oc0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C7429ss c7429ss = (C7429ss) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c7429ss.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7429ss(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        this.R.b();
        return C0589Fq2.a;
    }
}
