package defpackage;

/* loaded from: classes.dex */
public final class E extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ H R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(H h, CS cs) {
        super(2, cs);
        this.R = h;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        E e = (E) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        e.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new E(this.R, cs);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [Uo0, java.lang.Object] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        H h = this.R;
        if (h.n0 == null) {
            ?? obj2 = new Object();
            C7121rd1 c7121rd1 = h.c0;
            if (c7121rd1 != null) {
                KX2.d(h.E0(), null, 0, new C8711y(c7121rd1, obj2, null), 3);
            }
            h.n0 = obj2;
        }
        return C0589Fq2.a;
    }
}
