package defpackage;

/* loaded from: classes.dex */
public final class B61 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ E61 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B61(E61 e61, CS cs) {
        super(2, cs);
        this.R = e61;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        B61 b61 = (B61) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        b61.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new B61(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        E61 e61 = this.R;
        int i = e61.g;
        if (i > 0) {
            e61.g = i - 1;
        }
        if (e61.g <= 0) {
            e61.j = false;
            if (e61.t && e61.b == null && e61.k == null) {
                e61.e();
            }
        }
        return C0589Fq2.a;
    }
}
