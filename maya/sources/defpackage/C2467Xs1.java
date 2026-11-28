package defpackage;

import java.io.File;

/* renamed from: Xs1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2467Xs1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ AbstractC3639di2 R;
    public final /* synthetic */ C2887ai2 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2467Xs1(AbstractC3639di2 abstractC3639di2, C2887ai2 c2887ai2, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, CS cs) {
        super(2, cs);
        this.R = abstractC3639di2;
        this.S = c2887ai2;
        this.T = interfaceC1367Nd1;
        this.U = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C2467Xs1 c2467Xs1 = (C2467Xs1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c2467Xs1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2467Xs1(this.R, this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String d0;
        LX2.c(obj);
        this.T.setValue(null);
        this.U.setValue(null);
        AbstractC3639di2 abstractC3639di2 = this.R;
        if (abstractC3639di2 != null) {
            File file = W5.a;
            d0 = UG.d0("row", abstractC3639di2, 0L, this.S, null);
            W5.c(d0);
        }
        return C0589Fq2.a;
    }
}
