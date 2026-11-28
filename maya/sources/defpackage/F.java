package defpackage;

/* loaded from: classes.dex */
public final class F extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ H R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(H h, CS cs) {
        super(2, cs);
        this.R = h;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        F f = (F) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        f.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new F(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        H h = this.R;
        C2138Uo0 c2138Uo0 = h.n0;
        if (c2138Uo0 != null) {
            C2242Vo0 c2242Vo0 = new C2242Vo0(c2138Uo0);
            C7121rd1 c7121rd1 = h.c0;
            if (c7121rd1 != null) {
                KX2.d(h.E0(), null, 0, new C8961z(c7121rd1, c2242Vo0, null), 3);
            }
            h.n0 = null;
        }
        return C0589Fq2.a;
    }
}
