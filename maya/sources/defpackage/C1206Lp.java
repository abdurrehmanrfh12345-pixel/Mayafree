package defpackage;

import java.util.Iterator;

/* renamed from: Lp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1206Lp extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1621Pp R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1206Lp(C1621Pp c1621Pp, CS cs) {
        super(2, cs);
        this.R = c1621Pp;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C1206Lp c1206Lp = (C1206Lp) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c1206Lp.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1206Lp(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        Iterator it = SK.q0(this.R.e.values()).iterator();
        while (it.hasNext()) {
            ((C0894Ip) it.next()).c();
        }
        return C0589Fq2.a;
    }
}
