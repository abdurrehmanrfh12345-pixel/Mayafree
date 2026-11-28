package defpackage;

/* renamed from: Ht, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0806Ht extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1221Lt R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0806Ht(C1221Lt c1221Lt, CS cs) {
        super(2, cs);
        this.R = c1221Lt;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C0806Ht c0806Ht = (C0806Ht) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c0806Ht.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0806Ht(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C1221Lt c1221Lt = this.R;
        synchronized (c1221Lt.b) {
            c1221Lt.d();
        }
        return C0589Fq2.a;
    }
}
